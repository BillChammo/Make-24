package cn.edu.xjtu;

import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {
    private final static Stack<Double> numStack = new Stack<>();  // 数字栈
    private final static Stack<Operation> opsStack = new Stack<>();  // 操作符栈

    public static Double calculate(String exp) {
        Pattern pattern = Pattern.compile("(\\d+)");
        Matcher m = pattern.matcher(exp);
        double[] nums = new double[4];
        // 获取所有数字
        for (int i = 0; i < 4; i++) {
            if (m.find())
                nums[i] = Double.parseDouble(m.group(1));
        }

        int length = exp.length();
        int numCnt = 0;
        try {
            for (int i = 0; i < length; i++) {
                char ele = exp.charAt(i);
                if (ele >= '0' && ele <= '9') {
                    numStack.push(nums[numCnt]);
                    i += ((int) nums[numCnt++] + "").length() - 1;
                    continue;
                }  // 读取到数字就入数字栈

                Operation ops = new Operation(ele);
                if (opsStack.isEmpty() || opsStack.peek().getPriority() < ops.getPriority()) {
                    if (ele == '(') ops.setPriority(0);  // (括号入栈并调整优先级
                    else if (ele == ')') {
                        while (opsStack.peek().getOps() != '(')
                            numStack.push(calculateHelp(opsStack.pop()));
                        opsStack.pop();
                        continue;
                    }  // )括号弹栈并运算
                } else {
                    while (!opsStack.isEmpty() && opsStack.peek().getPriority() >= ops.getPriority())
                        numStack.push(calculateHelp(opsStack.pop()));
                }
                opsStack.push(ops);  // 操作符入栈
            }

            while (!opsStack.isEmpty())
                numStack.push(calculateHelp(opsStack.pop()));  // 运算并将新结果入数字栈
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;  // 表达式有误返回空
        }
        return numStack.isEmpty() ? null : numStack.pop();  // 返回栈顶元素
    }

    private static Double calculateHelp(Operation ops) {
        char symbol = ops.getOps();
        Double numRight = numStack.isEmpty() ? null : numStack.pop();
        Double numLeft = numStack.isEmpty() ? null : numStack.pop();

        if (numLeft == null || numRight == null) return null;

        switch (symbol) {
            case '+':
                return numLeft + numRight;
            case '-':
                return numLeft - numRight;
            case '*':
                return numLeft * numRight;
            default:
                if (numRight == 0) return null;
                else return numLeft / numRight;
        }
    }

    // 操作符类
    static class Operation {
        private int priority;
        private final char ops;

        public Operation(char ops) {
            this.ops = ops;
            switch (ops) {
                case '+', '-':
                    priority = 1;
                    break;
                case '*', '/':
                    priority = 2;
                    break;
                case '(', ')':
                    priority = 3;
                    break;
            }
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public char getOps() {
            return ops;
        }
    }
}
