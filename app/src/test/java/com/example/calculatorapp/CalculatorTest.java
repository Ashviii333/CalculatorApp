package com.example.calculatorapp;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {
    private Calculator calculator;

    @Before
    public void setup(){
        calculator = new Calculator();
    }

    @Test
    public void testAddition(){
        assertEquals(5.0, calculator.add(2,3), 0.01);
    }

    @Test
    public void testSubtraction(){
        assertEquals(1.0, calculator.subtract(4,3), 0.01);
    }

    @Test
    public void testMultiplication(){
        assertEquals(6.0, calculator.multiply(2,3), 0.01);
    }

    @Test
    public void testDivision(){
        assertEquals(2.0, calculator.divide(6,3), 0.01);
    }

    @Test(expected = ArithmeticException.class)
    public void testDivisionByZero(){
        calculator.divide(4,0);
    }
}
