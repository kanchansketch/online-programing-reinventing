package in.reinventing.main.controller;

import in.reinventing.main.dto.CompilerResponseDTO;
import in.reinventing.main.service.CompilingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compile")
public class CompilerController {

    @Autowired
    private CompilingService compilingService;

    @PostMapping
    public CompilerResponseDTO compile(@RequestBody CompilerResponseDTO request){
        return new CompilerResponseDTO(request.getCode(),this.compilingService.compile(request.getCode()));
    }
}
