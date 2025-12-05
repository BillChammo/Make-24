package cn.edu.xjtu;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void testCalculateBasicOperations() {
        // 测试基本运算
        assertEquals(24.0, Calculator.calculate("6*4"));
        assertEquals(24.0, Calculator.calculate("12+12"));
        assertEquals(24.0, Calculator.calculate("48/2"));
        assertEquals(24.0, Calculator.calculate("30-6"));
    }

    @Test
    void testCalculateComplexExpressions() {
        // 测试复杂表达式
        assertEquals(24.0, Calculator.calculate("(6+2)*3"));
        assertEquals(24.0, Calculator.calculate("4*(3+3)"));
        assertEquals(24.0, Calculator.calculate("(8*6)/2"));
        assertEquals(24.0, Calculator.calculate("(13-1)*2"));
    }

    @Test
    void testCalculateWithFourNumbers() {
        // 测试4个数字的表达式（24点游戏标准）
        assertEquals(16.0, Calculator.calculate("(6-2)*8/2"));
        assertEquals(24.0, Calculator.calculate("(3*8)/(2-1)"));
        assertEquals(24.0, Calculator.calculate("(12*2)/(3-2)"));
    }

    @Test
    void testCalculateDivisionByZero() {
        // 测试除零情况
        assertNull(Calculator.calculate("5/0"));
        assertNull(Calculator.calculate("(3+2)/(5-5)"));
        assertNull(Calculator.calculate("8/(4-4)"));
    }

    @Test
    void testCalculateInvalidExpressions() {
        // 测试无效表达式
        assertNull(Calculator.calculate(""));
        assertNull(Calculator.calculate("+++"));
        assertNull(Calculator.calculate("3+/4"));
        assertNull(Calculator.calculate("(3+4"));
        assertNull(Calculator.calculate("3+4)"));
    }

    @ParameterizedTest
    @CsvSource({
            "1+2+3+4, 10",
            "2*3*4, 24",
            "10+20-5, 25",
            "100/10, 10",
            "(1+2)*(3+4), 21"
    })
    void testCalculateParameterized(String expression, double expected) {
        assertEquals(expected, Calculator.calculate(expression));
    }
}