package org.example;

import org.junit.Test;
import static junit.framework.Assert.assertEquals;

public class CalculatorTest {
        Calculator calculator=new Calculator();
        @Test
                public void testAdd() {
                    assertEquals(5, calculator.add(2, 3));
        }

        @Test
                public void testSquare(){
                    assertEquals(9,calculator.square(3));
        }
        @Test
                public void testMultiply(){
                    assertEquals(7,calculator.multiply(5,8));
        }
        @Test
                public void testDivide(){
                    assertEquals(6,calculator.divide(10,2));
        }
}
