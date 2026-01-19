package model;

public class StudentModel {
    private String name;
    private long rollNum;
    private int ang;
    private int mark;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getRollNum() {
        return rollNum;
    }

    public void setRollNum(long rollNum) {
        this.rollNum = rollNum;
    }

    public int getAng() {
        return ang;
    }

    public void setAng(int ang) {
        this.ang = ang;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }

    public StudentModel(long rollNum, String name, int ang, int mark) {
        this.mark = mark;
        this.ang = ang;
        this.rollNum = rollNum;
        this.name = name;
    }
}
