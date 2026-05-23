package ra.edu.java.hwss0601.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "vehicles")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vehicle_id")
    private Long id;
    @Column(name = "license_plate", length = 50, nullable = false, unique = true)
    private String licensePlate;
    @Column(name = "color", length = 50, nullable = false)
    private String color;
    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private VehicleType type;
    @OneToMany(mappedBy = "vehicle")
    @JsonIgnore
    private List<ParkingTicket> parkingTickets;
}
