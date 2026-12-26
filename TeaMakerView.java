package MVC;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

import Decorator.BasicMessage;
import Decorator.HealthWarningDecorator;
import Decorator.MessageDisplay;
import Observer.Observer;
public class TeaMakerView extends JFrame implements Observer {
    private JTextField cupsField;
    private JButton btnFilled, btnStart, btnBoil, btnReset, btnTotalCups;
    private JLabel lblEmpty, lblIdle, lblTea, lblBoiling, lblDone;
    private JLabel lblMessage, lblDate, lblDay;

    public TeaMakerView() {

        setTitle("Tea Maker Application");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel(new GridLayout(2, 1));

        JPanel inputPanel = new JPanel(new FlowLayout());
        cupsField = new JTextField(10);
        btnFilled = new JButton("FILLED");
        inputPanel.add(new JLabel("Cups:"));
        inputPanel.add(cupsField);
        inputPanel.add(btnFilled);

        JPanel statesPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        lblEmpty = createStatusLabel("EMPTY");
        lblIdle = createStatusLabel("IDLE");
        lblTea = createStatusLabel("MAKING TEA");
        lblBoiling = createStatusLabel("BOILING WATER");
        lblDone = createStatusLabel("DONE");

        statesPanel.add(lblEmpty);
        statesPanel.add(lblIdle);
        statesPanel.add(lblTea);
        statesPanel.add(lblBoiling);
        statesPanel.add(lblDone);

        centerPanel.add(inputPanel);
        centerPanel.add(statesPanel);

        JPanel controlPanel = new JPanel(new FlowLayout());
        btnStart = new JButton("START");
        btnBoil = new JButton("BOIL WATER");
        btnTotalCups = new JButton("Total Cups");
        btnReset = new JButton("RESET");

        controlPanel.add(btnStart);
        controlPanel.add(btnBoil);
        controlPanel.add(btnTotalCups);
        controlPanel.add(btnReset);

        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        lblDay = new JLabel("Day: ");
        lblDate = new JLabel("Date: ");
        lblMessage = new JLabel("Message: ");

        infoPanel.add(lblDay);
        infoPanel.add(lblDate);
        infoPanel.add(lblMessage);

        add(centerPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        add(infoPanel, BorderLayout.NORTH);
    }

    private JLabel createStatusLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(Color.LIGHT_GRAY);
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        return label;
    }
    @Override
    public void update(TeaMakerModel model) {
        String stateName = model.getState().getStateName();
        updateStateIndicators(stateName);
        toggleButtons(stateName);
        MessageDisplay msg = new BasicMessage(
                LocalDate.now().getDayOfWeek().toString(),
                LocalDate.now().toString(),
                stateName
        );

        if (model.getDailyTotal() >= 10) {
            msg = new HealthWarningDecorator(msg);
        }

        lblMessage.setText(msg.getMessage());
        lblDay.setText("Day: " + LocalDate.now().getDayOfWeek().toString());
        lblDate.setText("Date: " + LocalDate.now().toString());


        if (!model.getLastWarning().isEmpty()) {
            JOptionPane.showMessageDialog(this, model.getLastWarning());
        }
    }

    private void updateStateIndicators(String activeState) {
        lblEmpty.setBackground(activeState.equals("EMPTY") ? Color.YELLOW : Color.LIGHT_GRAY);
        lblIdle.setBackground(activeState.equals("IDLE") ? Color.YELLOW : Color.LIGHT_GRAY);
        lblTea.setBackground(activeState.equals("MAKING TEA") ? Color.YELLOW : Color.LIGHT_GRAY);
        lblBoiling.setBackground(activeState.equals("BOILING WATER") ? Color.YELLOW : Color.LIGHT_GRAY);
        lblDone.setBackground(activeState.equals("DONE") ? Color.YELLOW : Color.LIGHT_GRAY);
    }

    private void toggleButtons(String state) {
        boolean isWorking = state.equals("MAKING TEA") || state.equals("BOILING WATER");
        boolean isDone = state.equals("DONE");

        btnFilled.setEnabled(!isWorking && !isDone);
        btnStart.setEnabled(!isWorking && !isDone);
        btnBoil.setEnabled(!isWorking && !isDone);
        btnReset.setEnabled(isDone);
    }

    public String getCupsInput() { return cupsField.getText(); }
    public void clearInput() { cupsField.setText(""); }
    public void showWarning(String msg) { JOptionPane.showMessageDialog(this, msg); }

    public void setFilledListener(java.awt.event.ActionListener al) { btnFilled.addActionListener(al); }
    public void setStartListener(java.awt.event.ActionListener al) { btnStart.addActionListener(al); }
    public void setBoilListener(java.awt.event.ActionListener al) { btnBoil.addActionListener(al); }
    public void setResetListener(java.awt.event.ActionListener al) { btnReset.addActionListener(al); }
    public void setTotalListener(java.awt.event.ActionListener al) { btnTotalCups.addActionListener(al); }
}