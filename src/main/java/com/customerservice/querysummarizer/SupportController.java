package com.customerservice.querysummarizer;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class SupportController {

    private final SupportService supportService;

    public SupportController(SupportService supportService)
    {
        this.supportService = supportService;
    }

    @PostMapping(value = "/chat")
    public Flux<String> summarize(@RequestBody String message)
    {
        return supportService.chat(message) ;
    }
}
