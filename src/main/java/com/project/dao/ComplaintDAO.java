package com.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.project.model.Complaint;
import com.project.util.DBConnection;

public class ComplaintDAO {
    public List<Complaint> getAllComplaints() throws Exception {

        List<Complaint> complaints = new ArrayList<>();
        Connection conn = DBConnection.establishConnection();
        String query = "select * from complaints";
        PreparedStatement ps = conn.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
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