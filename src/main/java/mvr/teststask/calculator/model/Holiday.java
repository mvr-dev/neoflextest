package mvr.teststask.calculator.model;

import java.time.Month;

public class Holiday {
    private Month month;
    private int day;
    private String name;

    public Holiday(Month month, int day, String name) {
        this.month = month;
        this.day = day;
        this.name = name;
    }

    public Month getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public String getName() {
        return name;
    }
}
