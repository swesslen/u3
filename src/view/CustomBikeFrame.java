package view;

import Model.EngineSize;
import controller.Controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomBikeFrame extends JFrame implements ActionListener {
    private JPanel mainPanel;

    private Controller controller;
    private JComboBox<String> engineSizeBox;
    private JComboBox<String> typeBox;
    private JComboBox<String> primaryColourBox;
    private JComboBox<String> secondaryColourBox;
    private JButton saveButton;

    public CustomBikeFrame(Controller controller) {
        mainPanel = new JPanel(new GridLayout(5, 2));
        setSize(600, 400);
        this.setContentPane(mainPanel);
        this.setTitle("Customize your own bike!");
        this.setVisible(true);
        this.setResizable(false);
        this.controller = controller;
        setupPanel();
    }

    public void setupPanel() {

        engineSizeBox = new JComboBox<>(controller.getEngineSizes());
        typeBox = new JComboBox<>(controller.getMcType());
        primaryColourBox = new JComboBox<>(controller.getColour());
        secondaryColourBox = new JComboBox<>(controller.getColour());
        saveButton = new JButton("Save Motorcycle");
        mainPanel.add(new JLabel("Engine Size:"));
        mainPanel.add(engineSizeBox);
        mainPanel.add(new JLabel("Motorcycle Type:"));
        mainPanel.add(typeBox);
        mainPanel.add(new JLabel("Primary Colour:"));
        mainPanel.add(primaryColourBox);
        mainPanel.add(new JLabel("Secondary Colour:"));
        mainPanel.add(secondaryColourBox);
        mainPanel.add(new JLabel(""));
        mainPanel.add(saveButton);
        saveButton.addActionListener(this);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        /*
           TODO: Skapa ny motorcykel här och spara den.
            */
        if(e.getSource() == saveButton){
            String engineSize = (String) engineSizeBox.getSelectedItem();
            String type = (String) typeBox.getSelectedItem();
            String primaryColour = (String) primaryColourBox.getSelectedItem();
            String secondaryColour = (String) secondaryColourBox.getSelectedItem();
            controller.createMotorcycle(engineSize, type, primaryColour, secondaryColour);
        }
    }
}
