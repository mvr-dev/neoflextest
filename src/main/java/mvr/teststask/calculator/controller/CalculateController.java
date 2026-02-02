package mvr.teststask.calculator.controller;

import lombok.AllArgsConstructor;
import mvr.teststask.calculator.model.request.RequestWithStartDay;
import mvr.teststask.calculator.model.request.SimpleRequest;
import mvr.teststask.calculator.model.response.Response;
import mvr.teststask.calculator.service.CalculateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class CalculateController {
    private CalculateService service;

    @GetMapping("/calculacte")
    public Response calculateVacations(@RequestBody SimpleRequest request){
        return service.calculateVacations(request);
    }

    @GetMapping("/calculacteWithDays")
    public Response calculateVacationsWithDays(@RequestBody RequestWithStartDay request){
        return service.calculateVacationsWithDays(request);
    }
}
