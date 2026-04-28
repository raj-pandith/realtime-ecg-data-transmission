package com.mindteck.datatransferservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RawEcgDataModel {
    private double ra;
    private double ll;
    private double v1;
    private String patientId;
    private double lead2;
    private double overall_voltage;
    private long startTime = System.currentTimeMillis();
    private long endTime;
    private double sample_time;
}
