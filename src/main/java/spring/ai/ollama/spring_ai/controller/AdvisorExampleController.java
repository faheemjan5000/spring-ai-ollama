package spring.ai.ollama.spring_ai.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring.ai.ollama.spring_ai.service.AdvisorExampleService;

@Slf4j
@RestController
@RequestMapping("/advisor")
public class AdvisorExampleController {

    @Autowired
    private AdvisorExampleService advisorExampleService;

    @RequestMapping("/get-answer")
    public String getAnswer(@RequestParam String message) {
        log.info("AdvisorExampleController.getAnswer method is called....");
        return advisorExampleService.getAnswer(message);
    }

}






