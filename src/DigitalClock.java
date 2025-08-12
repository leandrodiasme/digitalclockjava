import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock extends Application{

    final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Override
    public void start(Stage stage) throws Exception {
        Label labelTime = new Label();
        labelTime.setStyle("-fx-text-fill: green; -fx-font-size: 30pt");
        
        // Creation of refresh keyframe
        KeyFrame refreshKeyframe = new KeyFrame(Duration.ZERO, e->{
            labelTime.setText(LocalDateTime.now().format(formatter));
        });


        // Creation of update keyframe
        KeyFrame updateKeyFrame = new KeyFrame(Duration.seconds(1));

        Timeline clock = new Timeline();
        clock.getKeyFrames().addAll(refreshKeyframe, updateKeyFrame);

        clock.setCycleCount(Animation.INDEFINITE);
        clock.play();

        VBox vboxLayout = new VBox(labelTime);
        vboxLayout.setAlignment(Pos.CENTER);
        vboxLayout.setStyle("-fx-background-color: black;");

        Scene scene = new Scene(vboxLayout, 250, 100);
        stage.setTitle("Digital Clock");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
