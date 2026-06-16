package gitkensyu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// プレイヤークラス（新規）
class Player {
    private String name;
    private List<Integer> strokes;

    public Player(String name, List<Integer> strokes) {
        this.name = name;
        this.strokes = strokes;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getStrokes() {
        return strokes;
    }
}

// 入力専用クラス（新規）
class InputHandler2 {
    private final Scanner scanner = new Scanner(System.in);

    public List<String> readInput() {
        while (true) {
            System.out.print("Input > ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("空入力です");
                continue;
            }

            String[] parts = line.split(",");

            if (parts.length != 38) {
                System.out.println("入力数が違います（名前2 + 数値36 = 38個）");
                continue;
            }

            return List.of(parts);
        }
    }
}

// メインクラス
public class GolfMatchApp {
    public static void main(String[] args) {

        // 👉 既存クラスを使う（ここ重要）
        GolfCourse course = new GolfCourse();
        ScoreCalculator calculator = new ScoreCalculator(course);

        InputHandler2 input = new InputHandler2();

        List<String> data = input.readInput();

        // 名前
        String name1 = data.get(0).trim();
        String name2 = data.get(1).trim();

        List<Integer> strokes1 = new ArrayList<>();
        List<Integer> strokes2 = new ArrayList<>();

        try {
            // プレイヤー1（3〜20）
            for (int i = 2; i < 20; i++) {
                strokes1.add(Integer.parseInt(data.get(i).trim()));
            }

            // プレイヤー2（21〜38）
            for (int i = 20; i < 38; i++) {
                strokes2.add(Integer.parseInt(data.get(i).trim()));
            }
        } catch (NumberFormatException e) {
            System.out.println("数値が不正です");
            return;
        }

        Player p1 = new Player(name1, strokes1);
        Player p2 = new Player(name2, strokes2);

        int score1 = calculator.calculateScore(p1.getStrokes());
        int score2 = calculator.calculateScore(p2.getStrokes());

        String s1 = (score1 > 0 ? "+" : "") + score1;
        String s2 = (score2 > 0 ? "+" : "") + score2;

        System.out.println(p1.getName() + " : " + s1);
        System.out.println(p2.getName() + " : " + s2);

        // 勝敗判定
        if (score1 < score2) {
            System.out.println("勝者: " + p1.getName());
        } else if (score2 < score1) {
            System.out.println("勝者: " + p2.getName());
        } else {
            System.out.println("引き分け");
        }
    }
}