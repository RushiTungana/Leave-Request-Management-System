package com.demo.DAO;

import java.util.List;
import com.demo.model.LeaveRequest;

public interface LeaveDAO {

    boolean createLeave(LeaveRequest leave) throws Exception;

    List<LeaveRequest> getAllLeaves() throws Exception;

    List<LeaveRequest> getLeavesByEmployee(int employeeId)
            throws Exception;

    LeaveRequest getLeaveById(int id) throws Exception;

    boolean updateLeave(LeaveRequest leave) throws Exception;

    boolean deleteLeave(int id, int employeeId) throws Exception;

    boolean updateStatus(int id, String status, String remarks)
            throws Exception;

    int getTotalLeaves() throws Exception;

    int getPendingLeaves() throws Exception;
}

