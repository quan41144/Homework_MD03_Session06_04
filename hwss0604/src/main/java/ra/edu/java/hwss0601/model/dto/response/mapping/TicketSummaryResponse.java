package ra.edu.java.hwss0601.model.dto.response.mapping;

import lombok.*;
import ra.edu.java.hwss0601.model.entity.VehicleType;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TicketSummaryResponse {
    private Long id;
    private String licensePlate;
    private String zoneName;
    private VehicleType vehicleType;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
}
