package ra.edu.java.hwss0601.service;

import org.springframework.data.domain.Page;
import ra.edu.java.hwss0601.model.dto.request.VehicleCreateRequest;
import ra.edu.java.hwss0601.model.dto.response.mapping.VehicleResponse;

public interface VehicleService {
    VehicleResponse save(VehicleCreateRequest request);
    Page<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword);
}
