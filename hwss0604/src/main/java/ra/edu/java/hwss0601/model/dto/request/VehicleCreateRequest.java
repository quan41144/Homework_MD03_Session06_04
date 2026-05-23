package ra.edu.java.hwss0601.model.dto.request;

import lombok.*;
import ra.edu.java.hwss0601.model.entity.VehicleType;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VehicleCreateRequest {
    private String licensePlate;
    private String color;
    private VehicleType type;
}
