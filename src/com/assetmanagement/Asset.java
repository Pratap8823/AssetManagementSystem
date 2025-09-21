package com.assetmanagement;

import java.time.LocalDate;

public class Asset 
{
	private int assetId;
    private String assetType;
    private String brand;
    private String model;
    private String serialNumber;
    private LocalDate purchaseDate;
    private String status;
    private String assignedTo;
    private String location;
    private String notes;

    public Asset() {}

    public Asset(String assetType, String brand, String model, String serialNumber, LocalDate purchaseDate,
                 String status, String assignedTo, String location, String notes)
    {
        //this.assetId = assetId;
        this.assetType = assetType;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.purchaseDate = purchaseDate;
        this.status = status;
        this.assignedTo = assignedTo;
        this.location = location;
        this.notes = notes;
    }

    public String getAssetType()
    {
        return assetType;
    }

    public void setAssetType(String assetType)
    {
        this.assetType = assetType;
    }

    public String getBrand()
    {
        return brand;
    }

    public void setBrand(String brand)
    {
        this.brand = brand;
    }

    public String getModel()
    {
        return model;
    }

    public void setModel(String model)
    {
        this.model = model;
    }


    public String getSerialNumber()
    {
    	return serialNumber;
    }

    public void setSerialNumber(String serialNumber)
    {
    	this.serialNumber = serialNumber;
    }

    public LocalDate getPurchaseDate()
    {
    	return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate)
    {
    	this.purchaseDate = purchaseDate;
    }

    public String getStatus()
    {
    	return status;
    }

    public void setStatus(String status)
    {
    	this.status = status;
    }

    public String getAssignedTo()
    {
    	return assignedTo;
    }

    public void setAssignedTo(String assignedTo)
    {
    	this.assignedTo = assignedTo;
    }

    public String getLocation()
    {
    	return location;
    }

    public void setLocation(String location)
    {
    	this.location = location;
    }

    public String getNotes()
    {
    	return notes;
    }

    public void setNotes(String notes)
    {
    	this.notes = notes;
    }

    public int getAssetId()
    {
    	return assetId;
    }

    public void setAssetId(int assetId)
    {
    	this.assetId = assetId;
    }
    @Override
    public String toString()
    {
        return "Asset{" +
            "assetId=" + assetId +
            ", assetType='" + assetType + '\'' +
            ", brand='" + brand + '\'' +
            ", model='" + model + '\'' +
            ", serialNumber='" + serialNumber + '\'' +
            ", purchaseDate=" + purchaseDate +
            ", status='" + status + '\'' +
            ", assignedTo='" + assignedTo + '\'' +
            ", location='" + location + '\'' +
            ", notes='" + notes + '\'' +
            '}';
    }
}