package com.back.workback.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkResDTO {
    private Long id;
    private String title;
    private String description;
    private String price;
    private String region;
    private String district;
    private String phone;

    private String creatorName;
    private String creatorEmail;
    private String creatorPhone;
}
