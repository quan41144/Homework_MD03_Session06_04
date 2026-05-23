package ra.edu.java.hwss0601.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.java.hwss0601.model.dto.request.VehicleCreateRequest;
import ra.edu.java.hwss0601.model.dto.response.mapping.VehicleResponse;
import ra.edu.java.hwss0601.model.dto.response.wrapper.ApiResponse;
import ra.edu.java.hwss0601.model.dto.response.wrapper.PageResponse;
import ra.edu.java.hwss0601.service.VehicleService;

@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService vehicleService;
    @Value("${pageSizeVehicle}")
    private Integer size;
    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponse>> insertVehicle(@RequestBody VehicleCreateRequest request) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Insert new vehicle successfully!",
                vehicleService.save(request),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getVehicle(
            @RequestParam(name = "page", defaultValue = "1") Integer page,
            @RequestParam(name = "size", defaultValue = "10") Integer size,
            @RequestParam(name = "sortBy", required = false) String sortBy,
            @RequestParam(name = "direction", required = false) String dir,
            @RequestParam(name = "keyword", required = false) String keyword
    ) {
        Page<VehicleResponse> vehiclePage = vehicleService.getPagedVehicles(page, size, sortBy, dir, keyword);
        PageResponse<VehicleResponse> pageResponse = PageResponse.<VehicleResponse>builder()
                .items(vehiclePage.getContent())
                .page(vehiclePage.getNumber())
                .size(vehiclePage.getSize())
                .totalItems(vehiclePage.getTotalElements())
                .totalPages(vehiclePage.getTotalPages())
                .isLast(vehiclePage.isLast())
                .build();
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy danh sách xe trang " + page + " thành công!",
                pageResponse,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
