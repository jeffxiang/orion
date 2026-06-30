package com.pinterest.orion.core.actions.memq;

import com.pinterest.orion.core.Node;
import com.pinterest.orion.core.actions.aws.Ec2Utils;
import com.pinterest.orion.core.actions.generic.NodeDecommissionAction;
import com.pinterest.orion.core.memq.MemqCluster;
import com.pinterest.orion.core.actions.aws.EC2Helper;

import java.util.logging.Logger;

public abstract class MemqBrokerDecommissionAction extends NodeDecommissionAction {

    private static final int POST_TERMINATION_CHECK_WAIT_TIME_MS = 10_000; // 10 seconds
    private static final int TERMINATION_CHECK_TIME_INTERVAL_MS = 60_000; // 1 minute
    private static final int TERMINATION_CHECK_TIMEOUT_MS = 1_800_000; // 30 minutes
    private Logger logger = Logger.getLogger(this.getClass().getName());

    @Override
    public boolean decommission(Node node) throws Exception {
        String fullHostName = node.getCurrentNodeInfo().getHostname();
        String region = node.getCluster().getAttribute(MemqCluster.CLUSTER_REGION).getValue();
        String clusterId = node.getCluster().getClusterId();
        String instanceId = getEC2Helper().getInstanceIdUsingHostName(fullHostName, region);
        String hostName = fullHostName.split("\\.")[0];
        // Terminate the host via API.
        if (!getEC2Helper().terminateHost(instanceId, clusterId)) {
            markFailed(String.format("Failed to terminate host %s(%s) in cluster %s.",
                    hostName, instanceId, clusterId));
            return false;
        }
        // Check if the host is pending termination.
        Thread.sleep(getPostTerminationCheckWaitTimeMs());
        if (!getEC2Helper().isHostPendingTermination(hostName)) {
            markFailed(String.format("Failed post termination check for host %s(%s) in cluster %s.",
                    hostName, instanceId, clusterId));
            return false;
        }
        getResult().appendOut("Host " + hostName + " is in pending termination status.");
        // Wait for the host to terminate using shared polling utility.
        boolean terminated = Ec2Utils.pollUntilHostTerminated(
                getEC2Helper(), hostName, getTerminationCheckTimeIntervalMs(), getTerminationCheckTimeoutMs(), logger);
        if (!terminated) {
            markFailed(String.format("Timed out waiting for host %s(%s) in cluster %s to terminate.",
                    hostName, instanceId, clusterId));
            return false;
        }
        getResult().appendOut(String.format("Host %s(%s) in cluster %s has been terminated.",
                hostName, instanceId, clusterId));
        // Remove the node from the Orion cluster and mark the action as succeeded
        super.decommission(node);
        markSucceeded();
        return true;
    }

    @Override
    public String getName() {
        return "MemqBrokerDecommissionAction";
    }

    protected int getPostTerminationCheckWaitTimeMs() {
        return POST_TERMINATION_CHECK_WAIT_TIME_MS;
    }

    protected int getTerminationCheckTimeIntervalMs() {
        return TERMINATION_CHECK_TIME_INTERVAL_MS;
    }

    protected int getTerminationCheckTimeoutMs() {
        return TERMINATION_CHECK_TIMEOUT_MS;
    }

    protected abstract EC2Helper getEC2Helper();
}
