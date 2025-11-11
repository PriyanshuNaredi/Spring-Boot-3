package com.PNaredi.Content_Calendar.controller;

import com.PNaredi.Content_Calendar.config.ContentCalendarProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {
//
//    @Value("${cc.welcomeMessage: default Welcome Message}")
//    private String welcomeMessage;
//
//    @Value("${cc.about}")
//    private String about;
//
//    @GetMapping("/")
//    public Map<String, String> home(){
//        return Map.of("welcomeMessage", welcomeMessage, "about", about);
//    }

    private final ContentCalendarProperties contentCalendarProperties;


    public HomeController(ContentCalendarProperties contentCalendarProperties) {
        this.contentCalendarProperties = contentCalendarProperties;
    }

    @GetMapping("/")
    public ContentCalendarProperties home(){
        return contentCalendarProperties;
    }

}
