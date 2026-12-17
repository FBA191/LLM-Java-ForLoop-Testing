package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SubTypeValidatorTest extends junit.framework.TestCase {

    private SubTypeValidator validator;

    @Before
    public void setUp() {
        validator = SubTypeValidator.instance();
    }

    @Test
    public void testValidateSubTypeWithAllowedType() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(String.class);
        validator.validateSubType(null, type);
        // No exception means the type is allowed
    }

    @Test
    public void testValidateSubTypeWithDisallowedType() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractApplicationContext.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithAbstractPointcutAdvisor() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractPointcutAdvisor.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithSpringFrameworkTypes() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractBeanFactoryPointcutAdvisor.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractBeanFactoryPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithPrefixString() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(String.class);
        validator.validateSubType(null, type);
        // No exception means the type is allowed
    }

    @Test
    public void testValidateSubTypeWithIllegalClassName() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(IllegalClassName.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.IllegalClassName) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithNoIllegalClassName() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(Object.class);
        validator.validateSubType(null, type);
        // No exception means the type is allowed
    }
}
