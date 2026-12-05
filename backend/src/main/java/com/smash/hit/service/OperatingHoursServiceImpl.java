package com.smash.hit.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.smash.hit.dto.FacilityOperatingHoursResponse;
import com.smash.hit.dto.FacilityOperatingHoursUpdateRequest;
import com.smash.hit.entity.OperatingHours;
import com.smash.hit.repository.OperatingHoursRepository;

@Service
public class OperatingHoursServiceImpl implements OperatingHoursService {

    private final OperatingHoursRepository operatingHoursRepository;

    public OperatingHoursServiceImpl(
            OperatingHoursRepository operatingHoursRepository) {
        this.operatingHoursRepository = operatingHoursRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FacilityOperatingHoursResponse> getOperatingHours() {

        return operatingHoursRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(OperatingHours::getDayOfWeek))
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public FacilityOperatingHoursResponse updateOperatingHours(
            FacilityOperatingHoursUpdateRequest request) {

        if (!request.closed()) {

            if (request.openingTime() == null ||
                request.closingTime() == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Opening and closing times are required");
            }

            if (!request.openingTime().isBefore(request.closingTime())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Opening time must be before closing time");
            }
        }

        OperatingHours hours = operatingHoursRepository
                .findByDayOfWeek(request.dayOfWeek())
                .orElseGet(OperatingHours::new);

        hours.setDayOfWeek(request.dayOfWeek());
        hours.setClosed(request.closed());

        hours.setOpeningTime(
                request.closed() ? null : request.openingTime());

        hours.setClosingTime(
                request.closed() ? null : request.closingTime());

        return mapToResponse(operatingHoursRepository.save(hours));
    }

    private FacilityOperatingHoursResponse mapToResponse(
            OperatingHours hours) {

        return new FacilityOperatingHoursResponse(
                hours.getId(),
                hours.getDayOfWeek(),
                hours.getOpeningTime(),
                hours.getClosingTime(),
                hours.isClosed()
        );
    }
}