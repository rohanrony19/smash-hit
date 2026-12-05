package com.smash.hit.service;

import java.util.List;

import com.smash.hit.dto.CourtCreateRequest;
import com.smash.hit.dto.CourtUpdateRequest;
import com.smash.hit.dto.CourtDetailsResponse;

public interface CourtService {

    CourtDetailsResponse createCourt(CourtCreateRequest request);

    CourtDetailsResponse getCourtById(Long id);

    List<CourtDetailsResponse> getAllCourts();

    List<CourtDetailsResponse> getActiveCourts();

    CourtDetailsResponse updateCourt(
            Long id, CourtUpdateRequest request);
}