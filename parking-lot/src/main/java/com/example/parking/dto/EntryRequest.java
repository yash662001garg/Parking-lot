package com.example.parking.dto;
import com.example.parking.model.VehicleType;
public class EntryRequest {
 private String plateNumber; private VehicleType type;
 public String getPlateNumber(){return plateNumber;} public void setPlateNumber(String s){plateNumber=s;}
 public VehicleType getType(){return type;} public void setType(VehicleType t){type=t;}
}
