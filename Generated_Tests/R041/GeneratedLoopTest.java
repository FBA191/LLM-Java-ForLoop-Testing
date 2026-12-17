package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.LinkedNode;
import org.junit.Test;
import static org.junit.Assert.*;

public class SubTypeValidatorTest extends TestCase {

    @Test
    public void testValidType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(Object.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testInvalidType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(String.class);
        SubTypeValidator validator = new SubTypeValidator();
        try {
            validator.validateSubType(ctxt, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            // expected
        }
    }

    @Test
    public void testSpringFrameworkType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(AbstractPointcutAdvisor.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testApplicationContextType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(AbstractApplicationContext.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testPrefixString() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(com.fasterxml.jackson.databind.cfg.ContextAttributes.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testNullContext() throws Exception {
        SubTypeValidator validator = new SubTypeValidator();
        try {
            validator.validateSubType(null, TypeFactory.instance().constructType(Object.class));
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }

    @Test
    public void testNullType() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        try {
            SubTypeValidator validator = new SubTypeValidator();
            validator.validateSubType(ctxt, null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }
}
