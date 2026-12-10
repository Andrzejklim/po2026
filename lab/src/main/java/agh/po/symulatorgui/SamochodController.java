package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;


public class SamochodController {
    //region Lewa kolumna

        //region Samochód
        @FXML private TextField modelNameId;
        @FXML private TextField registrationNumberId;
        @FXML private TextField weightId;
        @FXML private TextField speedId;
        @FXML private Button turnOnButton;
        @FXML private Button turnOffButton;
        //endregion Samochód

        //region Skrzynia biegów
        @FXML private TextField gearBoxId;
        @FXML private TextField gearBoxPriceId;
        @FXML private TextField gearBoxWeightId;
        @FXML private TextField gearBoxGearId;
        @FXML private Button upShiftButton;
        @FXML private Button downShiftButton;
        //endregion Skrzynia biegów


        //region Silnik
        @FXML private TextField engineId;
        @FXML private TextField enginePriceId;
        @FXML private TextField engineWeightId;
        @FXML private TextField engineRevsId;
        @FXML private Button increaseRevsButton;
        @FXML private Button decreaseRevsButton;
        //endregion Silnik

        //region Sprzęgło
        @FXML private TextField clutchId;
        @FXML private TextField clutchPriceId;
        @FXML private TextField clutchWeightId;
        @FXML private TextField clutchIsPressedId;
        @FXML private Button clutchPressButton;
        @FXML private Button clutchReleaseButton;
        //endregion Sprzęgło

    //endregion Lewa kolumna

    //region Prawa kolumna
        @FXML private ComboBox carSelectorId;
        @FXML private Button addCarButtonId;
        @FXML private Button removeCarButtonId;

        @FXML private Pane mapPaneId;
        @FXML private ImageView carImageView;
        @FXML private Image carImageId;
        @FXML private Label carLabelId;
    //endregion Prawa kolumna
    
    //region obiektSamochodu
    private String model = "Fiat";
    private String registrationNumber = "KR 12345";
    private Engine engine =  new Engine(5000);
    private Clutch clutch =  new Clutch();
    private GearBox gearBox =  new GearBox(0, clutch);
    private Position position = new Position(0,0);

    private Car car = new Car(
            model,
            registrationNumber,
            engine,
            gearBox,
            position
    );
    //endregion obiektsamochodu
    
    public void onTurnOnButton(ActionEvent actionEvent) {
    }

    public void onTurnOffButton(ActionEvent actionEvent) {
    }


    public void onUpShiftButton(ActionEvent actionEvent) {
    }

    public void onDownShiftButton(ActionEvent actionEvent) {
    }

    public void onIncreaseRevsButton(ActionEvent actionEvent) {
    }

    public void onDecreaseRevsButton(ActionEvent actionEvent) {
    }
}
