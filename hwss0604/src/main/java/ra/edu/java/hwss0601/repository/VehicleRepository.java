package ra.edu.java.hwss0601.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.java.hwss0601.model.dto.response.mapping.VehicleResponse;
import ra.edu.java.hwss0601.model.entity.Vehicle;
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("select new ra.edu.java.hwss0601.model.dto.response.mapping.VehicleResponse(v.id, v.licensePlate, v.color, v.type) " +
    "from Vehicle v " +
    "where (:keyword is null or :keyword = '' or lower(v.licensePlate) like lower(concat('%', :keyword ,'%')))")
    Page<VehicleResponse> findAllByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
