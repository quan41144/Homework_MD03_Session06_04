package ra.edu.java.hwss0601.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0601.model.dto.request.VehicleCreateRequest;
import ra.edu.java.hwss0601.model.dto.response.mapping.VehicleResponse;
import ra.edu.java.hwss0601.model.entity.Vehicle;
import ra.edu.java.hwss0601.repository.VehicleRepository;
import ra.edu.java.hwss0601.service.VehicleService;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;

    @Override
    public VehicleResponse save(VehicleCreateRequest request) {
        Vehicle vehicle = Vehicle.builder()
                .licensePlate(request.getLicensePlate())
                .color(request.getColor())
                .type(request.getType())
                .build();
        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return VehicleResponse.builder()
                .id(savedVehicle.getId())
                .licensePlate(savedVehicle.getLicensePlate())
                .color(savedVehicle.getColor())
                .vehicleType(savedVehicle.getType())
                .build();
    }

    @Override
    public Page<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword) {
        if (page < 0) {
            page = 0;
        }
        Sort sort;
        Pageable pageable;
        String field = (sortBy == null) ? "id" : sortBy;
        switch(field) {
            case "licensePlate":
                sort = Sort.by("licensePlate");
                break;
            case "color":
                sort = Sort.by("color");
                break;
            case "type":
                sort = Sort.by("type");
                break;
            default:
                sort = Sort.by("id");
                break;
        }
        String dir = (direction == null) ? "" : direction.toLowerCase().trim();
        switch(dir) {
            case "asc":
                sort = sort.ascending();
                break;
            case "desc":
            default:
                sort = sort.descending();
                break;
        }
        pageable = PageRequest.of(page, size, sort);
        return vehicleRepository.findAllByKeyword(keyword, pageable);
    }
}
