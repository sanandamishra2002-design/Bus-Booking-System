package com.Bus.Bus_Booking_System.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusDto {

    private Integer id;

    @JsonProperty("Operator")
    private String agencyName;

    @JsonProperty("From")
    private String routeFrom;

    @JsonProperty("To")
    private String routeTo;

    @JsonProperty("Distance")
    private String distance;

    @JsonProperty("Duration")
    private String duration;

    @JsonProperty("Departure")
    private String departure;

    @JsonProperty("Arrival")
    private String arrival;

    @JsonProperty("Bus Type")
    private String busType;

    private List<BookingDto> bookings = new ArrayList<>();
}