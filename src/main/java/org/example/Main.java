package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.*;
import java.util.Locale; //para los países
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;



public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
      primaryStage.setTitle("Lista países");
      ComboBox<String> comboBoxPaises = new ComboBox<>();

        List<String> nombresPaises = Arrays.stream(Locale.getISOCountries()) //Obtener el código de los países
                .map(codigo -> new Locale("", codigo).getDisplayCountry(new Locale("es", "ES"))) //Que muestre (display) que país son en español (ES)
                .sorted() //Ordenar alfabéticamente
                .collect(Collectors.toList()); //Pasar el "stream" de datos a list

      comboBoxPaises.getItems().addAll(nombresPaises);
      Button botonAceptar = new Button("Mostrar país");
      Label pais = new Label();
      botonAceptar.setOnAction(e -> {
          String paisSeleccionado = comboBoxPaises.getValue();
          if (paisSeleccionado != null) {
              pais.setText("País seleccionado --> "+paisSeleccionado);
          } else {
              Alert alert = new Alert(Alert.AlertType.WARNING); //Lanzar el error si no se ha escogido ninguna opción
              alert.setTitle("ERROR");
              alert.setHeaderText(null);
              alert.setContentText("Por favor, selecciona un país");
              alert.showAndWait();
          }
      });
      VBox contenedor = new VBox(10);
      contenedor.getChildren().addAll(comboBoxPaises, botonAceptar, pais);
      Scene scene = new Scene(contenedor, 300, 300);
      primaryStage.setScene(scene);
      primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
