package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class MetricTest {

    @Test
    public void testDefaultConstructor() {
        Metric metric = new Metric();
        assertNull(metric.getSeries());
        assertNull(metric.getTags());
        assertEquals(0, metric.getTimestamp());
        assertNull(metric.getValues());
        assertNull(metric.getTransmission());
    }

    @Test
    public void testParameterizedConstructor() {
        Map<String, String> tags = new HashMap<>();
        tags.put("host", "localhost");
        List<Value> values = new ArrayList<>();
        values.add(new Value(MetricType.GAUGE, "cpu", 75.0));
        Set<String> transmission = new HashSet<>();
        transmission.add("opentsdb");

        Metric metric = new Metric("cpu.usage", tags, 1000L, values, transmission);

        assertEquals("cpu.usage", metric.getSeries());
        assertEquals(tags, metric.getTags());
        assertEquals(1000L, metric.getTimestamp());
        assertEquals(1, metric.getValues().size());
        assertEquals(transmission, metric.getTransmission());
    }

    @Test
    public void testSetAndGetSeries() {
        Metric metric = new Metric();
        metric.setSeries("network.bytes_in");
        assertEquals("network.bytes_in", metric.getSeries());
    }

    @Test
    public void testSetAndGetTags() {
        Metric metric = new Metric();
        Map<String, String> tags = new HashMap<>();
        tags.put("cluster", "prod");
        tags.put("region", "us-east-1");
        metric.setTags(tags);
        assertEquals(2, metric.getTags().size());
        assertEquals("prod", metric.getTags().get("cluster"));
    }

    @Test
    public void testSetAndGetTimestamp() {
        Metric metric = new Metric();
        metric.setTimestamp(9999999L);
        assertEquals(9999999L, metric.getTimestamp());
    }

    @Test
    public void testSetAndGetValues() {
        Metric metric = new Metric();
        List<Value> values = new ArrayList<>();
        values.add(new Value(MetricType.COUNTER, "requests", 100.0));
        metric.setValues(values);
        assertEquals(1, metric.getValues().size());
        assertEquals("requests", metric.getValues().get(0).getName());
    }

    @Test
    public void testAddToValues() {
        List<Value> values = new ArrayList<>();
        Metric metric = new Metric("test", new HashMap<>(), 0L, values, null);
        metric.addToValues(new Value(MetricType.GAUGE, "mem", 512.0));
        assertEquals(1, metric.getValues().size());
        metric.addToValues(new Value(MetricType.GAUGE, "disk", 1024.0));
        assertEquals(2, metric.getValues().size());
    }

    @Test
    public void testSetAndGetTransmission() {
        Metric metric = new Metric();
        Set<String> transmission = new HashSet<>();
        transmission.add("kafka");
        transmission.add("opentsdb");
        metric.setTransmission(transmission);
        assertEquals(2, metric.getTransmission().size());
        assertTrue(metric.getTransmission().contains("kafka"));
    }

    @Test
    public void testToString() {
        Map<String, String> tags = new HashMap<>();
        tags.put("host", "node1");
        List<Value> values = new ArrayList<>();
        values.add(new Value(MetricType.GAUGE, "cpu", 50.0));
        Metric metric = new Metric("cpu.idle", tags, 12345L, values, null);
        String str = metric.toString();
        assertTrue(str.contains("cpu.idle"));
        assertTrue(str.contains("12345"));
    }
}
