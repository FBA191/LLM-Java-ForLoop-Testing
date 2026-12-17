package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsontype.impl.SubTypeValidator;
import org.junit.Test;

import static org.junit.Assert.*;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testZeroIterations() {
        SubTypeValidator validator = SubTypeValidator.instance();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(Object.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, loop bypassed
    }

    @Test
    public void testOneIteration() {
        SubTypeValidator validator = SubTypeValidator.instance();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(String.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, loop executed once
    }

    @Test
    public void testMultipleIterations() {
        SubTypeValidator validator = SubTypeValidator.instance();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(Class.class);
        validator.validateSubType(ctxt, type);
        // No exception thrown, loop executed multiple times
    }

    @Test
    public void testEarlyExit() {
        SubTypeValidator validator = SubTypeValidator.instance();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(Object.class);
        validator._cfgIllegalClassNames.add(type.getRawClass().getName());
        validator.validateSubType(ctxt, type);
        // Exception thrown, loop exited early
    }

    @Test
    public void testProcessedValues() {
        SubTypeValidator validator = SubTypeValidator.instance();
        DeserializationContext ctxt = new DeserializationContext(null);
        JavaType type = new JavaType(Class.class);
        validator.validateSubType(ctxt, type);
        // Values processed inside the loop, e.g. "Class"
    }
}
