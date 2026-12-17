package com.demo.DAO;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.LeaveRequest;
import com.demo.utility.DBConnection;

public class LeaveDAOImp implements LeaveDAO {

    @Override
    public boolean createLeave(LeaveRequest l) throws Exception {

        String sql = "INSERT INTO leave_requests(employee_id,leave_type,start_date,end_date,reason,status) VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, l.getEmployeeId());
            ps.setString(2, l.getLeaveType());
            ps.setDate(3, Date.valueOf(l.getStartDate()));
            ps.setDate(4, Date.valueOf(l.getEndDate()));
            ps.setString(5, l.getReason());
            ps.setString(6, "PENDING");

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<LeaveRequest> getAllLeaves() throws Exception {

        List<LeaveRequest> list = new ArrayList<>();

        String sql = "SELECT l.*,e.fullname FROM leave_requests l JOIN employees e ON l.employee_id=e.id ORDER BY l.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapLeave(rs));
            }
        }

        return list;
    }

    @Override
    public List<LeaveRequest> getLeavesByEmployee(int employeeId)
            throws Exception {

        List<LeaveRequest> list = new ArrayList<>();

        String sql = "SELECT l.*,e.fullname FROM leave_requests l JOIN employees e ON l.employee_id=e.id WHERE l.employee_id=? ORDER BY l.id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(mapLeave(rs));
                }
            }
        }

        return list;
    }

    @Override
    public LeaveRequest getLeaveById(int id) throws Exception {

        String sql = "SELECT l.*,e.fullname FROM leave_requests l JOIN employees e ON l.employee_id=e.id WHERE l.id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapLeave(rs);
                }
            }
        }

        return null;
    }

    @Override
    public boolean updateLeave(LeaveRequest l) throws Exception {

        String sql = "UPDATE leave_requests SET leave_type=?,start_date=?,end_date=?,reason=? WHERE id=? AND employee_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, l.getLeaveType());
            ps.setDate(2, Date.valueOf(l.getStartDate()));
            ps.setDate(3, Date.valueOf(l.getEndDate()));
            ps.setString(4, l.getReason());
            ps.setInt(5, l.getId());
            ps.setInt(6, l.getEmployeeId());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteLeave(int id, int employeeId) throws Exception {

        String sql = "DELETE FROM leave_requests WHERE id=? AND employee_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, employeeId);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateStatus(int id, String status, String remarks)
            throws Exception {

        String sql = "UPDATE leave_requests SET status=?,admin_remarks=? WHERE id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, remarks);
            ps.setInt(3, id);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public int getTotalLeaves() throws Exception {

        String sql = "SELECT COUNT(*) FROM leave_requests";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    @Override
    public int getPendingLeaves() throws Exception {

        String sql = "SELECT COUNT(*) FROM leave_requests WHERE status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    private LeaveRequest mapLeave(ResultSet rs) throws Exception {

        LeaveRequest l = new LeaveRequest();

        l.setId(rs.getInt("id"));
        l.setEmployeeId(rs.getInt("employee_id"));
        l.setEmployeeName(rs.getString("fullname"));
        l.setLeaveType(rs.getString("leave_type"));
        l.setStartDate(rs.getString("start_date"));
        l.setEndDate(rs.getString("end_date"));
        l.setReason(rs.getString("reason"));
        l.setStatus(rs.getString("status"));
        l.setAdminRemarks(rs.getString("admin_remarks"));

        return l;
    }
}

