package edu.ijse.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientController {

    @FXML
    private TextField amountTxt;

    @FXML
    private TextArea areaTxt;

    @FXML
    private Label currentBidTxt;

    @FXML
    private Button disconnectBtn;

    @FXML
    private Label itemNameTxt;

    @FXML
    private Button paceBidBtn;

    @FXML
    private Label usernameTxt;

    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;

    @FXML
    void initialize(){
        try {
            Socket socket = new Socket("127.0.0.1",6000);
            dataInputStream = new DataInputStream(socket.getInputStream());

            while (true) {
                String message = dataInputStream.readUTF();
                areaTxt.appendText(message);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void navigateBidding(ActionEvent event) {

        double amount = Double.parseDouble(areaTxt.getText());
        double highestBid = 0.0;

        try {
            if (amount > highestBid){
                dataOutputStream.writeUTF(String.valueOf(amount));
                dataOutputStream.flush();
            } else {
                new Alert(Alert.AlertType.INFORMATION,"You are not a Winner").show();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void navigateDisconnect(ActionEvent event) {

    }

}
