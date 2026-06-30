package com.pinterest.orion.core.actions.schema;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

public class ActionSchemaTest {

    @Test
    public void testDefaultConstructor() {
        ActionSchema schema = new ActionSchema();
        assertNull(schema.getActionKey());
        assertNull(schema.getDisplayName());
        assertNull(schema.getLabel());
        assertNull(schema.getIcon());
        assertNull(schema.getAttributes());
    }

    @Test
    public void testParameterizedConstructor() {
        AttributeSchema attrs = new AttributeSchema();
        attrs.addValue(new TextValue("field1", "Field 1", true));

        ActionSchema schema = new ActionSchema("restart", "Restart Broker", "Restart", "refresh", attrs);
        assertEquals("restart", schema.getActionKey());
        assertEquals("Restart Broker", schema.getDisplayName());
        assertEquals("Restart", schema.getLabel());
        assertEquals("refresh", schema.getIcon());
        assertEquals(1, schema.getAttributes().size());
    }

    @Test
    public void testSetAndGetActionKey() {
        ActionSchema schema = new ActionSchema();
        schema.setActionKey("decommission");
        assertEquals("decommission", schema.getActionKey());
    }

    @Test
    public void testSetAndGetDisplayName() {
        ActionSchema schema = new ActionSchema();
        schema.setDisplayName("Decommission Broker");
        assertEquals("Decommission Broker", schema.getDisplayName());
    }

    @Test
    public void testSetAndGetLabel() {
        ActionSchema schema = new ActionSchema();
        schema.setLabel("Decommission");
        assertEquals("Decommission", schema.getLabel());
    }

    @Test
    public void testSetAndGetIcon() {
        ActionSchema schema = new ActionSchema();
        schema.setIcon("delete");
        assertEquals("delete", schema.getIcon());
    }

    @Test
    public void testSetAndGetAttributes() {
        ActionSchema schema = new ActionSchema();
        AttributeSchema attrs = new AttributeSchema();
        attrs.addValue(new TextValue("nodeId", "Node ID", true));
        schema.setAttributes(attrs);
        List<Value> values = schema.getAttributes();
        assertEquals(1, values.size());
        assertEquals("nodeId", values.get(0).getName());
    }

    @Test
    public void testGetAttributesReturnsNullWhenNotSet() {
        ActionSchema schema = new ActionSchema();
        assertNull(schema.getAttributes());
    }

    @Test
    public void testTextValueType() {
        TextValue textValue = new TextValue("name", "Name", true);
        assertEquals("textField", textValue.getType());
        assertEquals("name", textValue.getName());
        assertEquals("Name", textValue.getLabel());
        assertTrue(textValue.isRequired());
    }

    @Test
    public void testTextEnumValueType() {
        TextEnumValue enumValue = new TextEnumValue("cluster", "Cluster", false);
        assertEquals("select", enumValue.getType());
        assertEquals("cluster", enumValue.getName());
        assertEquals("Cluster", enumValue.getLabel());
        assertFalse(enumValue.isRequired());
    }

    @Test
    public void testTextEnumValueAddOption() {
        TextEnumValue enumValue = new TextEnumValue("env", "Environment", true);
        TextEnumValue result = enumValue.addOption("Production", "prod");
        assertEquals(enumValue, result);
    }

    @Test
    public void testTextEnumValueAddOptions() {
        TextEnumValue enumValue = new TextEnumValue("region", "Region", true);
        Map<String, String> options = new HashMap<>();
        options.put("US East", "us-east-1");
        options.put("US West", "us-west-2");
        TextEnumValue result = enumValue.addOptions(options);
        assertEquals(enumValue, result);
    }

    @Test
    public void testAttributeSchemaAddValue() {
        AttributeSchema schema = new AttributeSchema();
        TextValue val = new TextValue("test", "Test", false);
        AttributeSchema result = schema.addValue(val);
        assertEquals(schema, result);
        assertEquals(1, schema.getAttributes().size());
    }

    @Test
    public void testAttributeSchemaAddValueNull() {
        AttributeSchema schema = new AttributeSchema();
        schema.addValue(null);
        assertEquals(0, schema.getAttributes().size());
    }

    @Test
    public void testAttributeSchemaAddSchema() {
        AttributeSchema schema1 = new AttributeSchema();
        schema1.addValue(new TextValue("a", "A", true));

        AttributeSchema schema2 = new AttributeSchema();
        schema2.addValue(new TextValue("b", "B", false));

        schema1.addSchema(schema2);
        assertEquals(2, schema1.getAttributes().size());
    }

    @Test
    public void testAttributeSchemaAddSchemaNull() {
        AttributeSchema schema = new AttributeSchema();
        schema.addValue(new TextValue("a", "A", true));
        schema.addSchema(null);
        assertEquals(1, schema.getAttributes().size());
    }

    @Test
    public void testValueSetters() {
        TextValue value = new TextValue("original", "Original", true);
        value.setName("updated");
        value.setLabel("Updated");
        value.setRequired(false);
        assertEquals("updated", value.getName());
        assertEquals("Updated", value.getLabel());
        assertFalse(value.isRequired());
    }
}
