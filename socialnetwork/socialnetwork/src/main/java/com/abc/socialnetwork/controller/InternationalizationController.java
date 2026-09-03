package com.abc.socialnetwork.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class InternationalizationController {



    @Autowired
    private  MessageSource messageSource;


    @GetMapping("/welcome")
    public String welComeMsg(@RequestParam(value = "lang", required = false) String lang){


        Locale locale = (lang == null) ? Locale.US : LocaleContextHolder.getLocale();
        return messageSource.getMessage("welcome.message", null,locale );

    }
}
