package com.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.project.model.Complaint;
import com.project.util.DBConnection;

public class ComplaintDAO {

    // REPORT / ADD COMPLAINT
    public boolean report(Complaint cmp) throws Exception {
        boolean status = false;
        Connection conn = DBConnection.establishConnection();
        String query = "insert into complaints " + "(user_id, zone_type, sub_type, location, exact_address, description) " + "values (?, ?, ?, ?, ?, ?)";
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


    // GET MY COMPLAINTS - CITIZEN
    public List<Complaint> mycomplaints(int user_id) throws Exception {
        List<Complaint> list = new ArrayList<>();
        Connection conn = DBConnection.establishConnection();
        String query = "select * from complaints where user_id = ?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, user_id);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Complaint cmp = new Complaint();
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

    // GET ALL COMPLAINTS - ADMIN
    public List<Complaint> getAllComplaints() throws Exception {
        List<Complaint> complaints = new ArrayList<>();
        Connection conn = DBConnection.establishConnection();
        String query = "SELECT * FROM complaints";
        PreparedStatement ps = conn.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Complaint complaint = new Complaint();
            complaint.setComplaint_id(rs.getInt("complaint_id"));
            complaint.setUser_id(rs.getInt("user_id"));
            complaint.setZone_type(rs.getString("zone_type"));
            complaint.setSub_type(rs.getString("sub_type"));
            complaint.setLocation(rs.getString("location"));
            complaint.setExact_address(rs.getString("exact_address"));
            complaint.setDescription(rs.getString("description"));
            complaint.setStatus(rs.getString("status"));
            complaint.setCreated_at(rs.getTimestamp("created_at"));
            complaints.add(complaint);
        }

        rs.close();
        ps.close();
        conn.close();

        return complaints;
    }
}