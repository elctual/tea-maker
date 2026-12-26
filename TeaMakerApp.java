import MVC.TeaMakerModel;
import MVC.TeaMakerView;
import StatePat.EmptyState;
import MVC.TeaMakerController;
import javax.swing.SwingUtilities;

public class TeaMakerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                TeaMakerModel model = new TeaMakerModel();
                TeaMakerView view = new TeaMakerView();
                model.attach(view);
                new TeaMakerController(model, view);
                model.setState(new EmptyState());
                view.setVisible(true);
            }
        });
    }
}
