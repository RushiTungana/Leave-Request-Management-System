package com.demo.service;

import java.util.List;
import com.demo.model.LeaveRequest;
import com.demo.exception.LeaveException;
import com.demo.exception.LeaveNotFoundException;

public interface LeaveService {

    void applyLeave(LeaveRequest leave) throws LeaveException;

    List<LeaveRequest> getAllLeaves() throws LeaveException;

    List<LeaveRequest> getMyLeaves(int employeeId) throws LeaveException;

    LeaveRequest getLeaveById(int id)
            throws LeaveNotFoundException, LeaveException;

    void updateLeave(LeaveRequest leave)
            throws LeaveNotFoundException, LeaveException;

    void deleteLeave(int id, int employeeId)
            throws LeaveNotFoundException, LeaveException;

    void approveLeave(int id, String remarks) throws LeaveException;

    void rejectLeave(int id, String remarks) throws LeaveException;

    int getTotalLeaves() throws LeaveException;

    int getPendingLeaves() throws LeaveException;
}

