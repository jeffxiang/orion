package com.pinterest.orion.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

public class ClusterCostTest {

    @Test
    public void testDefaultConstructor() {
        ClusterCost cost = new ClusterCost();
        assertEquals(0.0, cost.getNodeCost(), 0.0);
        assertNotNull(cost.getEntityCostMap());
        assertTrue(cost.getEntityCostMap().isEmpty());
    }

    @Test
    public void testSetAndGetNodeCost() {
        ClusterCost cost = new ClusterCost();
        cost.setNodeCost(150.75);
        assertEquals(150.75, cost.getNodeCost(), 0.001);
    }

    @Test
    public void testSetAndGetEntityCostMap() {
        ClusterCost cost = new ClusterCost();
        Map<String, ClusterCost.EntityCost> map = new HashMap<>();
        map.put("topic1", new ClusterCost.EntityCost(10.0, 5.0));
        map.put("topic2", new ClusterCost.EntityCost(20.0, 8.0));
        cost.setEntityCostMap(map);
        assertEquals(2, cost.getEntityCostMap().size());
    }

    @Test
    public void testEntityCostConstructor() {
        ClusterCost.EntityCost entityCost = new ClusterCost.EntityCost(25.5, 12.3);
        assertEquals(25.5, entityCost.getNetworkCost(), 0.001);
        assertEquals(12.3, entityCost.getNodeCost(), 0.001);
    }

    @Test
    public void testEntityCostSetAndGetNetworkCost() {
        ClusterCost.EntityCost entityCost = new ClusterCost.EntityCost(0.0, 0.0);
        entityCost.setNetworkCost(99.9);
        assertEquals(99.9, entityCost.getNetworkCost(), 0.001);
    }

    @Test
    public void testEntityCostSetAndGetNodeCost() {
        ClusterCost.EntityCost entityCost = new ClusterCost.EntityCost(0.0, 0.0);
        entityCost.setNodeCost(55.5);
        assertEquals(55.5, entityCost.getNodeCost(), 0.001);
    }

    @Test
    public void testEntityCostMapOperations() {
        ClusterCost cost = new ClusterCost();
        cost.getEntityCostMap().put("entity-a", new ClusterCost.EntityCost(100.0, 50.0));
        assertEquals(1, cost.getEntityCostMap().size());
        assertEquals(100.0, cost.getEntityCostMap().get("entity-a").getNetworkCost(), 0.001);
        assertEquals(50.0, cost.getEntityCostMap().get("entity-a").getNodeCost(), 0.001);
    }
}
