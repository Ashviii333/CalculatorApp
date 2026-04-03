package com.example.calculatorapp;

import org.junit.Test;
import static org.mockito.Mockito.*;

public class CalculatorMockitoTest {

    @Test
    public void testAddCalled(){
        Calculator mockCalculator = mock(Calculator.class);
        mockCalculator.add(2.0, 3.0);
        verify(mockCalculator).add(2.0, 3.0);
    }

    @Test
    public void testSubtractCalled(){
        Calculator mockCalculator = mock(Calculator.class);
        mockCalculator.subtract(4.0, 3.0);
        verify(mockCalculator).subtract(4.0, 3.0);
    }

    @Test
    public void testMultiplyCalled(){
        Calculator mockCalculator = mock(Calculator.class);
        mockCalculator.multiply(3.0, 4.0);
        verify(mockCalculator).multiply(3.0, 4.0);
    }

    @Test
    public void testDivisionCalled(){
        Calculator mockCalculator = mock(Calculator.class);
        mockCalculator.divide(3.0, 4.0);
        verify(mockCalculator).divide(3.0, 4.0);
    }
}
