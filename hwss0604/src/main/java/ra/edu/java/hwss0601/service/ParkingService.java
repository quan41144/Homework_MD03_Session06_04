package ra.edu.java.hwss0601.service;

import ra.edu.java.hwss0601.model.dto.request.TicketRequest;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketResponse;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketSummaryResponse;

import java.util.List;

public interface ParkingService {
    TicketResponse checkIn(TicketRequest request);
    TicketResponse checkOut(Long vehicleId);
    List<TicketSummaryResponse> getTodayTicketsSummary();
}
