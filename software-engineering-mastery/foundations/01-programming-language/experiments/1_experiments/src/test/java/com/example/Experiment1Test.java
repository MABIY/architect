package com.example;

import org.junit.jupiter.api.Test;

/**
 *
 * @author lh
 */
public class Experiment1Test {
    // primary default init
    byte b;
    char c;
    short s;
    int i;
    long l;
    float f;
    double d;
    boolean bn;
    Object o;

    @Test
    public void defaultTypeInitValue() {
        print(b, c, s, i, l, f, d, bn, o);
    }


    @Test
    public void typeAssignment() {
        byte b = 1;
        char c = 'c';
        short s = 12;
        int i = 1;
        long l = 1;
        float f = 1.0f;
        double d = 1.0;
        boolean bn = false;
        Object o = "123";

        print(b, c, s, i, l, f, d, bn, o);
    }

    private static void print(byte b, char c, short s, int i, long l, float f, double d, boolean bn, Object o) {
        System.out.println("byte default value:" + b);
        System.out.println("char default value:" + c);
        System.out.println("short default value:" + s);
        System.out.println("int default value:" + i);
        System.out.println("long default value:" + l);
        System.out.println("float default value:" + f);
        System.out.println("double default value:" + d);
        System.out.println("boolean default value:" + bn);
        System.out.println("Object default value:" + o);
    }
}