package com.pashumitra.service;
import com.pashumitra.dto.DoctorDetailsResponse;
import com.pashumitra.dto.DoctorListResponse;
import com.pashumitra.dto.UpdateDoctorRequest;
import com.pashumitra.dto.UpdateDoctorStatusRequest;

import java.util.List;

public interface AdminDoctorService {

    List<DoctorListResponse> getAllDoctors();

    DoctorDetailsResponse getDoctorById(Long id);

    DoctorDetailsResponse updateDoctor(
            Long id,
            UpdateDoctorRequest request
    );

    DoctorDetailsResponse updateDoctorStatus(
            Long id,
            UpdateDoctorStatusRequest request
    );
}