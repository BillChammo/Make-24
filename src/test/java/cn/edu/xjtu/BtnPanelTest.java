package cn.edu.xjtu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BtnPanelTest {
    private BtnPanel btnPanel;

    @BeforeEach
    void setUp() {
        Game game = new Game();
        btnPanel = new BtnPanel(game);
    }

    @Test
    void testBtnPanelInitialization() {
        // 测试按钮面板初始化
        assertNotNull(btnPanel);

        // 验证按钮数量
        Component[] components = btnPanel.getComponents();
        assertEquals(12, components.length); // 4个数字按钮 + 8个操作符按钮
    }

    @Test
    void testSetNewGame() {
        // 测试新游戏功能
        btnPanel.setNewGame();

        // 验证数字按钮被重新启用
        for (int i = 0; i < 4; i++) {
            JButton numBtn = (JButton) btnPanel.getComponents()[i];
            assertTrue(numBtn.isEnabled());
        }
    }

    @Test
    void testBtnBackspace() {
        // 测试回退功能
        btnPanel.btnBackspace("11");
        btnPanel.btnBackspace("12");
        btnPanel.btnBackspace("13");
        btnPanel.btnBackspace("5");

        // 验证没有异常抛出
        assertTrue(true);
    }

    @Test
    void testRst() {
        // 测试重置功能
        // 首先禁用一些按钮
        for (Component comp : btnPanel.getComponents()) {
            if (comp instanceof JButton) {
                comp.setEnabled(false);
            }
        }

        btnPanel.rst();

        // 验证所有按钮都被启用
        for (Component comp : btnPanel.getComponents()) {
            if (comp instanceof JButton) {
                assertTrue(comp.isEnabled());
            }
        }
    }
}