package com.example.parking.repository;
import com.example.parking.model.ParkingSpot;import com.example.parking.model.VehicleType;
import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
import javax.persistence.LockModeType;import java.util.List;
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot,Long>{
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select p from ParkingSpot p where p.available=true and p.size=:s order by p.floor asc,p.spotNumber asc")
 List<ParkingSpot> findAvailableBySizeForUpdate(@Param("s") VehicleType size);
}
