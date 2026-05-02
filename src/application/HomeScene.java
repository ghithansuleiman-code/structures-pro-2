package application;

import java.io.File;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class HomeScene {

	private Scene scene;
	private StackPane content;

	public HomeScene(Stage window) {

		content = new StackPane();
		content.setAlignment(Pos.CENTER);

		Label title = new Label("Medical Patient Monitoring System");
		title.setFont(new Font(28));
		title.setWrapText(true);

		content.getChildren().add(title);

		
	}

	public Scene getScene() {
		return scene;
	}

	public StackPane getContent() {
		return content;
	}

	public void setContent(StackPane content) {
		this.content = content;
	}

	public void setScene(Scene scene) {
		this.scene = scene;
	}
	
}
