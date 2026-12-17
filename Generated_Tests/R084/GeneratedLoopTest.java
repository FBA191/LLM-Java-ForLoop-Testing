package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import junit.framework.TestCase;

import java.util.HashSet;
import java.util.Set;

public class GeneratedLoopTest extends TestCase {

    private static final String PREFIX_STRING = "org.springframework";
    private static final Set<String> DEFAULT_NO_DESER_CLASS_NAMES = new HashSet<>();
    static {
        DEFAULT_NO_DESER_CLASS_NAMES.add("AbstractBeanFactoryPointcutAdvisor");
        DEFAULT_NO_DESER_CLASS_NAMES.add("FileSystemXmlApplicationContext");
    }

    private SubTypeValidator validator;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        validator = SubTypeValidator.instance();
    }

    public void testValidType() throws Exception {
        JavaType type = new JavaType(String.class, 0, null, null, false);
        validator.validateSubType(mockContext(), type);
    }

    public void testInvalidType() throws Exception {
        JavaType type = new JavaType(String.class, 0, null, null, false);
        validator._cfgIllegalClassNames = new HashSet<>();
        validator._cfgIllegalClassNames.add("java.lang.String");
        try {
            validator.validateSubType(mockContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (java.lang.String) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testSpringFrameworkType() throws Exception {
        JavaType type = new JavaType(String.class, 0, null, null, false);
        validator._cfgIllegalClassNames = new HashSet<>();
        validator._cfgIllegalClassNames.add("org.springframework.context.ApplicationContext");
        try {
            validator.validateSubType(mockContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.context.ApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testSpringFrameworkTypeWithPrefix() throws Exception {
        JavaType type = new JavaType(String.class, 0, null, null, false);
        validator._cfgIllegalClassNames = new HashSet<>();
        validator._cfgIllegalClassNames.add("org.springframework.context.ApplicationContext");
        try {
            validator.validateSubType(mockContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.context.ApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    private DeserializationContext mockContext() {
        return new DeserializationContext(null) {
            @Override
            public JsonMappingException invalidTypeIdException(JavaType baseType, String typeId, String msg) {
                return new JsonMappingException(null, msg);
            }
        };
    }
}
