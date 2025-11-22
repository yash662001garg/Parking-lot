package com.example.parking.controller;
import com.example.parking.dto.*;
import com.example.parking.model.VehicleType;
import com.example.parking.service.ParkingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/parking")
public class ParkingController {

 private final ParkingService svc; 
 
 public ParkingController(ParkingService s)
 {svc=s;}

 @PostMapping("/entry")
 public ResponseEntity<?> entry(@RequestBody EntryRequest r){
  return svc.checkIn(r.getPlateNumber(),r.getType())
   .map(tx->ResponseEntity.ok(Map.of("transactionId",tx.getId(),"spotId",tx.getSpot().getId(),"floor",tx.getSpot().getFloor(),"spotNumber",tx.getSpot().getSpotNumber(),"checkIn",tx.getCheckIn())))
   .orElseGet(()->ResponseEntity.status(409).body(Map.of("error","No spot available")));
 }
 @PostMapping("/exit")
 public ResponseEntity<?> exit(@RequestBody ExitRequest r){
  return svc.checkOut(r.getPlateNumber())
   .map(f->ResponseEntity.ok(Map.of("feeInCents",f)))
   .orElseGet(()->ResponseEntity.status(404).body(Map.of("error", Long.valueOf("Active transaction not found"))));
 }
}
