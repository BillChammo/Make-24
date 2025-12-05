package cn.edu.xjtu;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;
import java.util.Stack;

public class StrPanel extends JPanel {
    private String exp;  // 表达式
    private final Stack<String> expStack;  // 辅助回退的栈
    private final JLabel content;  // 展示的容器
    private Mediator mediator;

    public String getExp() {
        return exp;
    }

    // 新游戏
    public void setNewGame() {
        exp = "";
        expStack.clear();
        content.setText(exp);  // 清空表达式展示区域
    }

    // 重置操作
    public void rst() {
        this.setNewGame();
    }

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public StrPanel() {
        exp = "";
        expStack = new Stack<>();

        setLayout(new BorderLayout());

        // 表达式展示
        content = new JLabel(exp);
        content.setFont(new Font("Serif", Font.PLAIN, 50));
        add(content, BorderLayout.CENTER);

        ImageIcon png = new ImageIcon(Objects.requireNonNull(getClass().getClassLoader().getResource("backspace.png")));  // 回退图标
        ImageIcon resizedIcon = new ImageIcon(png.getImage().getScaledInstance(
                50, 50, Image.SCALE_SMOOTH));  // 重新设置大小
        JButton backspace = new JButton(resizedIcon);  // 回退按钮
        // 回退按钮注册监听器
        backspace.addActionListener(_ -> {
            if (!expStack.isEmpty()) {
                String lastStr = expStack.pop();  // 弹栈
                exp = exp.substring(0, exp.length() - lastStr.length());  // 删除上一次输入的内容
                content.setText(exp);

                if (mediator != null)
                    mediator.btnPressed(lastStr);
            }
        });
        add(backspace, BorderLayout.EAST);
    }

    // 点击按钮后输入新内容
    public void updateContent(String btnContent) {
        // 重置操作
        if (btnContent.equals("RST")) {
            rst();
            return;
        }
        switch (btnContent) {
            case "J":
                exp += "11";
                expStack.push("11");
                break;
            case "Q":
                exp += "12";
                expStack.push("12");
                break;
            case "K":
                exp += "13";
                expStack.push("13");
                break;
            default:
                exp += btnContent;
                expStack.push(btnContent);
        }  // 将J、Q、K对应成11、12、13
        content.setText(exp);
    }
}
