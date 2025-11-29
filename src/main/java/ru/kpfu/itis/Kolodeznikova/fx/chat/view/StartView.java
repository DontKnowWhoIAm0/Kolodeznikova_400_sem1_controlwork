package ru.kpfu.itis.Kolodeznikova.fx.chat.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

public class StartView extends BaseView {

    private StackPane root;
    private Button start;

    @Override
    public Parent getView() {
        if (root == null) {
            createView();
        }
        return root;
    }

    private void createView() {
        root = new StackPane();
        start = new Button("Start");

        start.setOnAction(event -> {
            getChatApplication().setView(
                    getChatApplication().getChatView()
            );
        });

        root.getChildren().add(start);
    }

}
