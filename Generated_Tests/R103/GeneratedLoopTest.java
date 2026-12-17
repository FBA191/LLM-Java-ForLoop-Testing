package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.lang.reflect.Field;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class SubTypeValidatorTest extends junit.framework.TestCase {

    @Mock
    private DeserializationContext ctxt;

    @Mock
    private JavaType type;

    private SubTypeValidator validator;

    @Before
    public void setUp() throws Exception {
        validator = SubTypeValidator.instance();
        validator._cfgIllegalClassNames = new java.util.HashSet<>(DEFAULT_NO_DESER_CLASS_NAMES);
    }

    @Test
    public void testValidateSubTypeWithSafeClass() throws Exception {
        when(type.getRawClass()).thenReturn(String.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithUnsafeClassAbstractPointcutAdvisor() throws Exception {
        when(type.getRawClass()).thenReturn(AbstractPointcutAdvisor.class);
        assertThrows(JsonMappingException.class, () -> validator.validateSubType(ctxt, type));
    }

    @Test
    public void testValidateSubTypeWithUnsafeClassAbstractApplicationContext() throws Exception {
        when(type.getRawClass()).thenReturn(AbstractApplicationContext.class);
        assertThrows(JsonMappingException.class, () -> validator.validateSubType(ctxt, type));
    }

    @Test
    public void testValidateSubTypeWithSafeClassNoSuperclass() throws Exception {
        when(type.getRawClass()).thenReturn(Object.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithSafeClassMultipleIterations() throws Exception {
        when(type.getRawClass()).thenReturn(StringBuilder.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithSafeClassZeroIterations() throws Exception {
        when(type.getRawClass()).thenReturn(String.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithSafeClassOneIteration() throws Exception {
        when(type.getRawClass()).thenReturn(StringBuilder.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithSafeClassMultipleIterationsWithBreak() throws Exception {
        when(type.getRawClass()).thenReturn(StringBuilder.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithSafeClassMultipleIterationsWithEarlyExit() throws Exception {
        when(type.getRawClass()).thenReturn(StringBuilder.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }

    @Test
    public void testValidateSubTypeWithSafeClassMultipleIterationsWithNoMatch() throws Exception {
        when(type.getRawClass()).thenReturn(StringBuilder.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(any(), any(), any());
    }
}
