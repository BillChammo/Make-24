package cn.edu.xjtu;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private BtnPanel btnPanel; // 按钮区域
    private StrPanel strPanel; // 内容显示区域
    private final Game game;

    public GameFrame(Game game) {
        this.game = game;

        setTitle("24点游戏");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 250);

        initMenu();  // 初始化菜单
        initPanel(game);  // 初始化页面

        setVisible(true);  // 可视化
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("更多");  // 菜单
        menuBar.add(menu);
        setJMenuBar(menuBar);
        JMenuItem newGame = new JMenuItem("新游戏");  // 新游戏菜单
        newGame.addActionListener(_ -> {
            btnPanel.setNewGame();
            strPanel.setNewGame();
        });  // 注册监听器
        menu.add(newGame);  // 加入菜单栏
        JMenuItem rule = new JMenuItem("规则");  // 规则菜单
        rule.addActionListener(_ -> JOptionPane.showMessageDialog(null, """
                24点游戏规则：
                一副牌中抽去大小王剩下52张
                任意抽取4张牌（称牌组）
                用加、减、乘、除（可加括号）把牌面上的数算成24
                但减号不能作为负号使用
                每张牌必须用一次且只能用一次
                其中 J 代表11，Q 代表12，K 代表13
                """));  // 注册监听器
        menu.add(rule);  // 加入菜单栏
        JMenuItem exit = new JMenuItem("退出");  // 退出菜单
        exit.addActionListener(_ -> System.exit(0));  // 注册监听器
        menu.add(exit);  // 加入菜单栏
    }

    private void initPanel(Game game) {
        strPanel = new StrPanel();
        btnPanel = new BtnPanel(game);

        // 两个不同 Panel 之间的通信中介
        strPanel.setMediator(text -> btnPanel.btnBackspace(text));  // 回退
        btnPanel.setMediator(text -> {
            String exp = strPanel.getExp();  // 获取已经输入的表达式
            char txtBgnChar = text.charAt(0);

            if (!exp.isEmpty()) {
                char endChar = exp.charAt(exp.length() - 1);

                // 判断是否连续输入两次数字
                if (endChar >= '0' && endChar <= '9'
                        && ((txtBgnChar >= '0' && txtBgnChar <= '9')
                        || txtBgnChar == 'J' || txtBgnChar == 'Q' || txtBgnChar == 'K')) {
                    JOptionPane.showMessageDialog(null, "不能连续两次输入数字！");
                    btnPanel.btnBackspace(text);  // 回退
                    return;
                }
            } else {
                // 是否输入负数
                if (txtBgnChar == '-') {
                    JOptionPane.showMessageDialog(null, "减号不能作为负号使用！");
                    return;
                }
            }

            // 是否开始计算
            if (txtBgnChar == '=') {
                Boolean calRes = this.game.equals24(exp);
                if (calRes == null) {
                    JOptionPane.showMessageDialog(null, "输入的表达式有误！请重新输入！");
                    btnPanel.rst();
                    strPanel.rst();
                } else if (calRes) {
                    JOptionPane.showMessageDialog(null, "恭喜！回答正确！");
                    btnPanel.setNewGame();
                    strPanel.setNewGame();
                } else {
                    JOptionPane.showMessageDialog(null, "答案错误！");
                    btnPanel.rst();
                    strPanel.rst();
                }
                return;
            }
            strPanel.updateContent(text);  // 更新表达式,新增输入的内容
        });

        Container container = getContentPane();  // 容器
        container.setLayout(new BorderLayout());
        container.add(strPanel, BorderLayout.CENTER);  // 表达式展示放在中间
        container.add(btnPanel, BorderLayout.SOUTH);  // 按钮放在下面
    }
}
