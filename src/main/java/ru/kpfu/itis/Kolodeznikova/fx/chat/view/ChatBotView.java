package ru.kpfu.itis.Kolodeznikova.fx.chat.view;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import ru.kpfu.itis.Kolodeznikova.fx.chat.service.ChatService;

public class ChatBotView extends BaseView {

    private AnchorPane root;
    private TextArea conversation;
    private TextField input;

    private Button listBtn;
    private Button weatherBtn;
    private Button exchangeBtn;
    private Button quitBtn;

    private ChatService botService = new ChatService();

    @Override
    public Parent getView() {
        if (root == null) {
            createView();
        }
        return root;
    }

    private void createView() {
        root = new AnchorPane();

        conversation = new TextArea();
        conversation.setEditable(false);
        conversation.setWrapText(true);

        input = new TextField();

        HBox buttons = new HBox(10);
        listBtn = new Button("List");
        weatherBtn = new Button("Weather");
        exchangeBtn = new Button("Exchange");
        quitBtn = new Button("Quit");
        buttons.getChildren().addAll(listBtn, weatherBtn, exchangeBtn, quitBtn);

        AnchorPane.setTopAnchor(conversation, 10.0);
        AnchorPane.setLeftAnchor(conversation, 10.0);
        AnchorPane.setRightAnchor(conversation, 10.0);
        AnchorPane.setBottomAnchor(conversation, 100.0);

        AnchorPane.setLeftAnchor(input, 10.0);
        AnchorPane.setRightAnchor(input, 10.0);
        AnchorPane.setBottomAnchor(input, 50.0);

        AnchorPane.setLeftAnchor(buttons, 10.0);
        AnchorPane.setBottomAnchor(buttons, 10.0);

        input.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                handleCommand(input.getText());
                input.clear();
            }
        });

        listBtn.setOnAction(e -> handleCommand("/list"));
        weatherBtn.setOnAction(e -> handleCommand("/weather"));
        exchangeBtn.setOnAction(e -> handleCommand("/exchange"));
        quitBtn.setOnAction(e -> handleCommand("/quit"));

        root.getChildren().addAll(conversation, input, buttons);
    }

    private void handleCommand(String text) {
        conversation.appendText("You: " + text + "\n");

        if (botService.waitingForCity) {
            new Thread(() -> {
                String response = botService.process(text);
                Platform.runLater(() -> {
                    conversation.appendText("Bot: " + response + "\n");
                });
            }).start();
            return;
        }

        String response = botService.process(text);
        if (response.equals("QUIT")) {
            conversation.clear();
            getChatApplication().setView(
                    getChatApplication().getStartView()
            );
            return;
        }

        conversation.appendText("Bot: " + response + "\n");
    }

}
