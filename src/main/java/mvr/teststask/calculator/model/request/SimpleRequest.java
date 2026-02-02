package mvr.teststask.calculator.model.request;

public class SimpleRequest {
    private double salary;
    private int days;

    public SimpleRequest(double salary, int days) {
        this.salary = salary;
        this.days = days;
    }

    public SimpleRequest() {
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }
}
