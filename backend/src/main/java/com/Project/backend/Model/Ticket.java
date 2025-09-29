package com.Project.backend.Model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Setter
@Getter
@Document(collection = "tickets")
public class Ticket {

    @Id
    private String id;

    @NotBlank
    private String passengerName;

    @NotNull
    private Integer age;

    @NotBlank
    private String gender;

    @NotBlank
    private String mobile;

    @NotBlank
    private String fromStation;

    @NotBlank
    private String toStation;

    @NotBlank
    private String trainName;

    @NotBlank
    private String trainNumber;

    @NotBlank
    private String travelClass;

    private String dateOfJourney;
    private Integer seatNumber;
    private String pnr;
    private String fromTime;
    private String userId;


}
