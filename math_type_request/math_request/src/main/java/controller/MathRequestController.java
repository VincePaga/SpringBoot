package controller;

import DTO.MathRequest;
import org.springframework.web.bind.annotation.*;
import service.MathRequestService;

@RestController
public class MathRequestController {

    private final MathRequestService mathRequestService;

    public MathRequestController(MathRequestService mathRequestService) {
        this.mathRequestService = mathRequestService;
    }

    @GetMapping("/add/{a}/{b}")
    public int add(@PathVariable int a, @PathVariable int b) {
        return mathRequestService.add(a, b);
    }

    @GetMapping("/sub")
    public int sub(@RequestParam int a, @RequestParam int b) {
        return mathRequestService.sub(a, b);
    }

    @PostMapping("/mul")
    public int mul (@RequestBody MathRequest request) {
        return mathRequestService.mul(request.getA(), request.getB());
    }

    @GetMapping("/div/{a}/{b}")
    public int div(@PathVariable int a, @PathVariable int b) {
        return mathRequestService.div(a, b);
    }
}
