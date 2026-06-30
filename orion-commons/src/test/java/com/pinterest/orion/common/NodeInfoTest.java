package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class NodeInfoTest {

    @Test
    public void testDefaultValues() {
        NodeInfo info = new NodeInfo();
        assertEquals(0, info.getTimestamp());
        assertNull(info.getNodeId());
        assertNull(info.getHostname());
        assertNull(info.getIp());
        assertNull(info.getClusterId());
        assertEquals(0, info.getServicePort());
        assertEquals(0, info.getLocaltime());
        assertNull(info.getRack());
        assertNull(info.getNodeType());
        assertNull(info.getServiceInfo());
        assertNull(info.getAgentSettings());
        assertNull(info.getEnvironment());
        assertNotNull(info.getBrokersets());
        assertTrue(info.getBrokersets().isEmpty());
    }

    @Test
    public void testSetAndGetTimestamp() {
        NodeInfo info = new NodeInfo();
        info.setTimestamp(123456789L);
        assertEquals(123456789L, info.getTimestamp());
    }

    @Test
    public void testSetAndGetNodeId() {
        NodeInfo info = new NodeInfo();
        info.setNodeId("node-1");
        assertEquals("node-1", info.getNodeId());
    }

    @Test
    public void testSetAndGetHostname() {
        NodeInfo info = new NodeInfo();
        info.setHostname("host.example.com");
        assertEquals("host.example.com", info.getHostname());
    }

    @Test
    public void testSetAndGetIp() {
        NodeInfo info = new NodeInfo();
        info.setIp("192.168.1.1");
        assertEquals("192.168.1.1", info.getIp());
    }

    @Test
    public void testSetAndGetClusterId() {
        NodeInfo info = new NodeInfo();
        info.setClusterId("cluster-1");
        assertEquals("cluster-1", info.getClusterId());
    }

    @Test
    public void testSetAndGetServicePort() {
        NodeInfo info = new NodeInfo();
        info.setServicePort(9092);
        assertEquals(9092, info.getServicePort());
    }

    @Test
    public void testSetAndGetLocaltime() {
        NodeInfo info = new NodeInfo();
        info.setLocaltime(987654321L);
        assertEquals(987654321L, info.getLocaltime());
    }

    @Test
    public void testSetAndGetRack() {
        NodeInfo info = new NodeInfo();
        info.setRack("us-east-1a");
        assertEquals("us-east-1a", info.getRack());
    }

    @Test
    public void testSetAndGetNodeType() {
        NodeInfo info = new NodeInfo();
        info.setNodeType("kafka-broker");
        assertEquals("kafka-broker", info.getNodeType());
    }

    @Test
    public void testSetAndGetServiceInfo() {
        NodeInfo info = new NodeInfo();
        Map<String, String> serviceInfo = new HashMap<>();
        serviceInfo.put("version", "2.8.0");
        info.setServiceInfo(serviceInfo);
        assertEquals("2.8.0", info.getServiceInfo().get("version"));
    }

    @Test
    public void testSetAndGetAgentSettings() {
        NodeInfo info = new NodeInfo();
        Map<String, String> agentSettings = new HashMap<>();
        agentSettings.put("interval", "30");
        info.setAgentSettings(agentSettings);
        assertEquals("30", info.getAgentSettings().get("interval"));
    }

    @Test
    public void testSetAndGetEnvironment() {
        NodeInfo info = new NodeInfo();
        Map<String, String> environment = new HashMap<>();
        environment.put("JAVA_HOME", "/usr/lib/jvm/java-8");
        info.setEnvironment(environment);
        assertEquals("/usr/lib/jvm/java-8", info.getEnvironment().get("JAVA_HOME"));
    }

    @Test
    public void testSetAndGetBrokersets() {
        NodeInfo info = new NodeInfo();
        Set<String> brokersets = new HashSet<>();
        brokersets.add("brokerset-1");
        brokersets.add("brokerset-2");
        info.setBrokersets(brokersets);
        assertEquals(2, info.getBrokersets().size());
        assertTrue(info.getBrokersets().contains("brokerset-1"));
    }

    @Test
    public void testSetAndGetBrokerStatus() {
        NodeInfo info = new NodeInfo();
        Map<String, String> brokerStatus = new HashMap<>();
        brokerStatus.put("underReplicated", "0");
        info.setBrokerStatus(brokerStatus);
        assertEquals("0", info.getBrokerStatus().get("underReplicated"));
    }

    @Test
    public void testSetAndGetRawBrokerStatus() {
        NodeInfo info = new NodeInfo();
        Map<String, Double> rawBrokerStatus = new HashMap<>();
        rawBrokerStatus.put("cpuUsage", 75.5);
        info.setRawBrokerStatus(rawBrokerStatus);
        assertEquals(75.5, info.getRawBrokerStatus().get("cpuUsage"), 0.01);
    }

    @Test
    public void testToString() {
        NodeInfo info = new NodeInfo();
        info.setNodeId("node-1");
        info.setHostname("host.example.com");
        info.setClusterId("cluster-1");
        String str = info.toString();
        assertTrue(str.contains("node-1"));
        assertTrue(str.contains("host.example.com"));
        assertTrue(str.contains("cluster-1"));
    }
}
