package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author lh
 **/
public class Experiment2Test {

    @Test
    public void sideEffectExpression() {
        int a = 1;
        int b = a++ + ++a;
        assertEquals(4, b);
    }
}