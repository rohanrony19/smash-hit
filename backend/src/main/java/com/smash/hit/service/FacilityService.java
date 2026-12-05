package com.smash.hit.service;

import com.smash.hit.dto.FacilityCreateRequest;
import com.smash.hit.dto.FacilityUpdateRequest;
import com.smash.hit.dto.FacilityDetailsResponse;

public interface FacilityService {

    FacilityDetailsResponse createFacility(
            FacilityCreateRequest request);

    FacilityDetailsResponse getFacility();

    FacilityDetailsResponse updateFacility(
            FacilityUpdateRequest request);
}