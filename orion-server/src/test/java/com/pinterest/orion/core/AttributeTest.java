package com.pinterest.orion.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

public class AttributeTest {

    @Test
    public void testDefaultConstructor() {
        Attribute attr = new Attribute();
        assertNull(attr.getPublishingSensors());
        assertNull(attr.getValue());
        assertEquals(0, attr.getUpdateTimestamp());
        assertFalse(attr.isHidden());
    }

    @Test
    public void testThreeArgConstructor() {
        Set<String> sensors = new HashSet<>();
        sensors.add("sensor1");
        Attribute attr = new Attribute(sensors, "value1", 12345L);
        assertEquals(sensors, attr.getPublishingSensors());
        assertEquals("value1", attr.getValue());
        assertEquals(12345L, attr.getUpdateTimestamp());
        assertFalse(attr.isHidden());
    }

    @Test
    public void testFourArgConstructor() {
        Set<String> sensors = new HashSet<>();
        sensors.add("sensor1");
        Attribute attr = new Attribute(sensors, "hidden_value", 99999L, true);
        assertEquals("hidden_value", attr.getValue());
        assertTrue(attr.isHidden());
    }

    @Test
    public void testSetAndGetPublishingSensors() {
        Attribute attr = new Attribute();
        Set<String> sensors = new HashSet<>();
        sensors.add("KafkaSensor");
        sensors.add("BrokerSensor");
        attr.setPublishingSensors(sensors);
        assertEquals(2, attr.getPublishingSensors().size());
        assertTrue(attr.getPublishingSensors().contains("KafkaSensor"));
    }

    @Test
    public void testSetAndGetValue() {
        Attribute attr = new Attribute();
        attr.setValue(42);
        Integer val = attr.getValue();
        assertEquals(Integer.valueOf(42), val);
    }

    @Test
    public void testSetAndGetUpdateTimestamp() {
        Attribute attr = new Attribute();
        attr.setUpdateTimestamp(1000000L);
        assertEquals(1000000L, attr.getUpdateTimestamp());
    }

    @Test
    public void testEqualsWithSameValue() {
        Set<String> sensors = new HashSet<>();
        Attribute attr1 = new Attribute(sensors, "same", 100L);
        Attribute attr2 = new Attribute(sensors, "same", 200L);
        assertTrue(attr1.equals(attr2));
    }

    @Test
    public void testEqualsWithDifferentValue() {
        Set<String> sensors = new HashSet<>();
        Attribute attr1 = new Attribute(sensors, "value1", 100L);
        Attribute attr2 = new Attribute(sensors, "value2", 100L);
        assertFalse(attr1.equals(attr2));
    }

    @Test
    public void testEqualsSameObject() {
        Set<String> sensors = new HashSet<>();
        Attribute attr = new Attribute(sensors, "value", 100L);
        assertTrue(attr.equals(attr));
    }

    @Test
    public void testEqualsWithNonAttribute() {
        Set<String> sensors = new HashSet<>();
        Attribute attr = new Attribute(sensors, "value", 100L);
        assertFalse(attr.equals("not an attribute"));
    }

    @Test
    public void testToString() {
        Set<String> sensors = new HashSet<>();
        sensors.add("testSensor");
        Attribute attr = new Attribute(sensors, "testVal", 555L);
        String str = attr.toString();
        assertTrue(str.contains("testVal"));
        assertTrue(str.contains("555"));
    }
}
