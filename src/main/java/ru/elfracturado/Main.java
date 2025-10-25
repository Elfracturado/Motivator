package ru.elfracturado;

import com.google.inject.Guice;
import com.google.inject.Injector;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.stage.Stage;
import ru.elfracturado.application.AppModule;

import java.net.URL;

public class Main extends Application {

    public static Injector INJECTOR;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        INJECTOR = Guice.createInjector(new AppModule());

        URL url = getClass().getResource("/ru/elfracturado/view.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        Parent root = javafx.fxml.FXMLLoader.load(url);
        stage.setScene(new javafx.scene.Scene(root));
        stage.setTitle("Motivator");
        stage.show();
    }
}