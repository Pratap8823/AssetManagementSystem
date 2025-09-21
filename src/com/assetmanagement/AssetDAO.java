package com.assetmanagement;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AssetDAO 
{
	
	public void addAsset(Asset asset) throws SQLException {
        String sql = "INSERT INTO asset (asset_type, brand, model, serial_number, purchase_date, status, assigned_to, location, notes) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[] { "asset_id" })) 
        {

            ps.setString(1, asset.getAssetType());
            ps.setString(2, asset.getBrand());
            ps.setString(3, asset.getModel());
            ps.setString(4, asset.getSerialNumber());
            
            if (asset.getPurchaseDate() != null)
                ps.setDate(5, java.sql.Date.valueOf(asset.getPurchaseDate()));
            else
                ps.setNull(5, Types.DATE);
            ps.setString(6, asset.getStatus());
            ps.setString(7, asset.getAssignedTo());
            ps.setString(8, asset.getLocation());
            ps.setString(9, asset.getNotes());

            int affected = ps.executeUpdate();
            if (affected == 0) throw new SQLException("Inserting asset failed, no rows affected.");

            // Try to get the generated asset_id
            boolean idSet = false;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    Object keyObj = keys.getObject(1);
                    if (keyObj instanceof Number) {
                        asset.setAssetId(((Number) keyObj).intValue());
                        idSet = true;
                    }
                }
            }

            // Fallback: fetch asset_id using serial_number (must be unique)
            if (!idSet) {
                fetchAssetIdBySerialNumber(conn, asset);
            }
        }
    }
	// Helper method to fetch asset_id by serial_number
	private void fetchAssetIdBySerialNumber(Connection conn, Asset asset) throws SQLException 
	{
	    String fetchIdSql = "SELECT asset_id FROM asset WHERE serial_number = ?";
	    try (PreparedStatement fetchPs = conn.prepareStatement(fetchIdSql)) {
	        fetchPs.setString(1, asset.getSerialNumber());
	        try (ResultSet rs = fetchPs.executeQuery()) 
	        {
	            if (rs.next()) 
	            {
	                asset.setAssetId(rs.getInt(1));
	            }
	        }
	    }
	}

	public List<Asset> getAllAssets() throws SQLException 
	{
	    List<Asset> list = new ArrayList<>();
	    String sql = "SELECT asset_id, asset_type, brand, model, serial_number, purchase_date, status, assigned_to, location, notes FROM asset ORDER BY asset_id";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) 
	        {
	            Asset a = readAssetFromResultSet(rs);
	            list.add(a);
	        }
	    }
	    return list;
	}

	public Asset getAssetById(int id) throws SQLException {
	    String sql = "SELECT * FROM asset WHERE asset_id = ?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) return readAssetFromResultSet(rs);
	            else return null;
	        }
	    }
	}

	public boolean updateAsset(Asset asset) throws SQLException {
	    String sql = "UPDATE asset SET asset_type=?, brand=?, model=?, serial_number=?, purchase_date=?, status=?, assigned_to=?, location=?, notes=? WHERE asset_id=?";
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, asset.getAssetType());
	        ps.setString(2, asset.getBrand());
	        ps.setString(3, asset.getModel());
	        ps.setString(4, asset.getSerialNumber());
	        if (asset.getPurchaseDate() != null) 
	        	ps.setDate(5, java.sql.Date.valueOf(asset.getPurchaseDate()));
	        else 
	        	ps.setNull(5, Types.DATE);
	        ps.setString(6, asset.getStatus());
	        ps.setString(7, asset.getAssignedTo());
	        ps.setString(8, asset.getLocation());
	        ps.setString(9, asset.getNotes());
	        ps.setInt(10, asset.getAssetId());

	        int updated = ps.executeUpdate();
	        return updated > 0;
	        }
	     }

	   public boolean deleteAsset(int id) throws SQLException 
	   {
	       String sql = "DELETE FROM asset WHERE asset_id = ?";
	       try (Connection conn = DBConnection.getConnection();
	            PreparedStatement ps = conn.prepareStatement(sql)) 
	       {
	           ps.setInt(1, id);
	           return ps.executeUpdate() > 0;
	       }
	   }

	   public List<Asset> searchAssets(String keyword) throws SQLException 
	   {
	       List<Asset> list = new ArrayList<>();
	       String sql = "SELECT * FROM asset WHERE LOWER(brand) LIKE ? OR LOWER(model) LIKE ? OR LOWER(serial_number) LIKE ? OR LOWER(asset_type) LIKE ?";
	       try (Connection conn = DBConnection.getConnection();
	            PreparedStatement ps = conn.prepareStatement(sql)) 
	       {
	            String like = "%" + keyword.toLowerCase() + "%";
	            ps.setString(1, like);
	            ps.setString(2, like);
	            ps.setString(3, like);
	            ps.setString(4, like);
	            try (ResultSet rs = ps.executeQuery()) 
	            {
	                while (rs.next()) list.add(readAssetFromResultSet(rs));
	            }
	        }
	         return list;
	    }

	    public List<Asset> filterByPurchaseDate(LocalDate from, LocalDate to) throws SQLException 
	    {
	        List<Asset> list = new ArrayList<>();
	        String sql = "SELECT * FROM asset WHERE purchase_date BETWEEN ? AND ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) 
	        {
	             ps.setDate(1, java.sql.Date.valueOf(from));
	             ps.setDate(2, java.sql.Date.valueOf(to));
	             try (ResultSet rs = ps.executeQuery()) 
	             {
	                 while (rs.next()) list.add(readAssetFromResultSet(rs));
	             }
	         }
	         return list;
	    }
	    
	    private Asset readAssetFromResultSet(ResultSet rs) throws SQLException
	    {
	        Asset a = new Asset();
	        a.setAssetId(rs.getInt("asset_id"));
	        a.setAssetType(rs.getString("asset_type"));
	        a.setBrand(rs.getString("brand"));
	        a.setModel(rs.getString("model"));
	        a.setSerialNumber(rs.getString("serial_number"));
	        Date pd = rs.getDate("purchase_date");
	        if (pd != null) a.setPurchaseDate(pd.toLocalDate());
	        a.setStatus(rs.getString("status"));
	        a.setAssignedTo(rs.getString("assigned_to"));
	        a.setLocation(rs.getString("location"));
	        a.setNotes(rs.getString("notes"));
	        return a;
	    }

}