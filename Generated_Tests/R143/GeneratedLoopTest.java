package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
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

    private SubTypeValidator validator;

    @Before
    public void setUp() {
        validator = SubTypeValidator.instance();
    }

    @Test
    public void testValidateSubTypeWithSafeClass() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(String.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithUnsafeClassAbstractPointcutAdvisor() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(AbstractPointcutAdvisor.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, times(1)).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithUnsafeClassAbstractApplicationContext() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(AbstractApplicationContext.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, times(1)).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithSafeClassNoSuperclass() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(SafeClass.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithSafeClassMultipleIterations() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(MultipleSuperclasses.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithSafeClassZeroIterations() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(SafeClass.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, never()).reportMappingProblem(anyString());
    }

    @Test
    public void testValidateSubTypeWithUnsafeClassEarlyExit() throws JsonMappingException {
        when(type.getRawClass()).thenReturn(UnsafeClassEarlyExit.class);
        validator.validateSubType(ctxt, type);
        verify(ctxt, times(1)).reportMappingProblem(anyString());
    }

    private static class SafeClass {}
    private static class AbstractPointcutAdvisor {}
    private static class AbstractApplicationContext {}
    private static class UnsafeClassEarlyExit {}
    private static class MultipleSuperclasses extends UnsafeClassEarlyExit {}
}
