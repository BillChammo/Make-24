package cn.edu.xjtu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BtnPanel extends JPanel {
    private final JButton[] numBtns;  // 数字按钮
    private final JButton[] opsBtns;  // 操作符按钮,包括重置
    ArrayList<String> numList;  // 数字数据
    private Mediator mediator;  // 通信中介

    public BtnPanel(Game game) {
        numList = game.getNumList();

        numBtns = new JButton[4];  // 数字按钮
        BtnHandler btnHandler = new BtnHandler();
        for (int i = 0; i < 4; i++) {
            int num = Integer.parseInt(numList.get(i));
            switch (num) {
                case 11:
                    numBtns[i] = new JButton("J");
                    break;
                case 12:
                    numBtns[i] = new JButton("Q");
                    break;
                case 13:
                    numBtns[i] = new JButton("K");
                    break;
                default:
                    numBtns[i] = new JButton(num + "");
            }  // 将11、12、13对应成J、Q、K
            numBtns[i].addActionListener(btnHandler);  // 注册监听器
            add(numBtns[i]);
        }
        opsBtns = new JButton[8];  // 操作符按钮
        String[] ops = {"+", "-", "*", "/", "(", ")", "RST", "="};
        for (int i = 0; i < 8; i++) {
            opsBtns[i] = new JButton(ops[i]);
            opsBtns[i].addActionListener(btnHandler);  // 注册监听器
            add(opsBtns[i]);
        }

        setLayout(new GridLayout(3, 4));
    }

    // 新游戏
    public void setNewGame() {
        Collections.shuffle(numList);
        for (int i = 0; i < 4; i++) {
            String text = numList.get(i);
            switch (text) {
                case "11":
                    numBtns[i].setText("J");
                    break;
                case "12":
                    numBtns[i].setText("Q");
                    break;
                case "13":
                    numBtns[i].setText("K");
                    break;
                default:
                    numBtns[i].setText(text);
            }  // 将11、12、13对应成J、Q、K
            numBtns[i].setEnabled(true);  // 设置数字按钮重新可用
        }

        for (JButton opsBtn : opsBtns) opsBtn.setEnabled(true);  // 设置操作符按钮重新可用
    }

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    // 回退操作
    public void btnBackspace(String text) {
        switch (text) {
            case "11":
                text = "J";
                break;
            case "12":
                text = "Q";
                break;
            case "13":
                text = "K";
                break;
        }
        for (JButton btn : numBtns)
            if (text.equals(btn.getText()) && !btn.isEnabled()) {
                btn.setEnabled(true);
                return;
            }
    }

    // 重置操作
    public void rst() {
        for (JButton numBtn : numBtns)
            numBtn.setEnabled(true);
        for (JButton opsBtn : opsBtns)
            opsBtn.setEnabled(true);
    }

    // 监听器
    private class BtnHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton source = (JButton) e.getSource();

            String text = source.getText();
            Pattern pattern = Pattern.compile("(\\d+|J|Q|K)");
            Matcher m = pattern.matcher(text);
            if (m.find()) source.setEnabled(false);  // 数字按钮只能用一次
            else if (text.equals("RST"))
                rst();  // 重置功能
            else if (text.equals("=")) {
                // 等号按钮
                for (JButton btn : numBtns)
                    if (btn.isEnabled()) {
                        JOptionPane.showMessageDialog(null, "还有数字没有使用");
                        return;
                    }

                for (JButton btn : opsBtns)
                    btn.setEnabled(false);
            }

            // 与表达式显示区域进行数据交互
            if (mediator != null)
                mediator.btnPressed(text);
        }
    }
}
