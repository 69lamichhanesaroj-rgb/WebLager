module dk.easv.connor.weblagerscanningsoftware {
    requires javafx.controls;
    requires javafx.fxml;


    opens dk.easv.connor.weblagerscanningsoftware to javafx.fxml;
    exports dk.easv.connor.weblagerscanningsoftware;
}