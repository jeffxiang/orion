package com.pinterest.orion.metrics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import io.dropwizard.metrics5.Histogram;
import io.dropwizard.metrics5.MetricName;
import io.dropwizard.metrics5.UniformReservoir;

import org.junit.Before;
import org.junit.Test;

public class OpenTsdbMetricConverterTest {

    private OpenTsdbMetricConverter converter;
    private OpenTsdbClient.MetricsBuffer buffer;
    private static final Map<String, String> EMPTY_TAGS = Collections.emptyMap();

    @Before
    public void setUp() {
        converter = new OpenTsdbMetricConverter("orion", "testhost");
        buffer = new OpenTsdbClient.MetricsBuffer();
    }

    @Test
    public void testConvertCounter() {
        MetricName name = new MetricName("requests.total", EMPTY_TAGS);
        boolean result = converter.convertCounter(name, 1000, 42.0f, buffer);
        assertTrue(result);
        String output = buffer.toString();
        assertTrue(output.contains("put orion.requests.total 1000 42.0"));
        assertTrue(output.contains("host=testhost"));
    }

    @Test
    public void testConvertCounterWithTags() {
        Map<String, String> tags = new HashMap<>();
        tags.put("cluster", "prod");
        MetricName name = new MetricName("requests.total", tags);
        boolean result = converter.convertCounter(name, 2000, 10.5f, buffer);
        assertTrue(result);
        String output = buffer.toString();
        assertTrue(output.contains("put orion.requests.total 2000 10.5"));
        assertTrue(output.contains("cluster=prod"));
        assertTrue(output.contains("host=testhost"));
    }

    @Test
    public void testConvertGaugeWithNumber() {
        MetricName name = new MetricName("cpu.usage", EMPTY_TAGS);
        boolean result = converter.convertGauge(name, 3000, 75.5, buffer);
        assertTrue(result);
        String output = buffer.toString();
        assertTrue(output.contains("put orion.cpu.usage 3000"));
        assertTrue(output.contains("host=testhost"));
    }

    @Test
    public void testConvertGaugeWithNonNumber() {
        MetricName name = new MetricName("status", EMPTY_TAGS);
        boolean result = converter.convertGauge(name, 3000, "not_a_number", buffer);
        assertFalse(result);
        assertEquals("", buffer.toString());
    }

    @Test
    public void testConvertGaugeWithInteger() {
        MetricName name = new MetricName("active.connections", EMPTY_TAGS);
        boolean result = converter.convertGauge(name, 4000, 100, buffer);
        assertTrue(result);
        String output = buffer.toString();
        assertTrue(output.contains("put orion.active.connections 4000 100.0"));
    }

    @Test
    public void testConvertMetric() {
        MetricName name = new MetricName("response.time", EMPTY_TAGS);
        Histogram histogram = new Histogram(new UniformReservoir());
        histogram.update(10);
        histogram.update(20);
        histogram.update(30);
        histogram.update(100);

        boolean result = converter.convertMetric(name, 5000, histogram, buffer);
        assertTrue(result);
        String output = buffer.toString();
        assertTrue(output.contains("orion.response.time.p90"));
        assertTrue(output.contains("orion.response.time.p99"));
        assertTrue(output.contains("orion.response.time.max"));
        assertTrue(output.contains("orion.response.time.count"));
        assertTrue(output.contains("orion.response.time.avg"));
        assertTrue(output.contains("host=testhost"));
    }

    @Test
    public void testBufferReset() {
        MetricName name = new MetricName("test.metric", EMPTY_TAGS);
        converter.convertCounter(name, 1000, 1.0f, buffer);
        assertFalse(buffer.toString().isEmpty());
        buffer.reset();
        assertEquals("", buffer.toString());
    }

    @Test
    public void testMultipleMetricsInBuffer() {
        MetricName name1 = new MetricName("metric.one", EMPTY_TAGS);
        MetricName name2 = new MetricName("metric.two", EMPTY_TAGS);
        converter.convertCounter(name1, 1000, 1.0f, buffer);
        converter.convertCounter(name2, 1001, 2.0f, buffer);
        String output = buffer.toString();
        assertTrue(output.contains("orion.metric.one"));
        assertTrue(output.contains("orion.metric.two"));
    }
}
