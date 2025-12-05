package cn.edu.xjtu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void testNumListInitialization() {
        // 测试牌组初始化
        ArrayList<String> numList = game.getNumList();
        assertNotNull(numList);
        assertEquals(52, numList.size()); // 4副牌，每副13张

        // 验证牌组包含所有必要的牌
        int count1 = 0, count13 = 0;
        for (String num : numList) {
            int value = Integer.parseInt(num);
            assertTrue(value >= 1 && value <= 13);
            if (value == 1) count1++;
            if (value == 13) count13++;
        }
        assertEquals(4, count1);  // 应该有4个1
        assertEquals(4, count13); // 应该有4个13
    }

    @Test
    void testEquals24() {
        // 测试等于24的情况
        assertTrue(game.equals24("6*4"));
        assertTrue(game.equals24("12+12"));
        assertTrue(game.equals24("(8-2)*(6-2)"));
        assertTrue(game.equals24("(3*8)/(2-1)"));
        assertTrue(game.equals24("(13+11)/(2-1)"));
        assertTrue(game.equals24("12*2"));

        // 测试不等于24的情况
        assertFalse(game.equals24("1+1"));
        assertFalse(game.equals24("10+10"));
        assertFalse(game.equals24("5*5"));

        // 测试无效表达式返回null
        assertNull(game.equals24("5/0"));
        assertNull(game.equals24(""));
        assertNull(game.equals24("3+/4"));
    }
}