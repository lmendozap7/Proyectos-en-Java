package pkgGameClass;

import java.io.Serializable;

public class Player implements Serializable {

    private static final long serialVersionUID = 1L;
    private String name;
    private int score;
    private int level;
    private int del_lines;

    public Player() {
        super();
        this.name = "";
        this.score = 50;
        this.level = 1;
        this.del_lines = 0;
    }

    public Player(String name, int score, int level, int del_lines) {
        super();
        this.name = name;
        this.score = score;
        this.level = level;
        this.del_lines = del_lines;
    }

    public int getDel_lines() {
        return del_lines;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getScore() {
        return score;
    }

    public void addDel_Lines(int count) {
        del_lines += count;
    }

    public void setName(String new_name) {
        name = new_name;
    }

    public void upLevel() {
        level++;
    }

    public void addScore(int count) {
        score += count;
    }
}
