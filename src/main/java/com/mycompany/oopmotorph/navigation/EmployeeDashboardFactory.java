/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopmotorph.navigation;

/**
 *
 * @author Asus
 */
public class EmployeeDashboardFactory {
    
}
   /**
     * Creates Payslip panel for the given employee
     */
    public static JPanel createPayslipPanel(Employee employee) {
        EmployeePayslipPage payslipPage = new EmployeePayslipPage();
        // Future: Pass employee data to customize payslip
        return payslipPage;
    }

    /**
     * Creates Attendance monitoring panel
     */
    public static JPanel createAttendancePanel(Employee employee) {
        EmployeeAttendancePage attendancePage = new EmployeeAttendancePage();
        // Future: Load employee's actual attendance records
        return attendancePage;
    }

    /**
     * Creates Overtime Request form + history panel
     */
    public static JPanel createOvertimeRequestPanel(Employee employee) {
        EmployeeOvertimeRequestPage overtimePage = new EmployeeOvertimeRequestPage();
        // Future: Load employee's OT history and set defaults
        return overtimePage;
    }

    /**
     * Creates Leave Request form + history panel
     */
    public static JPanel createLeaveRequestPanel(Employee employee) {
        EmployeeLeaveRequestPage leavePage = new EmployeeLeaveRequestPage();
        // Future: Load employee's leave balance and history
        return leavePage;
    }

    /**
     * Creates Dispute/Complaint form + history panel
     */
    public static JPanel createDisputePanel(Employee employee) {
        // Note: You'll need to create EmployeeDisputePage.java with the code I gave
        JPanel disputePanel = new JPanel();
        disputePanel.add(new JLabel("EmployeeDisputePage - Create this next!"));
        disputePanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Dispute"));
        return disputePanel;
    }

    /**
     * Creates Payroll Report generation panel
     */
    public static JPanel createPayrollReportPanel(Employee employee) {
        // Reuse Payslip page for payroll report (common practice)
        // Or create EmployeePayrollReportPage.java later
        JPanel reportPanel = new JPanel(new java.awt.BorderLayout());
        reportPanel.add(new JLabel("Payroll Reports - Select period to generate"));
        reportPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Payroll Report"));
        
        // Quick dropdown + buttons for demo
        String[] periods = {"January 2026", "February 2026", "March 2026", "Q1 2026"};
        JComboBox<String> periodCombo = new JComboBox<>(periods);
        JButton generateBtn = new JButton("Generate Report");
        generateBtn.addActionListener(e -> 
            JOptionPane.showMessageDialog(reportPanel, "Generating " + periodCombo.getSelectedItem() + " report...")
        );
        
        reportPanel.add(periodCombo, java.awt.BorderLayout.NORTH);
        reportPanel.add(generateBtn, java.awt.BorderLayout.CENTER);
        return reportPanel;
    }

    /**
     * Get all available employee panels (for dynamic navigation)
     */
    public static JPanel[] getAllEmployeePanels(Employee employee) {
        return new JPanel[]{
            createPayslipPanel(employee),
            createAttendancePanel(employee),
            createOvertimeRequestPanel(employee),
            createLeaveRequestPanel(employee),
            createDisputePanel(employee),
            createPayrollReportPanel(employee)
        };
    }
}
