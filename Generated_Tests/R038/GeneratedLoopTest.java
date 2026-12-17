package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.junit.Test;
import static org.junit.Assert.*;

public class SubTypeValidatorTest extends TestCase {

    @Test
    public void testValidType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext();
        JavaType type = TypeFactory.instance().constructType(Object.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testInvalidType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext();
        JavaType type = TypeFactory.instance().constructType(String.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames.add("java.lang.String");
        try {
            validator.validateSubType(ctxt, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            // expected
        }
    }

    @Test
    public void testSpringFrameworkType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext();
        JavaType type = TypeFactory.instance().constructType(Object.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames.add("AbstractBeanFactoryPointcutAdvisor");
        validator._cfgIllegalClassNames.add("AbstractApplicationContext");
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testZeroIterations() throws Exception {
        DeserializationContext ctxt = new DeserializationContext();
        JavaType type = TypeFactory.instance().constructType(Object.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames.add("java.lang.Object");
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testOneIteration() throws Exception {
        DeserializationContext ctxt = new DeserializationContext();
        JavaType type = TypeFactory.instance().constructType(String.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames.add("java.lang.String");
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testMultipleIterations() throws Exception {
        DeserializationContext ctxt = new DeserializationContext();
        JavaType type = TypeFactory.instance().constructType(Object.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames.add("java.lang.Object");
        validator._cfgIllegalClassNames.add("java.lang.String");
        validator.validateSubType(ctxt, type);
    }
}
