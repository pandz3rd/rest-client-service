package com.pandz.rest_client.model.api;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AsteroidRes implements Serializable {
    private static final long serialVersionUID = -412563263764275655L;
    private String asteroidName;
    private double minDiameterKm;
    private double maxDiameterKm;
    private boolean isHazardous;
}
