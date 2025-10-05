package com.back.workback.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkReqDTO {
    private String title;
    private String description;
    private String price;
    private String region;
    private String district;
    private String phone;
    private Long userId;
}
