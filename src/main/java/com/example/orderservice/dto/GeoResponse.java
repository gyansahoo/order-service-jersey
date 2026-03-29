package com.example.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GeoResponse {
    private String lat;
    private String lng;
}
