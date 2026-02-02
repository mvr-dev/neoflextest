package mvr.teststask.calculator.service;

import mvr.teststask.calculator.model.Holiday;
import mvr.teststask.calculator.model.request.RequestWithStartDay;
import mvr.teststask.calculator.model.request.SimpleRequest;
import mvr.teststask.calculator.model.response.Response;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

@Service
public class CalculateService {
    private final BigDecimal AVARAGE_DAYS_PER_MONTH = new BigDecimal("29.3");
    private Holiday[] HOLIDAYS = {
            new Holiday(Month.JANUARY, 1, "Новый год"),
            new Holiday(Month.JANUARY, 2, "Новогодние каникулы"),
            new Holiday(Month.JANUARY, 3, "Новогодние каникулы"),
            new Holiday(Month.JANUARY, 4, "Новогодние каникулы"),
            new Holiday(Month.JANUARY, 5, "Новогодние каникулы"),
            new Holiday(Month.JANUARY, 6, "Новогодние каникулы"),
            new Holiday(Month.JANUARY, 7, "Рождество Христово"),
            new Holiday(Month.JANUARY, 8, "Новогодние каникулы"),
            new Holiday(Month.FEBRUARY, 23, "День защитника Отечества"),
            new Holiday(Month.MARCH, 8, "Международный женский день"),
            new Holiday(Month.MAY, 1, "Праздник Весны и Труда"),
            new Holiday(Month.MAY, 9, "День Победы"),
            new Holiday(Month.JUNE, 12, "День России"),
            new Holiday(Month.NOVEMBER, 4, "День народного единства")
    };

    public Response calculateVacations(SimpleRequest request){
        BigDecimal salary = new BigDecimal(request.getSalary());
        BigDecimal days = new BigDecimal(request.getDays());
        return new Response(salary.divide(AVARAGE_DAYS_PER_MONTH, 2,RoundingMode.HALF_EVEN).multiply(days));
    }

    public Response calculateVacationsWithDays(RequestWithStartDay request){
        BigDecimal days = new BigDecimal(request.getDays());
        BigDecimal meanDayPayment = new BigDecimal(request.getSalary()).divide(AVARAGE_DAYS_PER_MONTH,2,RoundingMode.DOWN);
        int workDays = 0;
        LocalDate curDay = request.getStartDay();
        boolean isWorkday = true;
        for (int i = 0; i < request.getDays(); i++) {
            for (Holiday holiday: HOLIDAYS){
                if (curDay.getDayOfMonth() == holiday.getDay() && curDay.getMonth() == holiday.getMonth()){
                    isWorkday = false;
                    break;
                }
            }
            if (curDay.getDayOfWeek() == DayOfWeek.SATURDAY || curDay.getDayOfWeek() == DayOfWeek.SUNDAY){
                isWorkday = false;
            }
            if (isWorkday){
                workDays++;
            }
            isWorkday = true;
            curDay = curDay.plusDays(1);
        }
        return new Response(meanDayPayment.multiply(new BigDecimal(workDays)));
    }
}
