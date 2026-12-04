package com.customerservice.querysummarizer;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SupportController {

    private final SupportService supportService;

    public SupportController(SupportService supportService)
    {
        this.supportService = supportService;
    }

    @PostMapping("/chat")
    public String summarize(@RequestBody String message)
    {
        return supportService.chat(message) ;
    }
}
