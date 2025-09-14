package com.example;


import org.junit.jupiter.api.Test;

import com.example.Rectangle;

import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {

    @Test
    void testConstructorAndGetters() {
        Rectangle rect = new Rectangle(5.0, 3.0);
        assertEquals(5.0, rect.getLength());
        assertEquals(3.0, rect.getWidth());
    }

    @Test
    void testSetters() {
        Rectangle rect = new Rectangle(1.0, 1.0);
        rect.setLength(7.5);
        rect.setWidth(2.5);
        assertEquals(7.5, rect.getLength());
        assertEquals(2.5, rect.getWidth());
    }

    @Test
    void testArea() {
        Rectangle rect = new Rectangle(4.0, 2.5);
        assertEquals(10.0, rect.area());
    }

    @Test
    void testPerimeter() {
        Rectangle rect = new Rectangle(4.0, 2.5);
        assertEquals(13.0, rect.perimeter());
    }
}
