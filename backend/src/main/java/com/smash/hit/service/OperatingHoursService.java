package com.smash.hit.service;

import java.util.List;

import com.smash.hit.dto.FacilityOperatingHoursResponse;
import com.smash.hit.dto.FacilityOperatingHoursUpdateRequest;

public interface OperatingHoursService {

    List<FacilityOperatingHoursResponse> getOperatingHours();

    FacilityOperatingHoursResponse updateOperatingHours(
            FacilityOperatingHoursUpdateRequest request);
}