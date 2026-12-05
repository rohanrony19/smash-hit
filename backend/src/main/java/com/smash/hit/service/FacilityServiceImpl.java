package com.smash.hit.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.access.prepost.PreAuthorize;

import com.smash.hit.dto.FacilityCreateRequest;
import com.smash.hit.dto.FacilityUpdateRequest;
import com.smash.hit.dto.FacilityDetailsResponse;
import com.smash.hit.entity.Facility;
import com.smash.hit.repository.FacilityRepository;
import com.smash.hit.exception.ResourceNotFoundException;

@Service
public class FacilityServiceImpl implements FacilityService {

    private final FacilityRepository facilityRepository;

    public FacilityServiceImpl(
            FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public FacilityDetailsResponse createFacility(
            FacilityCreateRequest request) {

        if (facilityRepository.count() > 0) {
            throw new IllegalArgumentException(
                    "Facility already exists");
        }

        Facility facility = new Facility();

        facility.setFacilityName(request.facilityName().trim());
        facility.setOwnerName(request.ownerName().trim());
        facility.setAddress(request.address().trim());
        facility.setCity(request.city().trim());
        facility.setState(request.state().trim());
        facility.setPostalCode(request.postalCode());
        facility.setPhoneNumber(request.phoneNumber());
        facility.setEmail(request.email().trim());

        return mapToResponse(facilityRepository.save(facility));
    }

    @Override
    @Transactional(readOnly = true)
    public FacilityDetailsResponse getFacility() {

        return mapToResponse(findFacility());
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public FacilityDetailsResponse updateFacility(
            FacilityUpdateRequest request) {

        Facility facility = findFacility();

        facility.setFacilityName(request.facilityName().trim());
        facility.setOwnerName(request.ownerName().trim());
        facility.setAddress(request.address().trim());
        facility.setCity(request.city().trim());
        facility.setState(request.state().trim());
        facility.setPostalCode(request.postalCode());
        facility.setPhoneNumber(request.phoneNumber());
        facility.setEmail(request.email().trim());

        return mapToResponse(facility);
    }

    private Facility findFacility() {

        return facilityRepository.findAll()
                .stream()
                .findFirst()
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Facility not found"));
    }

    private FacilityDetailsResponse mapToResponse(
            Facility facility) {

        return new FacilityDetailsResponse(
                facility.getId(),
                facility.getFacilityName(),
                facility.getOwnerName(),
                facility.getAddress(),
                facility.getCity(),
                facility.getState(),
                facility.getPostalCode(),
                facility.getPhoneNumber(),
                facility.getEmail()
        );
    }
}