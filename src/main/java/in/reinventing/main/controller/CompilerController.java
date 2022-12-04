package in.reinventing.main.controller;

import in.reinventing.main.dto.CompilerResponseDTO;
import in.reinventing.main.service.CompilingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/compile")
@CrossOrigin("*")
public class CompilerController {

    @Autowired
    private CompilingService compilingService;

    @PostMapping
    public CompilerResponseDTO compile(@RequestBody CompilerResponseDTO request){
        return new CompilerResponseDTO(request.getCode(),this.compilingService.compileJava(request.getCode(), request.getInputs(),request.getLanguage()), request.getLanguage(), request.getInputs());
    }
}
