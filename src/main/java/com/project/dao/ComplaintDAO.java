package com.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.project.model.Complaints;
import com.project.util.DBConnection;

public class ComplaintDAO {

    // =====================================================
    // 1. REPORT COMPLAINT
    // =====================================================

    public boolean report(Complaints cmp) throws Exception {

        boolean status = false;

        Connection conn = DBConnection.establishConnection();

        String query = "INSERT INTO complaints "
                + "(user_id, zone_type, sub_type, location, exact_address, description) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setInt(1, cmp.getUser_id());
        ps.setString(2, cmp.getZone_type());
        ps.setString(3, cmp.getSub_type());
        ps.setString(4, cmp.getLocation());
        ps.setString(5, cmp.getExact_address());
        ps.setString(6, cmp.getDescription());

        int row = ps.executeUpdate();

        if (row > 0) {
            status = true;
        }

        ps.close();
        conn.close();

        return status;
    }


    // =====================================================
    // 2. GET MY COMPLAINTS - CITIZEN
    // =====================================================

    public List<Complaints> mycomplaints(int user_id) throws Exception {

        List<Complaints> list = new ArrayList<Complaints>();

        Connection conn = DBConnection.establishConnection();

        String query = "SELECT * FROM complaints WHERE user_id = ?";

        PreparedStatement ps = conn.prepareStatement(query);

        ps.setInt(1, user_id);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Complaints cmp = new Complaints();

            cmp.setComplaint_id(rs.getInt("complaint_id"));
            cmp.setUser_id(rs.getInt("user_id"));
            cmp.setZone_type(rs.getString("zone_type"));
            cmp.setSub_type(rs.getString("sub_type"));
            cmp.setLocation(rs.getString("location"));
            cmp.setExact_address(rs.getString("exact_address"));
            cmp.setDescription(rs.getString("description"));
            cmp.setStatus(rs.getString("status"));
            cmp.setCreated_at(rs.getTimestamp("created_at"));

            list.add(cmp);
        }

        rs.close();
        ps.close();
        conn.close();

