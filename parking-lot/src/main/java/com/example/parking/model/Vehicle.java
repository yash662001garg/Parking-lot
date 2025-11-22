package com.example.parking.model;
import javax.persistence.*;
@Entity
public class Vehicle {
 @Id private String plateNumber;
 @Enumerated(EnumType.STRING) private VehicleType type;
 public Vehicle() {}
 public Vehicle(String p, VehicleType t){ plateNumber=p; type=t; }
 public String getPlateNumber(){return plateNumber;} public void setPlateNumber(String s){plateNumber=s;}
 public VehicleType getType(){return type;} public void setType(VehicleType t){type=t;}
}
