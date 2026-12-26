package MVC;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TeaMakerController {
    private TeaMakerModel model;
    private TeaMakerView view;

    public TeaMakerController(TeaMakerModel model, TeaMakerView view) {
        this.model = model;
        this.view = view;

        view.setFilledListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String input = view.getCupsInput();
                    if (input != null && !input.trim().isEmpty()) {
                        int cups = Integer.parseInt(input);
                        model.fill(cups);
                    } else {
                        view.showWarning("Please enter a valid number of cups.");
                    }
                } catch (NumberFormatException ex) {
                    view.showWarning("Please enter a valid number (integer) for cups.");
                }
            }
        });

        view.setStartListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.start();
            }
        });

        view.setBoilListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.boil();
            }
        });

        view.setResetListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.reset();
                view.clearInput();
            }
        });

        view.setTotalListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int total = model.getMonthlyTotal();
                view.showWarning("Total cups consumed this month: " + total);
            }
        });
    }
}