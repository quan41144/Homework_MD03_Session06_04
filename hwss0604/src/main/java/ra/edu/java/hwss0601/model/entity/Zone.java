package ra.edu.java.hwss0601.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "zones")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class Zone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "zone_id")
    private Long id;
    @Column(name = "zone_name", length = 50, nullable = false)
    private String name;
    @Column(name = "capacity")
    private Integer capacity;
    @Column(name = "occupied_spots")
    private Integer occupiedSpots;
    @OneToMany(mappedBy = "zone")
    @JsonIgnore
    private List<ParkingTicket> parkingTickets;
}
