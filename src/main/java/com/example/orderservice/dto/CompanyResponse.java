package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompanyResponse {
    private String name;
    private String catchPhrase;
    private String bs;
}
