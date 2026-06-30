package com.pinterest.orion.core;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class UtilizationTest {

    @Test
    public void testDefaultConstructor() {
        Utilization util = new Utilization();
        assertEquals(0.0, util.getNetworkUtilizationInMBPerSecond(), 0.0);
        assertEquals(0.0, util.getDiskUtilizationInMB(), 0.0);
        assertEquals(0.0, util.getMemoryUtilizationInMB(), 0.0);
        assertEquals(0.0, util.getCpuUtilizationInPercentage(), 0.0);
    }

    @Test
    public void testTwoArgConstructor() {
        Utilization util = new Utilization(100.5, 500.0);
        assertEquals(100.5, util.getNetworkUtilizationInMBPerSecond(), 0.001);
        assertEquals(500.0, util.getDiskUtilizationInMB(), 0.001);
        assertEquals(0.0, util.getMemoryUtilizationInMB(), 0.0);
        assertEquals(0.0, util.getCpuUtilizationInPercentage(), 0.0);
    }

    @Test
    public void testThreeArgConstructor() {
        Utilization util = new Utilization(50.0, 200.0, 1024.0);
        assertEquals(50.0, util.getNetworkUtilizationInMBPerSecond(), 0.001);
        assertEquals(200.0, util.getDiskUtilizationInMB(), 0.001);
        assertEquals(1024.0, util.getMemoryUtilizationInMB(), 0.001);
        assertEquals(0.0, util.getCpuUtilizationInPercentage(), 0.0);
    }

    @Test
    public void testFourArgConstructor() {
        Utilization util = new Utilization(75.0, 300.0, 2048.0, 85.5);
        assertEquals(75.0, util.getNetworkUtilizationInMBPerSecond(), 0.001);
        assertEquals(300.0, util.getDiskUtilizationInMB(), 0.001);
        assertEquals(2048.0, util.getMemoryUtilizationInMB(), 0.001);
        assertEquals(85.5, util.getCpuUtilizationInPercentage(), 0.001);
    }

    @Test
    public void testSetAndGetNetworkUtilization() {
        Utilization util = new Utilization();
        util.setNetworkUtilizationInMBPerSecond(125.7);
        assertEquals(125.7, util.getNetworkUtilizationInMBPerSecond(), 0.001);
    }

    @Test
    public void testSetAndGetDiskUtilization() {
        Utilization util = new Utilization();
        util.setDiskUtilizationInMB(4096.0);
        assertEquals(4096.0, util.getDiskUtilizationInMB(), 0.001);
    }

    @Test
    public void testSetAndGetMemoryUtilization() {
        Utilization util = new Utilization();
        util.setMemoryUtilizationInMB(8192.0);
        assertEquals(8192.0, util.getMemoryUtilizationInMB(), 0.001);
    }

    @Test
    public void testSetAndGetCpuUtilization() {
        Utilization util = new Utilization();
        util.setCpuUtilizationInPercentage(99.9);
        assertEquals(99.9, util.getCpuUtilizationInPercentage(), 0.001);
    }
}
