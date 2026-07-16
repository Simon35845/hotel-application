package com.grapefruitapps.hotelapp.dto;

import java.util.Map;

public record HistogramDto (
        Map<String, Integer> histogram
){
}
