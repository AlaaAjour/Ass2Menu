package ass2menu;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class Ass2Menu extends Application {

    public static void main(String[] args) {
        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        TextArea ta = new TextArea();
        ComboBox<String> cb = new ComboBox<>();
        cb.getItems().addAll("10", "12", "14", "16", "18");
ComboBox<String> cb2 = new ComboBox<>();
cb2.getItems().addAll("red", "gold", "gray", "blue", "Orange");
        MenuBar mb = new MenuBar();
        Menu file = new Menu("_File");
        MenuItem open = new MenuItem("_Open");
        MenuItem close = new MenuItem("_Close");
        MenuItem exit = new MenuItem("E_xit");
        file.getItems().addAll(open, close, exit);
        open.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            File selectedFile = fileChooser.showOpenDialog(stage);
            try {
                Scanner scanner = new Scanner(selectedFile);
                while (scanner.hasNextLine()) {
                    ta.setText(scanner.useDelimiter("\\Z").next());
                    ta.setEditable(true);
                }
            } catch (FileNotFoundException ex) {
                ex.printStackTrace();
            }

        });
        close.setOnAction(e -> {
            ta.setEditable(false);
            ta.clear();
        });
        exit.setOnAction(e -> {
            stage.close();

        });

        Menu edit = new Menu("_Edit");
        MenuItem font = new MenuItem("_Font");
        MenuItem color = new MenuItem("Co_lor");
        font.setOnAction(e -> {
            Dialog<String> d = new Dialog<>();
            d.setTitle("Font Size");
            d.setHeaderText("Select the font size from the list");
            
            Button ok = new Button("ok");
            ok.setOnAction(eOk -> {
                String selected = cb.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    ta.setStyle("-fx-font-size: " + selected + "pt;");
                }
                d.getDialogPane().getScene().getWindow().hide();
            });
            Button cancel = new Button("cancel");
            cancel.setOnAction(eCancel -> {
                d.getDialogPane().getScene().getWindow().hide();
            });
            HBox hb1 = new HBox(10, ok, cancel);
            Label l = new Label("Avilable Font Size : ");
            HBox hb2 = new HBox(10, l, cb);
            VBox vb = new VBox(10, hb2, hb1);
            d.getDialogPane().setContent(vb);
            d.showAndWait();

        });
        
        
        color.setOnAction(e -> {
            Dialog<String> d = new Dialog<>();
            d.setTitle("Color Selection");
            d.setHeaderText("Select the font size from the list");
            
            Button ok = new Button("ok");
            ok.setOnAction(eOk -> {
                String selected = cb2.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    ta.setStyle("-fx-text-fill: " + selected +";");
                }
                d.getDialogPane().getScene().getWindow().hide();
            });
            Button cancel = new Button("cancel");
            cancel.setOnAction(eCancel -> {
                d.getDialogPane().getScene().getWindow().hide();
            });
            HBox hb1 = new HBox(10, ok, cancel);
            Label l = new Label("Avilable Color : ");
            HBox hb2 = new HBox(10, l, cb2);
            VBox vb = new VBox(10, hb2, hb1);
            d.getDialogPane().setContent(vb);
            d.showAndWait();

        });
        edit.getItems().addAll(font, color);
        mb.getMenus().addAll(file, edit);
        VBox vbox = new VBox(mb, ta);
        Scene s = new Scene(vbox, 400, 300);
        stage.setTitle("File View");
        stage.setScene(s);
        stage.show();

    }

}
