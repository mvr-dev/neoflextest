package mvr.teststask.calculator.model.request;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class RequestWithStartDay {
    private double salary;
    private int days;
    @JsonAlias("start_date")
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDate startDay;

    public RequestWithStartDay(double salary, int days, LocalDate startDay) {
        this.salary = salary;
        this.days = days;
        this.startDay = startDay;
    }

    public RequestWithStartDay() {
    }

    public double getSalary() {
        return salary;
    }

    public int getDays() {
        return days;
    }

    public LocalDate getStartDay() {
        return startDay;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public void setStartDay(LocalDate startDay) {
        this.startDay = startDay;
    }
}
