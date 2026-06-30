package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.pinterest.orion.common.CmdResult.CmdState;

public class CmdResultTest {

    @Test
    public void testDefaultConstructor() {
        CmdResult result = new CmdResult();
        assertEquals(CmdState.INIT, result.getState());
        assertEquals(-10000, result.getExitCode());
        assertEquals("", result.getOut());
        assertEquals("", result.getErr());
        assertNull(result.getUuid());
    }

    @Test
    public void testParameterizedConstructor() {
        CmdResult result = new CmdResult("test-uuid", CmdState.COMPLETED, (short) 0, "output", "error");
        assertEquals("test-uuid", result.getUuid());
        assertEquals(CmdState.COMPLETED, result.getState());
        assertEquals(0, result.getExitCode());
        assertEquals("output", result.getOut());
        assertEquals("error", result.getErr());
    }

    @Test
    public void testUuidConstructor() {
        CmdResult result = new CmdResult("my-uuid");
        assertEquals("my-uuid", result.getUuid());
        assertEquals(CmdState.INIT, result.getState());
    }

    @Test
    public void testSetAndGetExitCode() {
        CmdResult result = new CmdResult();
        result.setExitCode((short) 42);
        assertEquals(42, result.getExitCode());
    }

    @Test
    public void testSetAndGetOut() {
        CmdResult result = new CmdResult();
        result.setOut("hello world");
        assertEquals("hello world", result.getOut());
    }

    @Test
    public void testSetOutNull() {
        CmdResult result = new CmdResult();
        result.setOut(null);
        assertEquals("", result.getOut());
    }

    @Test
    public void testSetAndGetErr() {
        CmdResult result = new CmdResult();
        result.setErr("error message");
        assertEquals("error message", result.getErr());
    }

    @Test
    public void testSetErrNull() {
        CmdResult result = new CmdResult();
        result.setErr(null);
        assertEquals("", result.getErr());
    }

    @Test
    public void testSetAndGetState() {
        CmdResult result = new CmdResult();
        result.setState(CmdState.RUNNING);
        assertEquals(CmdState.RUNNING, result.getState());
    }

    @Test
    public void testHasCompleted() {
        CmdResult result = new CmdResult();
        assertFalse(result.hasCompleted());

        result.setState(CmdState.RUNNING);
        assertFalse(result.hasCompleted());

        result.setState(CmdState.COMPLETED);
        assertTrue(result.hasCompleted());

        result.setState(CmdState.CANCELLED);
        assertFalse(result.hasCompleted());
    }

    @Test
    public void testAppendOut() {
        CmdResult result = new CmdResult();
        result.appendOut("line1");
        String out = result.getOut();
        assertTrue(out.contains("line1"));
        assertTrue(out.contains("\t"));
    }

    @Test
    public void testAppendErr() {
        CmdResult result = new CmdResult();
        result.appendErr("error1");
        String err = result.getErr();
        assertTrue(err.contains("error1"));
        assertTrue(err.contains("\t"));
    }

    @Test
    public void testToString() {
        CmdResult result = new CmdResult("uuid1", CmdState.COMPLETED, (short) 0, "out", "err");
        String str = result.toString();
        assertTrue(str.contains("COMPLETED"));
        assertTrue(str.contains("out"));
        assertTrue(str.contains("err"));
    }

    @Test
    public void testSetAndGetUuid() {
        CmdResult result = new CmdResult();
        result.setUuid("new-uuid");
        assertEquals("new-uuid", result.getUuid());
    }
}
