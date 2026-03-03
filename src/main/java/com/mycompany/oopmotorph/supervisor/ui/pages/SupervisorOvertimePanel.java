/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopmotorph.supervisor.ui.pages;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SupervisorOvertimePanel extends JPanel {
    public SupervisorOvertimePanel() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(20, 20, 20, 20));
        add(new JLabel("Overtime Approval", SwingConstants.CENTER), BorderLayout.CENTER);
    }
}