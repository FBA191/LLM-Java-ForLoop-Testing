package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class SubTypeValidatorTest extends junit.framework.TestCase {

    @Mock
    private DeserializationContext ctxt;

    @Mock
    private JavaType type;

    @InjectMocks
    private SubTypeValidator validator = SubTypeValidator.instance();

    private static final String PREFIX_STRING = "org.springframework.context.";
    private static final Set<String> DEFAULT_NO_DESER_CLASS_NAMES = new HashSet<>(Arrays.asList("AbstractPointcutAdvisor", "AbstractApplicationContext"));

    @Before
    public void setUp() {
        when(ctxt.getTypeFactory()).thenReturn(TypeFactory.instance());
        when(type.getRawClass()).thenReturn(Class.forName("java.lang.String"));
        validator._cfgIllegalClassNames = DEFAULT_NO_DESER_CLASS_NAMES;
    }

    @Test
    public void testValidateSubTypeNoIllegalClass() throws JsonMappingException {
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeIllegalClass() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(Class.forName("org.springframework.context.AbstractApplicationContext"));
        try {
            validator.validateSubType(ctxt, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.context.AbstractApplicationContext) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeIllegalClassWithPrefix() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(Class.forName("org.springframework.context.AbstractBeanFactoryPointcutAdvisor"));
        try {
            validator.validateSubType(ctxt, type);
            fail("Expected JsonMappingException to be thrown");
        } catch (JsonMappingException e) {
            assertEquals("Illegal type (org.springframework.context.AbstractBeanFactoryPointcutAdvisor) to deserialize: prevented for security reasons", e.getMessage());
        }
    }

    @Test
    public void testValidateSubTypeLegalClass() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(Class.forName("java.util.ArrayList"));
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithEmptyIllegalClassNames() throws JsonMappingException {
        validator._cfgIllegalClassNames = new HashSet<>();
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithNullIllegalClassNames() throws JsonMappingException {
        validator._cfgIllegalClassNames = null;
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }
}
