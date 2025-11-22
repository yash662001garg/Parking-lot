package com.example.parking.service;
import com.example.parking.model.*;import com.example.parking.repository.ParkingSpotRepository;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service
public class AllocationService {
 private final ParkingSpotRepository repo;
 public AllocationService(ParkingSpotRepository r){repo=r;}
 @Transactional
 public Optional<ParkingSpot> allocate(VehicleType type){
   List<ParkingSpot> list = repo.findAvailableBySizeForUpdate(type);
   if(list.isEmpty()) return Optional.empty();
   ParkingSpot s=list.get(0); s.setAvailable(false); repo.save(s); return Optional.of(s);
 }
 @Transactional
 public void free(Long id){ repo.findById(id).ifPresent(s->{s.setAvailable(true);repo.save(s);}); }
}
