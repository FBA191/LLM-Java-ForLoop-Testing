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
    public void testSpringFrameworkTypeWithSuperclass() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(AbstractBeanFactoryPointcutAdvisor.class);
        SubTypeValidator validator = new SubTypeValidator();
        validator.validateSubType(ctxt, type);
    }

    @Test
    public void testIllegalClassName() throws Exception {
        DeserializationContext ctxt = new DeserializationContext(new DeserializerFactory());
        JavaType type = TypeFactory.instance().constructType(Class.forName("com.example.IllegalClass"));
        SubTypeValidator validator = new SubTypeValidator();
        try {
            validator.validateSubType(ctxt, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            // expected
        }
    }
}
