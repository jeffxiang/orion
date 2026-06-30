package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class AgentHeartbeatTest {

    @Test
    public void testDefaultState() {
        AgentHeartbeat hb = new AgentHeartbeat();
        assertNull(hb.getNodeInfo());
        assertNull(hb.getAgentStatus());
        assertNull(hb.getServiceStatus());
        assertNull(hb.getCurrentCmdResult());
        assertNull(hb.getMetrics());
        assertFalse(hb.isContainsMetrics());
        assertFalse(hb.isReadOnly());
    }

    @Test
    public void testSetAndGetNodeInfo() {
        AgentHeartbeat hb = new AgentHeartbeat();
        NodeInfo nodeInfo = new NodeInfo();
        nodeInfo.setNodeId("node-1");
        hb.setNodeInfo(nodeInfo);
        assertEquals("node-1", hb.getNodeInfo().getNodeId());
    }

    @Test
    public void testSetAndGetAgentStatus() {
        AgentHeartbeat hb = new AgentHeartbeat();
        StatusInfo status = new StatusInfo(StatusType.OK);
        hb.setAgentStatus(status);
        assertEquals(StatusType.OK, hb.getAgentStatus().getStatusType());
    }

    @Test
    public void testSetAndGetServiceStatus() {
        AgentHeartbeat hb = new AgentHeartbeat();
        StatusInfo status = new StatusInfo(StatusType.ERROR);
        status.setReason("OOM");
        hb.setServiceStatus(status);
        assertEquals(StatusType.ERROR, hb.getServiceStatus().getStatusType());
        assertEquals("OOM", hb.getServiceStatus().getReason());
    }

    @Test
    public void testSetAndGetCurrentCmdResult() {
        AgentHeartbeat hb = new AgentHeartbeat();
        CmdResult result = new CmdResult("cmd-1");
        hb.setCurrentCmdResult(result);
        assertEquals("cmd-1", hb.getCurrentCmdResult().getUuid());
    }

    @Test
    public void testSetMetricsSetsContainsMetrics() {
        AgentHeartbeat hb = new AgentHeartbeat();
        assertFalse(hb.isContainsMetrics());

        Metrics metrics = new Metrics();
        hb.setMetrics(metrics);
        assertTrue(hb.isContainsMetrics());
        assertEquals(metrics, hb.getMetrics());
    }

    @Test
    public void testSetAndGetReadOnly() {
        AgentHeartbeat hb = new AgentHeartbeat();
        assertFalse(hb.isReadOnly());
        hb.setReadOnly(true);
        assertTrue(hb.isReadOnly());
    }

    @Test
    public void testSetContainsMetricsDirectly() {
        AgentHeartbeat hb = new AgentHeartbeat();
        hb.setContainsMetrics(true);
        assertTrue(hb.isContainsMetrics());
        hb.setContainsMetrics(false);
        assertFalse(hb.isContainsMetrics());
    }
}
