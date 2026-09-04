package com.abc.socialnetwork.controller;


import com.abc.socialnetwork.dto.MyDTO;
import com.abc.socialnetwork.dto.View;
import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @GetMapping("/view1")
    @JsonView(View.A.class)
    public MyDTO getView1(){

        return new MyDTO("heloo","welcome","hi","bye");
    }

    @GetMapping("/view2")
    @JsonView(View.B.class)
    public MyDTO getView2(){

        return new MyDTO("heloo","welcome","hi","bye");
    }
}
