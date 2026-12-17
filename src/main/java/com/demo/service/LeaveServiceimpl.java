package com.demo.service;



import java.time.LocalDate;
import java.util.List;

import com.demo.DAO.LeaveDAO;
import com.demo.DAO.LeaveDAOImp;
import com.demo.exception.LeaveException;
import com.demo.exception.LeaveNotFoundException;
import com.demo.model.LeaveRequest;

public class LeaveServiceimpl implements LeaveService {

    private LeaveDAO dao = new LeaveDAOImp();

    private void validate(LeaveRequest l) throws LeaveException {

        if (l.getLeaveType() == null || l.getLeaveType().isBlank()) {
            throw new LeaveException("Select leave type.");
        }

        if (l.getReason() == null || l.getReason().trim().length() < 5) {
            throw new LeaveException("Enter a reason with at least 5 characters.");
        }

        try {
            LocalDate start = LocalDate.parse(l.getStartDate());
            LocalDate end = LocalDate.parse(l.getEndDate());

            if (start.isBefore(LocalDate.now())) {
                throw new LeaveException("Start date cannot be in the past.");
            }

            if (end.isBefore(start)) {
                throw new LeaveException("End date cannot be before start date.");
            }

        } catch (java.time.DateTimeException ex) {
            throw new LeaveException("Enter valid leave dates.");
        }
    }

    @Override
    public void applyLeave(LeaveRequest l) throws LeaveException {

        try {
            validate(l);
            if (!dao.createLeave(l)) {
                throw new LeaveException("Unable to submit leave.");
            }
        } catch (LeaveException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new LeaveException("Leave application failed.", ex);
        }
    }

    @Override
    public List<LeaveRequest> getAllLeaves() throws LeaveException {
        try {
            return dao.getAllLeaves();
        } catch (Exception ex) {
            throw new LeaveException("Unable to fetch leave requests.", ex);
        }
    }

    @Override
    public List<LeaveRequest> getMyLeaves(int employeeId)
            throws LeaveException {
        try {
            return dao.getLeavesByEmployee(employeeId);
        } catch (Exception ex) {
            throw new LeaveException("Unable to fetch your leave requests.", ex);
        }
    }

    @Override
    public LeaveRequest getLeaveById(int id)
            throws LeaveNotFoundException, LeaveException {
        try {
            LeaveRequest l = dao.getLeaveById(id);

            if (l == null) {
                throw new LeaveNotFoundException("Leave request not found.");
            }

            return l;
        } catch (LeaveNotFoundException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new LeaveException("Unable to fetch leave request.", ex);
        }
    }

    @Override
    public void updateLeave(LeaveRequest l)
            throws LeaveNotFoundException, LeaveException {
        try {
            validate(l);
            if (!dao.updateLeave(l)) {
                throw new LeaveNotFoundException(
                    "Leave not found or it is no longer pending."
                );
            }
        } catch (LeaveNotFoundException | LeaveException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new LeaveException("Unable to update leave.", ex);
        }
    }

    @Override
    public void deleteLeave(int id, int employeeId)
            throws LeaveNotFoundException, LeaveException {
        try {
            if (!dao.deleteLeave(id, employeeId)) {
                throw new LeaveNotFoundException(
                    "Leave not found or it is no longer pending."
                );
            }
        } catch (LeaveNotFoundException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new LeaveException("Unable to delete leave.", ex);
        }
    }

    @Override
    public void approveLeave(int id, String remarks) throws LeaveException {
        decide(id, "APPROVED", remarks);
    }

    @Override
    public void rejectLeave(int id, String remarks) throws LeaveException {
        decide(id, "REJECTED", remarks);
    }

    private void decide(int id, String status, String remarks)
            throws LeaveException {
        try {
            if (!dao.updateStatus(id, status, remarks == null ? "" : remarks)) {
                throw new LeaveException("Request not found or already processed.");
            }
        } catch (LeaveException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new LeaveException("Unable to update request status.", ex);
        }
    }

    @Override
    public int getTotalLeaves() throws LeaveException {
        try {
            return dao.getTotalLeaves();
        } catch (Exception ex) {
            throw new LeaveException("Unable to get total leaves.", ex);
        }
    }

    @Override
    public int getPendingLeaves() throws LeaveException {
        try {
            return dao.getPendingLeaves();
        } catch (Exception ex) {
            throw new LeaveException("Unable to get pending leaves.", ex);
        }
    }
}
