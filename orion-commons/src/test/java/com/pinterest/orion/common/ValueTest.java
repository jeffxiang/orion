package com.pinterest.orion.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ValueTest {

    @Test
    public void testDefaultConstructor() {
        Value value = new Value();
        assertNull(value.getType());
        assertNull(value.getName());
        assertEquals(0.0, value.getValue(), 0.0);
        assertFalse(value.isFp());
    }

    @Test
    public void testThreeArgConstructor() {
        Value value = new Value(MetricType.GAUGE, "cpu.usage", 75.5);
        assertEquals(MetricType.GAUGE, value.getType());
        assertEquals("cpu.usage", value.getName());
        assertEquals(75.5, value.getValue(), 0.001);
        assertFalse(value.isFp());
    }

    @Test
    public void testFourArgConstructor() {
        Value value = new Value(MetricType.COUNTER, "requests", 100.0, true);
        assertEquals(MetricType.COUNTER, value.getType());
        assertEquals("requests", value.getName());
        assertEquals(100.0, value.getValue(), 0.001);
        assertTrue(value.isFp());
    }

    @Test
    public void testSetAndGetType() {
        Value value = new Value();
        value.setType(MetricType.HISTOGRAM);
        assertEquals(MetricType.HISTOGRAM, value.getType());
    }

    @Test
    public void testSetAndGetName() {
        Value value = new Value();
        value.setName("memory.used");
        assertEquals("memory.used", value.getName());
    }

    @Test
    public void testSetAndGetValue() {
        Value value = new Value();
        value.setValue(3.14159);
        assertEquals(3.14159, value.getValue(), 0.00001);
    }

    @Test
    public void testGetValueAsLong() {
        Value value = new Value(MetricType.GAUGE, "count", 42.7);
        assertEquals(42L, value.getValueAsLong());
    }

    @Test
    public void testGetValueAsLongNegative() {
        Value value = new Value(MetricType.GAUGE, "count", -10.9);
        assertEquals(-10L, value.getValueAsLong());
    }

    @Test
    public void testSetAndGetFp() {
        Value value = new Value();
        assertFalse(value.isFp());
        value.setFp(true);
        assertTrue(value.isFp());
    }

    @Test
    public void testToString() {
        Value value = new Value(MetricType.GAUGE, "cpu", 99.9, true);
        String str = value.toString();
        assertTrue(str.contains("GAUGE"));
        assertTrue(str.contains("cpu"));
        assertTrue(str.contains("99.9"));
        assertTrue(str.contains("true"));
    }
}
