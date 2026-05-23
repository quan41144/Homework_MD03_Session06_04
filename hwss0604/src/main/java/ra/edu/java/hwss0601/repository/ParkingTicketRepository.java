package ra.edu.java.hwss0601.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.java.hwss0601.model.dto.response.mapping.TicketSummaryResponse;
import ra.edu.java.hwss0601.model.entity.ParkingTicket;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    @Query("select pt from ParkingTicket pt where pt.vehicle.id = :vehicleId and pt.checkOutTime is null order by pt.checkInTime desc")
    Optional<ParkingTicket> findCurrentTicketByVehicleId(@Param("vehicleId") Long vehicleId);
    @Query("select new ra.edu.java.hwss0601.model.dto.response.mapping.TicketSummaryResponse( " +
            "pt.id, pt.vehicle.licensePlate, pt.zone.name, pt.vehicle.type, pt.checkInTime, pt.checkOutTime) " +
            "from ParkingTicket pt " +
            "where pt.checkInTime between :startOfDay and :endOfDay")
    List<TicketSummaryResponse> findAllTicketsForToday(
            @Param("startOfDay")LocalDateTime startOfDay,
            @Param("endOfDay")LocalDateTime endOfDay
    );
}
