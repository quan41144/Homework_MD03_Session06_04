package ra.edu.java.hwss0601.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.java.hwss0601.model.dto.request.TicketRequest;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketResponse;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketSummaryResponse;
import ra.edu.java.hwss0601.model.dto.response.wrapper.ApiResponse;
import ra.edu.java.hwss0601.model.entity.Zone;
import ra.edu.java.hwss0601.repository.ZoneRepository;
import ra.edu.java.hwss0601.service.ParkingService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class ParkingTicketController {
    private final ParkingService parkingService;
    private final ZoneRepository zoneRepository;
    @PostMapping("/zones-direct")
    public ResponseEntity<ApiResponse<Zone>> createZone(@RequestBody Zone zone) {
        zone.setOccupiedSpots(0);
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Tạo khu vực đỗ xe mới thành công!",
                zoneRepository.save(zone),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
    @PostMapping("/check-in")
    public ResponseEntity<ApiResponse<TicketResponse>> checkIn(@RequestBody TicketRequest request){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Phương tiện check in thành công!",
                parkingService.checkIn(request),
                HttpStatus.CREATED
        ),  HttpStatus.CREATED);
    }
    @PutMapping("/check-out/{vehicleId}")
    public ResponseEntity<ApiResponse<TicketResponse>> checkOut(@PathVariable("vehicleId") Long vehicleId){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Phương tiện đã check out thành công!",
                parkingService.checkOut(vehicleId),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<List<TicketSummaryResponse>>> getTodayTicketsSummary(){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy danh sách tổng hợp vé xe ngày hôm nay thành công!",
                parkingService.getTodayTicketsSummary(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
