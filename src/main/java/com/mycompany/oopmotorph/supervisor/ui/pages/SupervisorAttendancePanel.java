/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopmotorph.supervisor.ui.pages;

import com.mycompany.oopmotorph.attendance.model.AttendanceRecord;
import com.mycompany.oopmotorph.attendance.model.AttendanceStatus;
import com.mycompany.oopmotorph.attendance.repository.AttendanceCsvRepository;
import com.mycompany.oopmotorph.attendance.service.AttendanceService;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SupervisorAttendancePanel extends JPanel {

    private AttendanceService attendanceService;

    private final DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("M/d/yyyy");

    private final JTextField txtSearch = new JTextField(20);
    private final JDateChooser dateChooser = new JDateChooser();
    private final JComboBox<String> cmbStatus =
            new JComboBox<>(new String[]{"All", "Present", "Late", "Absent"});
    private final JButton btnRefresh = new JButton("Refresh");

    private final JTable tblAttendance = new JTable();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[][]{},
            new String[]{
                    "Employee #", "Employee Name", "Date", "Department/Position",
                    "Time In", "Time Out", "Total Hours", "Status", "Remarks"
            }
    ) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    public SupervisorAttendancePanel() {
        setLayout(new BorderLayout(10, 10));

        dateChooser.setDateFormatString("M/d/yyyy");

        // Build service initially
        rebuildService();

        // Filter Panel
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filters.add(new JLabel("Search:"));
        filters.add(txtSearch);

        filters.add(new JLabel("Date:"));
        filters.add(dateChooser);

        filters.add(new JLabel("Status:"));
        filters.add(cmbStatus);

        filters.add(btnRefresh);

        add(filters, BorderLayout.NORTH);

        // Table
        tblAttendance.setModel(tableModel);
        add(new JScrollPane(tblAttendance), BorderLayout.CENTER);

        // Events
        btnRefresh.addActionListener(e -> {
            rebuildService();   // 🔥 Always reload CSV
            loadTable();
        });

        txtSearch.addActionListener(e -> loadTable());
        cmbStatus.addActionListener(e -> loadTable());
        dateChooser.getDateEditor().addPropertyChangeListener("date", evt -> loadTable());

        loadTable();
    }

    private void rebuildService() {
        attendanceService = new AttendanceService(
        new AttendanceCsvRepository(Paths.get("Data/Attendance.csv"))
);
    }

    private void loadTable() {
        String search = txtSearch.getText();

        LocalDate date = null;
        if (dateChooser.getDate() != null) {
            date = dateChooser.getDate().toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
        }

        AttendanceStatus status =
                parseStatusOrNull((String) cmbStatus.getSelectedItem());

        List<AttendanceRecord> rows =
                attendanceService.getAttendance(search, date, status);

        tableModel.setRowCount(0);

        for (AttendanceRecord r : rows) {
            tableModel.addRow(new Object[]{
                    r.getEmployeeId(),
                    r.getEmployeeName(),
                    r.getDate() == null ? "" : r.getDate().format(dateFmt),
                    r.getPosition(),
                    r.getTimeIn() == null ? "" : r.getTimeIn().toString(),
                    r.getTimeOut() == null ? "" : r.getTimeOut().toString(),
                    String.format("%.2f", r.getTotalHours()),
                    r.getStatus().name(),
                    r.getRemarks()
            });
        }
    }

    private AttendanceStatus parseStatusOrNull(String s) {
        if (s == null) return null;
        switch (s) {
            case "Present": return AttendanceStatus.PRESENT;
            case "Late": return AttendanceStatus.LATE;
            case "Absent": return AttendanceStatus.ABSENT;
            default: return null;
        }
    }
}