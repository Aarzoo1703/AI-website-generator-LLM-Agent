package com.customerservice.querysummarizer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/website")
public class WebsiteGeneratorController {

    private final WebsiteGeneratorService websiteGeneratorService;

    public WebsiteGeneratorController(WebsiteGeneratorService websiteGeneratorService)
    {
        this.websiteGeneratorService = websiteGeneratorService;
    }
    @PostMapping
    public String generateWebsite(@RequestBody String message) {
        return websiteGeneratorService.generate(message);
    }
}
