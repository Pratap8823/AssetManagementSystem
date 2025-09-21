package com.assetmanagement;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class AssetManagementApp 
{
	private static final Scanner sc = new Scanner(System.in);
    private static final AssetDAO dao = new AssetDAO();

    public static void main(String[] args)
    {
        while(true)
        {
            printMenu();
            int choice = readInt("Enter choice: ");
            try {
                switch(choice)
                {
                    case 1: addAsset(); break;
                    case 2: listAssets(); break;
                    case 3: updateAsset(); break;
                    case 4: deleteAsset(); break;
                    case 5: searchAssets(); break;
                    case 6: filterByDate(); break;
                    case 7: System.out.println("Exiting..."); sc.close(); System.exit(0); break;
                    default: System.out.println("Invalid choice.");
                }
            } catch(Exception e)
            {
                System.err.println("error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void printMenu()
    {
        System.out.println("\n--- Laptop & Desktop Asset Management System ---");
        System.out.println("1. Add Asset");
        System.out.println("2. View All Assets");
        System.out.println("3. Update Asset");
        System.out.println("4. Delete Asset");
        System.out.println("5. Search Assets");
        System.out.println("6. Filter by Purchase Date Range");
        System.out.println("7. Exit");
    }

    private static void addAsset() throws Exception
    {
        System.out.println("\n-- Add New Asset --");
        String type=readString("Asset Type (Laptop/Desktop/Accessory):");
        String brand=readString("Brand: ");
        String model=readString("Model: ");
        String sn=readString("Serial Number: ");
        LocalDate pd=readDate("Purchase Date (YYYY-MM-DD) or blank: ");
        String status=readString("Status: ");
        String assignedTo=readString("Assigned To (or blank): ");
        String location=readString("Location: ");
        String notes=readString("Notes: ");
        Asset asset=new Asset(type, brand, model, sn, pd, status, assignedTo, location, notes);
        dao.addAsset(asset);
        System.out.println("Asset added with ID: "+asset.getAssetId());
    }

    private static void listAssets() throws Exception
    {
        System.out.println("\n-- All Assets --");
        List<Asset> assets=dao.getAllAssets();
        assets.forEach(a -> System.out.println(a));
    }

    private static void updateAsset() throws Exception
    {
        System.out.println("\n-- Update Asset --");
        int id=readInt("Enter Asset ID to update: ");
        Asset existing=dao.getAssetById(id);
        if(existing == null)
        {
            System.out.println("Asset not found.");
            return;
        }
        System.out.println("Current: "+existing);
        System.out.println("Leave blank to keep current value.");
        String type=readStringDefault("Asset Type ["+existing.getAssetType()+"]: ", existing.getAssetType());
        String brand=readStringDefault("Brand ["+existing.getBrand()+"]: ", existing.getBrand());
        String model=readStringDefault("Model ["+existing.getModel()+"]: ", existing.getModel());
        String sn=readStringDefault("Serial Number ["+existing.getSerialNumber()+"]: ", existing.getSerialNumber());
        LocalDate pd=readDateDefault("Purchase Date (YYYY-MM-DD) ["+existing.getPurchaseDate()+"]: ", existing.getPurchaseDate());
        String status=readStringDefault("Status ["+existing.getStatus()+"]: ", existing.getStatus());
        String assignedTo=readStringDefault("Assigned To ["+existing.getAssignedTo()+"]: ", existing.getAssignedTo());
        String location=readStringDefault("Location ["+existing.getLocation()+"]: ", existing.getLocation());
        String notes=readStringDefault("Notes ["+existing.getNotes()+"]: ", existing.getNotes());
        
        existing.setAssetType(type);
        existing.setBrand(brand);
        existing.setModel(model);
        existing.setSerialNumber(sn);
        existing.setPurchaseDate(pd);
        existing.setStatus(status);
        existing.setAssignedTo(assignedTo);
        existing.setLocation(location);
        existing.setNotes(notes);

        boolean ok=dao.updateAsset(existing);
        System.out.println(ok ? "Updated" : "Update failed");
    }

    private static void deleteAsset() throws Exception
    {
        System.out.println("\n-- Delete Asset --");
        int id=readInt("Enter Asset ID to delete: ");
        Asset a=dao.getAssetById(id);
        if(a==null)
        {
            System.out.println("Asset not found.");
            return;
        }
        String confirm=readString("Are you sure? (y/N): ");
        if(confirm.equalsIgnoreCase("y"))
        {
            boolean ok=dao.deleteAsset(id);
            System.out.println(ok ? "Deleted." : "Deleted failed.");
        }
        else System.out.println("Cancelled.");
    }

    private static void searchAssets() throws Exception
    {
        System.out.println("\n-- Search Assets --");
        String keyword=readString("Enter search keyword (brand/model/serial/type): ");
        List<Asset> results=dao.searchAssets(keyword);
        results.forEach(System.out::println);
    }

    private static void filterByDate() throws Exception{
        System.out.println("\n-- Filter by Purchase Date --");
        LocalDate from=readDate("From (YYYY-MM-DD): ");
        LocalDate to=readDate("To (YYYY-MM-DD): ");
        List<Asset> results=dao.filterByPurchaseDate(from, to);
        results.forEach(System.out::println);
    }

    private static int readInt(String prompt)
    {
        System.out.print(prompt);
        while(!sc.hasNext())
        {
            sc.next();System.out.println("Please enter a number: ");
        }
        int val=sc.nextInt(); sc.nextLine();
        return val;
    }

    private static String readString(String prompt)
    {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static String readStringDefault(String prompt, String defaultVal)
    {
        System.out.print(prompt);
        String line=sc.nextLine().trim();
        return line.isEmpty() ? defaultVal : line;
    }

    private static LocalDate readDate(String prompt)
    {
        System.out.print(prompt);
        String line=sc.nextLine().trim();
        if (line.isEmpty())
            return null;
        try {
            return LocalDate.parse(line);
        } catch(DateTimeParseException ex)
        {
            System.out.println("Invalid format. Use YYYY-MM-DD. Try again...");
            return readDate(prompt);
        }
    }

    private static LocalDate readDateDefault(String prompt, LocalDate defaultDate)
    {
        System.out.print(prompt);
        String line=sc.nextLine().trim();
        if(line.isEmpty())
            return defaultDate;
        try {
            return LocalDate.parse(line);
        }catch(DateTimeParseException ex)
        {
            System.out.println("Invalid format. Use YYYY-MM-DD. Try again...");
            return readDateDefault(prompt, defaultDate);
        }
    }
    
}
