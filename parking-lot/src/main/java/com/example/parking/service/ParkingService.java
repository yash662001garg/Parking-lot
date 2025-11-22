package com.example.parking.service;
import com.example.parking.model.*;import com.example.parking.repository.*;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.*;
@Service
public class ParkingService {
 private final AllocationService alloc; private final VehicleRepository vRepo; private final ParkingTransactionRepository tRepo;
 public ParkingService(AllocationService a,VehicleRepository v,ParkingTransactionRepository t){alloc=a;vRepo=v;tRepo=t;}
 private static final long M=5000,C=10000,B=20000;
 @Transactional
 public Optional<ParkingTransaction> checkIn(String plate, VehicleType type){
   Vehicle v = new Vehicle(plate,type); vRepo.save(v);
   Optional<ParkingSpot> s = alloc.allocate(type);
   if(s.isEmpty()) return Optional.empty();
   ParkingTransaction tx = new ParkingTransaction(v,s.get(),Instant.now()); tRepo.save(tx); return Optional.of(tx);
 }
 @Transactional
 public Optional<Long> checkOut(String plate){
  Optional<ParkingTransaction> o = tRepo.findTopByVehicle_PlateNumberAndCheckOutIsNullOrderByCheckInDesc(plate);
  if(o.isEmpty()) return Optional.empty();
  ParkingTransaction tx=o.get(); tx.setCheckOut(Instant.now());
  long rate = tx.getVehicle().getType()==VehicleType.MOTORCYCLE?M: tx.getVehicle().getType()==VehicleType.BUS?B:C;
  long mins = Math.max(1, Duration.between(tx.getCheckIn(),tx.getCheckOut()).toMinutes());
  long hours = (mins+59)/60; long fee = hours*rate; tx.setFeeInCents(fee); tRepo.save(tx);
  alloc.free(tx.getSpot().getId()); return Optional.of(fee);
 }
}
