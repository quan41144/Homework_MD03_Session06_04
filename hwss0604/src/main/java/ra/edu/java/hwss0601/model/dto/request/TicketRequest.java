package ra.edu.java.hwss0601.model.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TicketRequest {
    private Long vehicleId;
    private Long zoneId;
}
