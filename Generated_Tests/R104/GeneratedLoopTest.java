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
        // No exception should be thrown for allowed type
    }

    @Test
    public void testValidateSubTypeWithDisallowedClass() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractPointcutAdvisor.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException for disallowed class");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithDisallowedApplicationContext() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractApplicationContext.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException for disallowed ApplicationContext");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithAllowedSubtype() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(String.class);
        validator.validateSubType(null, type);
        // No exception should be thrown for allowed subtype
    }

    @Test
    public void testValidateSubTypeWithIllegalClassName() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(IllegalClassName.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException for illegal class name");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.IllegalClassName) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithAllowedPrefix() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(String.class);
        validator.validateSubType(null, type);
        // No exception should be thrown for allowed prefix
    }

    @Test
    public void testValidateSubTypeWithDisallowedPrefix() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractBeanFactoryPointcutAdvisor.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException for disallowed prefix");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractBeanFactoryPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeWithAllowedPrefixAndSubtype() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(String.class);
        validator.validateSubType(null, type);
        // No exception should be thrown for allowed prefix and subtype
    }

    @Test
    public void testValidateSubTypeWithAllowedPrefixAndDisallowedSubtype() throws JsonMappingException {
        JavaType type = TypeFactory.instance().constructType(AbstractPointcutAdvisor.class);
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException for allowed prefix and disallowed subtype");
        } catch (JsonMappingException e) {
            // Expected exception
            assertEquals("Illegal type (com.fasterxml.jackson.databind.jsontype.impl.AbstractPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }
}
