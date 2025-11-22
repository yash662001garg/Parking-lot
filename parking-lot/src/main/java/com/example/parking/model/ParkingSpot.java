package com.example.parking.model;
import javax.persistence.*;
@Entity
@Table(name="parking_spot")
public class ParkingSpot {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private int floor; private int spotNumber;
 @Enumerated(EnumType.STRING) private VehicleType size;
 private boolean available = true;
 public ParkingSpot() {}
 public Long getId(){return id;} public int getFloor(){return floor;} public void setFloor(int f){floor=f;}
 public int getSpotNumber(){return spotNumber;} public void setSpotNumber(int s){spotNumber=s;}
 public VehicleType getSize(){return size;} public void setSize(VehicleType s){size=s;}
 public boolean isAvailable(){return available;} public void setAvailable(boolean a){available=a;}
}
