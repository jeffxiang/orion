package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.junit.Test;

import com.pinterest.orion.common.CmdResult.CmdState;

public class NodeCmdTest {

    @Test
    public void testDefaultConstructor() {
        NodeCmd cmd = new NodeCmd();
        assertTrue(cmd.getTimestamp() > 0);
    }

    @Test
    public void testParameterizedConstructor() {
        NodeCmd cmd = new NodeCmd("uuid-123", "restartService");
        assertEquals("uuid-123", cmd.getUuid());
        assertEquals("restartService", cmd.getCmdString());
        assertNotNull(cmd.getResult());
        assertEquals("uuid-123", cmd.getResult().getUuid());
    }

    @Test
    public void testSetAndGetUuid() {
        NodeCmd cmd = new NodeCmd();
        cmd.setUuid("test-uuid");
        assertEquals("test-uuid", cmd.getUuid());
    }

    @Test
    public void testSetAndGetTimestamp() {
        NodeCmd cmd = new NodeCmd();
        cmd.setTimestamp(500L);
        assertEquals(500L, cmd.getTimestamp());
    }

    @Test
    public void testSetAndGetCmdString() {
        NodeCmd cmd = new NodeCmd();
        cmd.setCmdString("stopService");
        assertEquals("stopService", cmd.getCmdString());
    }

    @Test
    public void testEqualsWithSameUuid() {
        NodeCmd cmd1 = new NodeCmd("uuid-1", "restart");
        NodeCmd cmd2 = new NodeCmd("uuid-1", "stop");
        assertTrue(cmd1.equals(cmd2));
    }

    @Test
    public void testEqualsWithDifferentUuid() {
        NodeCmd cmd1 = new NodeCmd("uuid-1", "restart");
        NodeCmd cmd2 = new NodeCmd("uuid-2", "restart");
        assertFalse(cmd1.equals(cmd2));
    }

    @Test
    public void testEqualsWithNonNodeCmd() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        assertFalse(cmd.equals("not a NodeCmd"));
    }

    @Test
    public void testIsCancelledWhenNotCancelled() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        assertFalse(cmd.isCancelled());
    }

    @Test
    public void testIsCancelledWhenCancelled() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        cmd.getResult().setState(CmdState.CANCELLED);
        assertTrue(cmd.isCancelled());
    }

    @Test
    public void testIsDoneWhenNotDone() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        assertFalse(cmd.isDone());
    }

    @Test
    public void testIsDoneWhenCompleted() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        cmd.getResult().setState(CmdState.COMPLETED);
        assertTrue(cmd.isDone());
    }

    @Test
    public void testCancelReturnsFalse() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        assertFalse(cmd.cancel(false));
    }

    @Test(expected = TimeoutException.class)
    public void testGetWithTimeoutThrowsTimeoutException() throws Exception {
        NodeCmd cmd = new NodeCmd("uuid-1", "restart");
        cmd.get(100, TimeUnit.MILLISECONDS);
    }

    @Test
    public void testGetWithTimeoutReturnsWhenCompleted() throws Exception {
        final NodeCmd cmd = new NodeCmd("uuid-1", "restart");

        Thread completer = new Thread(() -> {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            cmd.getResult().setState(CmdState.COMPLETED);
        });
        completer.start();

        CmdResult result = cmd.get(5, TimeUnit.SECONDS);
        assertEquals(CmdState.COMPLETED, result.getState());
        completer.join();
    }

    @Test
    public void testToString() {
        NodeCmd cmd = new NodeCmd("uuid-1", "restartService");
        String str = cmd.toString();
        assertTrue(str.contains("uuid-1"));
        assertTrue(str.contains("restartService"));
    }

    @Test
    public void testConstants() {
        assertEquals("restartService", NodeCmd.RESTART_CMD);
        assertEquals("startService", NodeCmd.START_CMD);
        assertEquals("stopService", NodeCmd.STOP_CMD);
        assertEquals("updateConfigs", NodeCmd.UPDATE_CONFIG_CMD);
        assertEquals("probeNetstat", NodeCmd.PROBE_NETSTAT);
    }
}
