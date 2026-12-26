package MVC;

import Observer.Subject;
import StatePat.EmptyState;
import StatePat.State;
import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TeaMakerModel extends Subject {
    private State currentState;
    private int cups;
    private Timer timer;
    private String lastWarning = "";

    public TeaMakerModel() {
        this.currentState = new EmptyState();
    }

    public void setState(State state) {
        this.currentState = state;
        notifyObservers(this);
    }

    public State getState() {
        return currentState;
    }

    public void setCups(int cups) {
        this.cups = cups;
    }

    public void fill(int cups) {
        currentState.fill(this, cups);
    }

    public void start() {
        currentState.start(this);
    }

    public void boil() {
        currentState.boil(this);
    }

    public void reset() {
        currentState.reset(this);
    }

    public void startTimer(int delay) {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
        timer = new Timer(delay, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentState.timeout(TeaMakerModel.this);
                timer.stop();
            }
        });
        timer.start();
    }

    public void saveToDatabase() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO consumption_log (cups, log_date) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, this.cups);
            pstmt.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getMonthlyTotal() {
        int total = 0;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT SUM(cups) FROM consumption_log WHERE MONTH(log_date) = MONTH(CURRENT_DATE()) AND YEAR(log_date) = YEAR(CURRENT_DATE())";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int getDailyTotal() {
        int total = 0;
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT SUM(cups) FROM consumption_log WHERE log_date = CURRENT_DATE()";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public void updateViewMessage(String message) {
        this.lastWarning = message;
        notifyObservers(this);
        this.lastWarning = "";
    }

    public String getLastWarning() {
        return lastWarning;
    }
}