package com.smash.hit.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.smash.hit.dto.CourtCreateRequest;
import com.smash.hit.dto.CourtUpdateRequest;
import com.smash.hit.dto.CourtDetailsResponse;
import com.smash.hit.entity.Court;
import com.smash.hit.exception.ResourceNotFoundException;
import com.smash.hit.repository.CourtRepository;

@Service
public class CourtServiceImpl implements CourtService {

    private final CourtRepository courtRepository;

    public CourtServiceImpl(CourtRepository courtRepository) {
        this.courtRepository = courtRepository;
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public CourtDetailsResponse createCourt(CourtCreateRequest request) {

        if (courtRepository.existsByCourtNumber(request.courtNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Court number already exists");
        }

        Court court = new Court();

        court.setCourtNumber(request.courtNumber());
        court.setCourtName("Court " + request.courtNumber());
        court.setHourlyPrice(request.hourlyPrice());
        court.setActive(true);

        return mapToResponse(courtRepository.save(court));
    }

    @Override
    @Transactional(readOnly = true)
    public CourtDetailsResponse getCourtById(Long id) {

        return mapToResponse(findCourt(id));
    }

    @Override
    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('ADMIN')")
    public List<CourtDetailsResponse> getAllCourts() {

        return courtRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourtDetailsResponse> getActiveCourts() {

        return courtRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public CourtDetailsResponse updateCourt(
            Long id, CourtUpdateRequest request) {

        Court court = findCourt(id);

        if (courtRepository.existsByCourtNumberAndIdNot(
                request.courtNumber(), id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Court number already exists");
        }

        court.setCourtNumber(request.courtNumber());
        court.setCourtName("Court " + request.courtNumber());
        court.setHourlyPrice(request.hourlyPrice());
        court.setActive(request.active());

        return mapToResponse(court);
    }

    private Court findCourt(Long id) {

        return courtRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Court not found"));
    }

    private CourtDetailsResponse mapToResponse(Court court) {

        return new CourtDetailsResponse(
                court.getId(),
                court.getCourtName(),
                court.getCourtNumber(),
                court.getHourlyPrice(),
                court.isActive()
        );
    }
}