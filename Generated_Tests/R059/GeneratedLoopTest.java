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

    private SubTypeValidator validator;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        validator = SubTypeValidator.instance();
    }

    public void testValidateSubType_NoIllegalClassNames() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(String.class);
        validator.validateSubType(mockDeserializationContext(), type);
    }

    public void testValidateSubType_IllegalClassName() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(PREFIX_STRING + ".AbstractPointcutAdvisor");
        try {
            validator.validateSubType(mockDeserializationContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.AbstractPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_IllegalClassNameInSuperclass() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(PREFIX_STRING + ".AbstractApplicationContext");
        try {
            validator.validateSubType(mockDeserializationContext(), type);
            fail("Expected JsonMappingException");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.AbstractApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    public void testValidateSubType_NoIllegalClassNameInSuperclass() throws Exception {
        JavaType type = TypeFactory.defaultInstance().constructType(PREFIX_STRING + ".SomeOtherClass");
        validator.validateSubType(mockDeserializationContext(), type);
    }

    private DeserializationContext mockDeserializationContext() {
        return new DeserializationContext(null) {
            @Override
            public JsonMappingException invalidTypeIdException(JavaType baseType, String typeId, String msg) {
                return new JsonMappingException(null, msg);
            }
        };
    }
}
