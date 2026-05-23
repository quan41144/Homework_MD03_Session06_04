package ra.edu.java.hwss0601.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0601.model.dto.request.TicketRequest;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketResponse;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketSummaryResponse;
import ra.edu.java.hwss0601.model.entity.ParkingTicket;
import ra.edu.java.hwss0601.model.entity.Vehicle;
import ra.edu.java.hwss0601.model.entity.Zone;
import ra.edu.java.hwss0601.repository.ParkingTicketRepository;
import ra.edu.java.hwss0601.repository.VehicleRepository;
import ra.edu.java.hwss0601.repository.ZoneRepository;
import ra.edu.java.hwss0601.service.ParkingService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingServiceImpl implements ParkingService {
    private final ParkingTicketRepository parkingTicketRepository;
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;
    @Override
    @Transactional
    public TicketResponse checkIn(TicketRequest request) {
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Phương tiện có ID " + request.getVehicleId() + " không tồn tại!"));
        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() -> new RuntimeException("Khu vực có ID " + request.getZoneId() + " không tồn tại!"));
        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Khu " + zone.getName() + " đã hết chỗ trống!");
        }
        ParkingTicket ticket = ParkingTicket.builder()
                .vehicle(vehicle)
                .zone(zone)
                .checkInTime(LocalDateTime.now())
                .build();
        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);
        zoneRepository.save(zone);
        ParkingTicket savedTicket = parkingTicketRepository.save(ticket);
        return TicketResponse.builder()
                .id(ticket.getId())
                .licensePlate(ticket.getVehicle().getLicensePlate())
                .zoneName(ticket.getZone().getName())
                .checkInTime(ticket.getCheckInTime())
                .checkOutTime(ticket.getCheckOutTime())
                .build();
    }

    @Override
    public TicketResponse checkOut(Long vehicleId) {
        return null;
    }

    @Override
    public List<TicketSummaryResponse> getTodayTicketsSummary() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);
        return parkingTicketRepository.findAllTicketsForToday(startOfDay, endOfDay);
    }
}
