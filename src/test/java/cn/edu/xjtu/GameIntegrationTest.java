package cn.edu.xjtu;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameIntegrationTest {
    @Test
    void testGameFlow() {
        // 集成测试：模拟完整的游戏流程
        Game game = new Game();
        ArrayList<String> cards = game.getNumList();

        // 验证游戏可以创建
        assertNotNull(game);
        assertNotNull(cards);
        assertEquals(52, cards.size());

        // 测试几个有效的24点表达式
        assertTrue(game.equals24("6*4"));
        assertTrue(game.equals24("8*3"));
        assertTrue(game.equals24("(6+2)*3"));

        // 测试无效表达式
        assertFalse(game.equals24("5+5+5+5"));
        assertNull(game.equals24("10/0"));
    }

    @Test
    void testCalculatorIntegration() {
        // 测试Calculator与Game的集成
        Game game = new Game();

        // 验证Calculator可以被Game正确使用
        String expression = "6*3+8-2";
        Boolean result = game.equals24(expression);
        assertNotNull(result);
        assertTrue(result);
    }
}