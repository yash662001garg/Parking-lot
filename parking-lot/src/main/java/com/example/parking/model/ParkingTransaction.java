package com.example.parking.model;
import javax.persistence.*; import java.time.Instant;
@Entity
public class ParkingTransaction {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne private Vehicle vehicle;
 @ManyToOne private ParkingSpot spot;
 private Instant checkIn; private Instant checkOut; private long feeInCents;
 public ParkingTransaction() {}
 public ParkingTransaction(Vehicle v, ParkingSpot s, Instant ci){ vehicle=v; spot=s; checkIn=ci; }
 public Long getId(){return id;} public Vehicle getVehicle(){return vehicle;} public ParkingSpot getSpot(){return spot;}
 public Instant getCheckIn(){return checkIn;} public Instant getCheckOut(){return checkOut;}
 public void setCheckOut(Instant c){checkOut=c;} public long getFeeInCents(){return feeInCents;}
 public void setFeeInCents(long f){feeInCents=f;}
}
