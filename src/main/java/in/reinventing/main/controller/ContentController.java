package in.reinventing.main.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/content")
@CrossOrigin("*")
public class ContentController {

    @RequestMapping("/{id}")
    public String getContent(@PathVariable("id") String contentId){
        System.out.println("Your Content id is = "+contentId);
        return "Your Content id is = "+contentId;
    }
}
