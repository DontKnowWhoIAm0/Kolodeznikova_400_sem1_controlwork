package ru.kpfu.itis.Kolodeznikova.fx.chat;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import ru.kpfu.itis.Kolodeznikova.fx.chat.view.*;

public class ChatApplication extends Application {

    private BorderPane root;
    private StartView startView;
    private ChatBotView chatBotView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Chat");
        stage.setOnCloseRequest(event -> System.exit(0));

        BaseView.setChatApplication(this);

        root = new BorderPane();
        startView = new StartView();
        chatBotView = new ChatBotView();

        Scene scene = new Scene(root, 500, 500);
        stage.setScene(scene);
        stage.show();

        setView(startView);
    }

    public void setView(BaseView view) {
        root.setCenter(view.getView());
    }

    public ChatBotView getChatView() {
        return chatBotView;
    }

    public StartView getStartView() {
        return startView;
    }

}
