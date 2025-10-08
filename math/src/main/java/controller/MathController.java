package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import service.MathService;

@RestController
//@RequestMapping("/math")
public class MathController {

    private final MathService mathService;

    public MathController(MathService mathService) {
        this.mathService = mathService;
    }

    @GetMapping("/add/{a}/{b}")
    public Integer add(@PathVariable int a, @PathVariable int b) {
        return mathService.add(a, b);
    }

    @GetMapping("/sub/{a}/{b}")
    public Integer sub(@PathVariable int a, @PathVariable int b) {
        return mathService.sub(a, b);
    }

    @GetMapping("/mul/{a}/{b}")
    public Integer mul(@PathVariable int a, @PathVariable int b) {
        return mathService.mul(a, b);
    }

    @GetMapping("/div/{a}/{b}")
    public Integer div(@PathVariable int a, @PathVariable int b) {
        return mathService.div(a, b);
    }
}
