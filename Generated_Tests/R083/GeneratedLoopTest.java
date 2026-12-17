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

    public void testValidateSubType_NoIllegalClassNames() throws Exception {
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames = new HashSet<>();

        JavaType type = mockJavaType("com.example.SomeClass");
        validator.validateSubType(mockDeserializationContext(), type);
    }

    public void testValidateSubType_WithIllegalClassName() throws Exception {
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames = Set.of("com.example.SomeClass");

        JavaType type = mockJavaType("com.example.SomeClass");
        try {
            validator.validateSubType(mockDeserializationContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (com.example.SomeClass) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_SpringFrameworkClass() throws Exception {
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames = new HashSet<>();

        JavaType type = mockJavaType("org.springframework.context.ApplicationContext");
        try {
            validator.validateSubType(mockDeserializationContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.context.ApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_NoSpringFrameworkClass() throws Exception {
        SubTypeValidator validator = new SubTypeValidator();
        validator._cfgIllegalClassNames = new HashSet<>();

        JavaType type = mockJavaType("com.example.SomeClass");
        validator.validateSubType(mockDeserializationContext(), type);
    }

    private JavaType mockJavaType(String className) {
        return new JavaType() {
            @Override
            public Class<?> getRawClass() {
                try {
                    return Class.forName(className);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public JavaType refine(Class<?> rawType, com.fasterxml.jackson.databind.type.TypeBindings bindings, JavaType superClass, JavaType[] superInterfaces) {
                return this;
            }

            @Override
            public JavaType withContentTypeHandler(Object contentTypeHandler) {
                return this;
            }

            @Override
            public JavaType withValueHandler(Object valueHandler) {
                return this;
            }

            @Override
            public JavaType withContentValueHandler(Object valueHandler) {
                return this;
            }

            @Override
            public JavaType withHandlersFrom(JavaType baseType) {
                return this;
            }

            @Override
            public JavaType withContentType(JavaType contentType) {
                return this;
            }

            @Override
            public JavaType withStaticTyping() {
                return this;
            }
        };
    }

    private DeserializationContext mockDeserializationContext() {
        return new DeserializationContext(null) {
            @Override
            public com.fasterxml.jackson.databind.DeserializationConfig getConfig() {
                return new com.fasterxml.jackson.databind.DeserializationConfig();
            }
        };
    }
}
