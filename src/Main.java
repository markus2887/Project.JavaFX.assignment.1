import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javax.xml.soap.Text;
import java.util.concurrent.atomic.AtomicInteger;


public class Main extends Application {

    private boolean stopWatchOn = false;
    private Label labelFn = new Label("Förnamn:");
    private Label labelLn = new Label("Efternamn:");
    private Label labelPh = new Label("Telefonnummer:");
    private Label labelAd = new Label("Adress");
    private Label labelSaved = new Label();

    private final AtomicInteger counter = new AtomicInteger(0);
    private Label labelC = new Label("Stopwatch: 00:00:00");

    @Override
    public void start(Stage stage) {
        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");
        Button resetButton = new Button("Reset");
        startButton.setOnAction(e -> startCounting());
        stopButton.setOnAction(e -> stopCounting());
        resetButton.setOnAction(actionEvent -> resetCounting());
        Button btn1 = new Button("Spara medlem");

        GridPane.setColumnSpan(labelSaved, 2);
        GridPane root = new GridPane();
        root.setHgap(10);
        root.setVgap(10);
        root.setStyle("-fx-padding:30;");

        TextField textFn = new TextField();
        TextField textLn = new TextField();
        TextField textPh = new TextField();
        TextField textAd = new TextField();

        root.add(labelFn, 0, 0);
        root.add(textFn, 1, 0);
        root.add(labelLn, 0, 1);
        root.add(textLn, 1, 1);
        root.add(labelPh, 0, 2);
        root.add(textPh, 1, 2);
        root.add(labelAd, 0, 3);
        root.add(textAd, 1,3);
        root.add(btn1, 0,4);
        root.add(labelSaved, 0, 5);
        root.add(labelC, 0, 7);
        root.add(startButton, 0, 8);
        root.add(stopButton, 0, 9);
        root.add(resetButton, 0,10);


        btn1.setOnAction(e -> {
            String fName = textFn.getText();
            String lName = textLn.getText();
            String phone = textPh.getText();
            String address = textAd.getText();
            labelSaved.setText("Sparad: " + fName + ", " + lName + ", " + phone + ", " + address + ".");
        });

        Scene scene1 = new Scene(root, 700, 450);
        stage.setScene(scene1);

        stage.setTitle("Inlämningsuppgift 1 Markus E");
        stage.show();
    }

    private void stopCounting() {
        stopWatchOn = false;
    }

    private void startCounting() {
        if (stopWatchOn == false) {
            Thread t1 = new Thread(() -> {
                stopWatchOn = true;
                do {
                    int value = counter.incrementAndGet();
                    int hours = value / 3600;
                    int minutes = value % 3600 / 60;
                    int sec = value % 60;
                    String stopWatch = String.format("%02d:%02d:%02d\r", hours, minutes, sec);
                    Platform.runLater(() -> labelC.setText("Stopwatch: " + stopWatch));

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ignored) {
                    }
                }
                while (stopWatchOn == true);
            });
            t1.setDaemon(true);
            t1.start();
        }
    }

    private void resetCounting() {
        counter.set(0);
        stopWatchOn = false;
        labelC.setText("Stopwatch: 00:00:00");
    }

    public void counter() {
        try {
            boolean on = false;
do {
    int seconds = 0;
    int hours = seconds / 3600;
    int minutes = seconds % 3600 / 60;
    int sec = seconds % 60;
    labelC.setText("");
    System.out.printf("%02d:%02d:%02d\r", hours, minutes, sec);
    Thread.sleep(1000);
    seconds = seconds +1;
    }
    while (on == true);
        }
        catch (InterruptedException ignored) {}
}



    public static void main(String[] args) {
        launch(args);
    }
}