package com.pashumitra.service;

import com.pashumitra.dto.FarmerDetailsResponse;
import com.pashumitra.dto.FarmerListResponse;
import com.pashumitra.dto.UpdateFarmerRequest;
import com.pashumitra.dto.UpdateFarmerStatusRequest;

import java.util.List;

public interface AdminFarmerService {

    List<FarmerListResponse> getAllFarmers();

    FarmerDetailsResponse getFarmerById(Long id);

    FarmerDetailsResponse updateFarmer(
            Long id,
            UpdateFarmerRequest request
    );

    FarmerDetailsResponse updateFarmerStatus(
            Long id,
            UpdateFarmerStatusRequest request
    );
}