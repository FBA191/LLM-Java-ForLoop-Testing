package com.fasterxml.jackson.databind.jsontype.impl;

import junit.framework.TestCase;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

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

    public void testValidateSubType_Normal() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(String.class);
        validator.validateSubType(null, type);
    }

    public void testValidateSubType_SpringFrameworkClass() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(PREFIX_STRING + ".AbstractPointcutAdvisor");
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (" + PREFIX_STRING + ".AbstractPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_SpringFrameworkInterface() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(PREFIX_STRING + ".ApplicationContext");
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (" + PREFIX_STRING + ".ApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_NotSpringFrameworkClass() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType("com.example.SomeClass");
        validator.validateSubType(null, type);
    }

    public void testValidateSubType_DefaultNoDeserClassName() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType("com.example.AbstractBeanFactoryPointcutAdvisor");
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (com.example.AbstractBeanFactoryPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_DefaultNoDeserClassNameInterface() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType("com.example.FileSystemXmlApplicationContext");
        try {
            validator.validateSubType(null, type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (com.example.FileSystemXmlApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }
}
