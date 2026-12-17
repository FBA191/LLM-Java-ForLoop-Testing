package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testZeroIterations() {
        SubTypeValidator validator = new SubTypeValidator();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(Object.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, which is the expected behavior
    }

    @Test
    public void testOneIteration() {
        SubTypeValidator validator = new SubTypeValidator();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(String.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, which is the expected behavior
    }

    @Test
    public void testMultipleIterations() {
        SubTypeValidator validator = new SubTypeValidator();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(Class.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, which is the expected behavior
    }

    @Test
    public void testIllegalClass() {
        SubTypeValidator validator = new SubTypeValidator();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(IllegalClass.class);
        try {
            validator.validateSubType(ctxt, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            // Expected behavior
        }
    }

    @Test
    public void testSpringFrameworkType() {
        SubTypeValidator validator = new SubTypeValidator();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(AbstractBeanFactoryPointcutAdvisor.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, which is the expected behavior
    }

    @Test
    public void testApplicationContext() {
        SubTypeValidator validator = new SubTypeValidator();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(FileSystemXmlApplicationContext.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, which is the expected behavior
    }

    private static class IllegalClass {}

    private static class AbstractBeanFactoryPointcutAdvisor {}

    private static class FileSystemXmlApplicationContext {}
}
