package cn.edu.xjtu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class CalculatorOperationTest {
    @Test
    void testOperationPriority() {
        // 测试操作符优先级
        Calculator.Operation plus = new Calculator.Operation('+');
        Calculator.Operation minus = new Calculator.Operation('-');
        Calculator.Operation multiply = new Calculator.Operation('*');
        Calculator.Operation divide = new Calculator.Operation('/');
        Calculator.Operation leftParen = new Calculator.Operation('(');
        Calculator.Operation rightParen = new Calculator.Operation(')');

        assertEquals(1, plus.getPriority());
        assertEquals(1, minus.getPriority());
        assertEquals(2, multiply.getPriority());
        assertEquals(2, divide.getPriority());
        assertEquals(3, leftParen.getPriority());
        assertEquals(3, rightParen.getPriority());
    }

    @Test
    void testOperationGetOps() {
        // 测试获取操作符
        Calculator.Operation op1 = new Calculator.Operation('+');
        Calculator.Operation op2 = new Calculator.Operation('*');
        Calculator.Operation op3 = new Calculator.Operation('(');

        assertEquals('+', op1.getOps());
        assertEquals('*', op2.getOps());
        assertEquals('(', op3.getOps());
    }
}