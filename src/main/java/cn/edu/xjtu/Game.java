package cn.edu.xjtu;

import java.util.ArrayList;
import java.util.Collections;

public class Game {
    private final ArrayList<String> numList;

    public Game() {
        numList = new ArrayList<>();
        for (int j = 0; j < 4; j++) {
            for (int i = 1; i <= 13; i++)
                numList.add(i + "");
        }
        Collections.shuffle(numList);
    }

    public ArrayList<String> getNumList() {
        return numList;
    }

    public Boolean equals24(String exp) {
        Double res = Calculator.calculate(exp);
        return res == null ? null : res == 24;
    }
}
