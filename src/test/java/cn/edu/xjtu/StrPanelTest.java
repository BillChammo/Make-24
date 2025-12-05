package cn.edu.xjtu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrPanelTest {
    private StrPanel strPanel;

    @BeforeEach
    void setUp() {
        strPanel = new StrPanel();
    }

    @Test
    void testInitialState() {
        // 测试初始状态
        assertEquals("", strPanel.getExp());
        assertNotNull(strPanel);
    }

    @Test
    void testUpdateContent() {
        // 测试更新表达式内容
        strPanel.updateContent("5");
        assertEquals("5", strPanel.getExp());

        strPanel.updateContent("+");
        assertEquals("5+", strPanel.getExp());

        strPanel.updateContent("3");
        assertEquals("5+3", strPanel.getExp());

        strPanel.updateContent("RST");
        assertEquals("", strPanel.getExp());

        // 测试特殊牌（J、Q、K）
        strPanel.updateContent("J");
        assertEquals("11", strPanel.getExp());

        strPanel.updateContent("Q");
        assertEquals("1112", strPanel.getExp());
    }

    @Test
    void testSetNewGame() {
        // 添加一些内容
        strPanel.updateContent("1+2+3");
        assertNotEquals("", strPanel.getExp());

        // 重置为新游戏
        strPanel.setNewGame();
        assertEquals("", strPanel.getExp());
    }

    @Test
    void testRst() {
        // 添加一些内容
        strPanel.updateContent("4*6");
        assertNotEquals("", strPanel.getExp());

        // 重置
        strPanel.rst();
        assertEquals("", strPanel.getExp());
    }
}