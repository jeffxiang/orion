package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class StatusInfoTest {

    @Test
    public void testDefaultConstructor() {
        StatusInfo info = new StatusInfo();
        assertEquals(0, info.getUptime());
        assertNull(info.getStatusType());
        assertNull(info.getReason());
    }

    @Test
    public void testStatusTypeConstructor() {
        StatusInfo info = new StatusInfo(StatusType.OK);
        assertEquals(StatusType.OK, info.getStatusType());
    }

    @Test
    public void testSetAndGetUptime() {
        StatusInfo info = new StatusInfo();
        info.setUptime(86400000L);
        assertEquals(86400000L, info.getUptime());
    }

    @Test
    public void testSetAndGetStatusType() {
        StatusInfo info = new StatusInfo();
        info.setStatusType(StatusType.ERROR);
        assertEquals(StatusType.ERROR, info.getStatusType());
    }

    @Test
    public void testSetAndGetReason() {
        StatusInfo info = new StatusInfo();
        info.setReason("Disk full");
        assertEquals("Disk full", info.getReason());
    }

    @Test
    public void testAllStatusTypes() {
        StatusInfo info = new StatusInfo();

        info.setStatusType(StatusType.OK);
        assertEquals(StatusType.OK, info.getStatusType());

        info.setStatusType(StatusType.UPGRADE);
        assertEquals(StatusType.UPGRADE, info.getStatusType());

        info.setStatusType(StatusType.ERROR);
        assertEquals(StatusType.ERROR, info.getStatusType());

        info.setStatusType(StatusType.UNKNOWN);
        assertEquals(StatusType.UNKNOWN, info.getStatusType());
    }
}
