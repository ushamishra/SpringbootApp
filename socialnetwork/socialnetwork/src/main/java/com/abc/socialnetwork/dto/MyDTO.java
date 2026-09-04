package com.abc.socialnetwork.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MyDTO {

    @JsonView({View.A.class,View.B.class})
    private String val1;



    @JsonView(View.B.class)
    private String val2;


    @JsonView(View.A.class)
    private String val3;

    @JsonView({View.A.class,View.B.class})
    private String val4;
}
