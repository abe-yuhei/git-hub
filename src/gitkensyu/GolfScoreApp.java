package gitkensyu;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class GolfCourse {
    private final int[] pars = {
        4, 4, 3, 4, 5, 4, 5, 3, 4,
        4, 3, 4, 5, 4, 3, 4, 5, 4
    };

    public int getPar(int hole) {
        return pars[hole - 1];
    }

    public int getHoleCount() {
        return pars.length;
    }
}

class ScoreCalculator {
    private final GolfCourse course;

    public ScoreCalculator(GolfCourse course) {
        this.course = course;
    }

    public int calculateScore(List<Integer> strokes) {
        int score = 0;
        int limit = Math.min(strokes.size(), course.getHoleCount());

        for (int i = 0; i < limit; i++) {
            score += strokes.get(i) - course.getPar(i + 1);
        }
        return score;
    }
}

class InputHandler {
    private final Scanner scanner = new Scanner(System.in);

    public List<Integer> readStrokes() {
        while (true) {
            System.out.print("Input > ");
            String line = scanner.nextLine();

            if (line == null || line.trim().isEmpty()) {
                System.out.println("空入力です。再入力してください。");
                continue;
            }

            line = line.replace(" ", "");

            if (!line.matches("[0-9,]+")) {
                System.out.println("数字とカンマのみ入力可能です。再入力してください。");
                continue;
            }

            String[] parts = line.split(",");
            List<Integer> strokes = new ArrayList<>();

            boolean error = false;

            for (String p : parts) {
                if (p.isEmpty()) continue;

                try {
                    int num = Integer.parseInt(p);
                    if (num <= 0) {
                        System.out.println("0 以下の値は入力できません。再入力してください。");
                        error = true;
                        break;
                    }
                    strokes.add(num);
                } catch (NumberFormatException e) {
                    System.out.println("不正な数値です。再入力してください。");
                    error = true;
                    break;
                }
            }

            if (!error && !strokes.isEmpty()) {
                return strokes;
            }
        }
    }
}

public class GolfScoreApp {
    public static void main(String[] args) {
        GolfCourse course = new GolfCourse();
        ScoreCalculator calculator = new ScoreCalculator(course);
        InputHandler inputHandler = new InputHandler();

        List<Integer> strokes = inputHandler.readStrokes();

        int holeCount = Math.min(strokes.size(), course.getHoleCount());
        int score = calculator.calculateScore(strokes);

        String scoreStr = (score > 0) ? "+" + score : String.valueOf(score);

        System.out.println(holeCount + " ホール終了して、" + scoreStr);
    }
}