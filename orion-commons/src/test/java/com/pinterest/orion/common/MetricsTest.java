package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

public class MetricsTest {

    @Test
    public void testDefaultConstructor() {
        Metrics metrics = new Metrics();
        assertNotNull(metrics.getMetrics());
        assertTrue(metrics.getMetrics().isEmpty());
    }

    @Test
    public void testSetMetrics() {
        Metrics metrics = new Metrics();
        List<Metric> metricList = new ArrayList<>();
        metricList.add(new Metric());
        metricList.add(new Metric());
        metrics.setMetrics(metricList);
        assertEquals(2, metrics.getMetrics().size());
    }

    @Test
    public void testAddToMetrics() {
        Metrics metrics = new Metrics();
        Metric m1 = new Metric();
        m1.setSeries("series1");
        metrics.addToMetrics(m1);
        assertEquals(1, metrics.getMetrics().size());
        assertEquals("series1", metrics.getMetrics().get(0).getSeries());

        Metric m2 = new Metric();
        m2.setSeries("series2");
        metrics.addToMetrics(m2);
        assertEquals(2, metrics.getMetrics().size());
    }
}
