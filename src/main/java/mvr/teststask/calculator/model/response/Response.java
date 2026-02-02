package mvr.teststask.calculator.model.response;

import java.math.BigDecimal;

public class Response {
    private BigDecimal vacations;

    public Response(BigDecimal vacations) {
        this.vacations = vacations;
    }

    public BigDecimal getVacations() {
        return vacations;
    }

    public void setVacations(BigDecimal vacations) {
        this.vacations = vacations;
    }
}
