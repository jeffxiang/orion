package com.pinterest.orion.core.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.UUID;

import org.junit.Test;

public class OrionUUIDTest {

    @Test
    public void testDefaultConstructor() {
        OrionUUID uuid = new OrionUUID();
        assertTrue(uuid.getTimestamp() > 0);
        assertNotNull(uuid.getUuid());
    }

    @Test
    public void testCreateFromString() {
        UUID expected = UUID.randomUUID();
        String uuidStr = "12345_" + expected.toString();
        OrionUUID uuid = OrionUUID.create(uuidStr);
        assertEquals(12345L, uuid.getTimestamp());
        assertEquals(expected, uuid.getUuid());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateFromInvalidStringNoUnderscore() {
        OrionUUID.create("invalid-no-underscore");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateFromInvalidStringMultipleUnderscores() {
        OrionUUID.create("123_456_789");
    }

    @Test
    public void testToString() {
        UUID expected = UUID.randomUUID();
        String uuidStr = "67890_" + expected.toString();
        OrionUUID uuid = OrionUUID.create(uuidStr);
        assertEquals(uuidStr, uuid.toString());
    }

    @Test
    public void testToStringRoundTrip() {
        OrionUUID uuid = new OrionUUID();
        String str = uuid.toString();
        OrionUUID parsed = OrionUUID.create(str);
        assertEquals(uuid.getTimestamp(), parsed.getTimestamp());
        assertEquals(uuid.getUuid(), parsed.getUuid());
    }

    @Test
    public void testCompareToSameTimestamp() {
        UUID uuid1 = UUID.randomUUID();
        UUID uuid2 = UUID.randomUUID();
        OrionUUID a = OrionUUID.create("1000_" + uuid1.toString());
        OrionUUID b = OrionUUID.create("1000_" + uuid2.toString());
        // compareTo compares other's uuid to this's uuid when timestamps are equal
        int result = a.compareTo(b);
        assertNotEquals(0, result);
    }

    @Test
    public void testCompareToDifferentTimestamp() {
        UUID uuid1 = UUID.randomUUID();
        OrionUUID earlier = OrionUUID.create("1000_" + uuid1.toString());
        OrionUUID later = OrionUUID.create("2000_" + uuid1.toString());
        // compareTo uses o.timestamp compared to this.timestamp (descending order)
        assertTrue(earlier.compareTo(later) > 0);
        assertTrue(later.compareTo(earlier) < 0);
    }

    @Test
    public void testEqualsSameValues() {
        UUID uuid = UUID.randomUUID();
        OrionUUID a = OrionUUID.create("5000_" + uuid.toString());
        OrionUUID b = OrionUUID.create("5000_" + uuid.toString());
        assertTrue(a.equals(b));
    }

    @Test
    public void testEqualsDifferentTimestamp() {
        UUID uuid = UUID.randomUUID();
        OrionUUID a = OrionUUID.create("1000_" + uuid.toString());
        OrionUUID b = OrionUUID.create("2000_" + uuid.toString());
        assertFalse(a.equals(b));
    }

    @Test
    public void testEqualsDifferentUuid() {
        OrionUUID a = OrionUUID.create("1000_" + UUID.randomUUID().toString());
        OrionUUID b = OrionUUID.create("1000_" + UUID.randomUUID().toString());
        assertFalse(a.equals(b));
    }

    @Test
    public void testEqualsNull() {
        OrionUUID a = new OrionUUID();
        assertFalse(a.equals(null));
    }

    @Test
    public void testEqualsSameObject() {
        OrionUUID a = new OrionUUID();
        assertTrue(a.equals(a));
    }

    @Test
    public void testEqualsWithDifferentType() {
        OrionUUID a = new OrionUUID();
        assertFalse(a.equals("string"));
    }
}