        return list;
    }


    // =====================================================
    // 3. SEARCH COMPLAINTS - TECHNICIAN
    // =====================================================

    public List<Complaints> searchcomplaints(
            String complaint_id, String location) throws Exception {

        List<Complaints> list = new ArrayList<Complaints>();

        Connection conn = DBConnection.establishConnection();

        PreparedStatement ps;

        // ---------------------------------------------
        // Search by Complaint ID
        // ---------------------------------------------

        if (complaint_id != null && !complaint_id.trim().isEmpty()) {

            String query =
                    "SELECT * FROM complaints WHERE complaint_id = ?";

            ps = conn.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(complaint_id));
        }

        // ---------------------------------------------
        // Search by Location
        // ---------------------------------------------

        else if (location != null && !location.trim().isEmpty()) {

            String query =
                    "SELECT * FROM complaints WHERE location LIKE ?";

            ps = conn.prepareStatement(query);

            ps.setString(1, "%" + location + "%");
        }

        // ---------------------------------------------
        // Nothing entered → show all complaints
        // ---------------------------------------------

        else {

            String query =
                    "SELECT * FROM complaints";

            ps = conn.prepareStatement(query);
        }

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Complaints cmp = new Complaints();

            cmp.setComplaint_id(rs.getInt("complaint_id"));
            cmp.setUser_id(rs.getInt("user_id"));
            cmp.setZone_type(rs.getString("zone_type"));
            cmp.setSub_type(rs.getString("sub_type"));
            cmp.setLocation(rs.getString("location"));
            cmp.setExact_address(rs.getString("exact_address"));
            cmp.setDescription(rs.getString("description"));
            cmp.setStatus(rs.getString("status"));
            cmp.setCreated_at(rs.getTimestamp("created_at"));

            list.add(cmp);
        }

        rs.close();
        ps.close();
        conn.close();

        return list;
    }


    // =====================================================
    // 4. GET ALL COMPLAINTS - ADMIN
    // =====================================================

    public List<Complaints> getAllComplaints() throws Exception {

        List<Complaints> list = new ArrayList<Complaints>();

        Connection conn = DBConnection.establishConnection();

        String query = "SELECT * FROM complaints";

        PreparedStatement ps = conn.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Complaints cmp = new Complaints();

            cmp.setComplaint_id(rs.getInt("complaint_id"));
            cmp.setUser_id(rs.getInt("user_id"));
            cmp.setZone_type(rs.getString("zone_type"));
            cmp.setSub_type(rs.getString("sub_type"));
            cmp.setLocation(rs.getString("location"));
            cmp.setExact_address(rs.getString("exact_address"));
            cmp.setDescription(rs.getString("description"));
            cmp.setStatus(rs.getString("status"));
            cmp.setCreated_at(rs.getTimestamp("created_at"));

            list.add(cmp);
        }

        rs.close();
        ps.close();
        conn.close();

        return list;
    }
    
    public Complaints getcomplaintId(int complaint_id) throws Exception {
		
    	Connection conn = DBConnection.establishConnection();
    	
    	String query = "Select * from complaints where complaint_id = ?";
    	
    	PreparedStatement ps = conn.prepareStatement(query);
    	
    	ps.setInt(1, complaint_id);
    	
    	ResultSet rs = ps.executeQuery();

    	Complaints cmp = null;
    	
    	if(rs.next()) {
    		
    cmp = new Complaints();
    		
    		    cmp.setComplaint_id(rs.getInt("complaint_id"));
            cmp.setUser_id(rs.getInt("user_id"));
            cmp.setZone_type(rs.getString("zone_type"));
            cmp.setSub_type(rs.getString("sub_type"));
            cmp.setLocation(rs.getString("location"));
            cmp.setExact_address(rs.getString("exact_address"));
            cmp.setDescription(rs.getString("description"));
            cmp.setStatus(rs.getString("status"));
            cmp.setCreated_at(rs.getTimestamp("created_at"));
    		
    	}
    	
    	rs.close();
    	ps.close();
    	conn.close();
    	
    	return cmp;
    	
    }
    
    
    public List<Complaints> assignwork(int technician_id) throws Exception {
		
    	List<Complaints> list = new ArrayList<Complaints>();
    	
    	Connection conn = DBConnection.establishConnection();
    	
    	String query = "Select * from complaints where technician_id = ?";
    	
    	PreparedStatement ps = conn.prepareStatement(query);
    	
    ps.setInt(1, technician_id);
    
    ResultSet rs  = ps.executeQuery();
    
    Complaints cmp = null;
    
    while(rs.next()) {
    	
    	cmp = new Complaints();
		
	cmp.setComplaint_id(rs.getInt("complaint_id"));
    cmp.setUser_id(rs.getInt("user_id"));
    cmp.setZone_type(rs.getString("zone_type"));
    cmp.setSub_type(rs.getString("sub_type"));
    cmp.setLocation(rs.getString("location"));
    cmp.setExact_address(rs.getString("exact_address"));
    cmp.setDescription(rs.getString("description"));
    cmp.setStatus(rs.getString("status"));
    cmp.setCreated_at(rs.getTimestamp("created_at"));
    	
    	list.add(cmp);
   
    }
    	
    	return list;
    	
    }
    
    public boolean updatestatus(int complaint_id , int technician_id , String status) throws Exception {
		
    	boolean result = false;
    	
    	Connection conn = DBConnection.establishConnection();
    	
    	String query = "Update complaints set status = ? where complaint_id = ? and technician_id = ?";
    	
    PreparedStatement ps = conn.prepareStatement(query);
    
    ps.setString(1, status);
    ps.setInt(2, complaint_id);
    ps.setInt(3, technician_id);
 
    int row = ps.executeUpdate();
    
    if (row > 0) {
    	
    	result = true;
    }
    	
    ps.close();
    conn.close();
    	
    	return result;
    	
    }
    
    
    
    
    
}