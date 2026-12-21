package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.application.Platform;

public class CarController implements CarListener {

    private ObservableList<Car> cars = FXCollections.observableArrayList();
    private Car car;

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    //region Lewa kolumna

        //region Samochód
        @FXML private TextField modelNameId;
        @FXML private TextField registrationNumberId;
        @FXML private TextField weightId;
        @FXML private TextField speedId;

        @FXML private Button turnOnButton;
        @FXML private Button turnOffButton;

        @FXML
        private void onTurnOnButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Włącz");
            car.turnOn();
        }

        @FXML
        private void onTurnOffButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Wyłącz");
            car.turnOff();
        }
        //endregion Samochód

        //region Skrzynia biegów
        @FXML private TextField gearBoxId;
        @FXML private TextField gearBoxPriceId;
        @FXML private TextField gearBoxWeightId;
        @FXML private TextField gearBoxGearId;
        @FXML private Button upShiftButton;
        @FXML private Button downShiftButton;

        @FXML
        private void onUpShiftButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Zwiększ bieg");
            try{
                car.upShift();
            } catch (Exception e){
                showError(e.getMessage());
            }
        }

        @FXML
        private void onDownShiftButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Zmniejsz bieg");
            try{
                car.downShift();
            } catch (Exception e){
                showError(e.getMessage());
            }
        }
        //endregion Skrzynia biegów

        //region Silnik
        @FXML private TextField engineId;
        @FXML private TextField enginePriceId;
        @FXML private TextField engineWeightId;
        @FXML private TextField engineRevsId;
        @FXML private Button increaseRevsButton;
        @FXML private Button decreaseRevsButton;

        @FXML
        private void onIncreaseRevsButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Dodaj gazu");
            car.increaceRevs();
        }

        @FXML
        private void onDecreaseRevsButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Ujmij gazu");
            car.decreaseRevs();
        }
        //endregion Silnik

        //region Sprzęgło
        @FXML private TextField clutchId;
        @FXML private TextField clutchPriceId;
        @FXML private TextField clutchWeightId;
        @FXML private TextField clutchIsPressedId;
        @FXML private Button clutchPressButton;
        @FXML private Button clutchReleaseButton;

        @FXML
        private void onClutchPressButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Naciśnij sprzęgło");
            car.pressClutch();
        }

        @FXML
        private void onClutchReleaseButton(ActionEvent actionEvent) {
            System.out.println("Kliknięto Zwolnij sprzęgło");
            car.releaseClutch();
        }
        //endregion Sprzęgło

    //endregion Lewa kolumna

    //region Prawa kolumna
        @FXML private ComboBox<Car> carSelectorId;
        @FXML private Button addCarButtonId;
        @FXML private Button removeCarButtonId;

        @FXML private Pane mapPaneId;
        @FXML private ImageView carImageView;
        @FXML private Image carImageId;
        @FXML private Label carLabelId;

        @FXML
        private void onAddCarButtonId(ActionEvent actionEvent) {
        }

        @FXML
        private void onRemoveCarButtonId(ActionEvent actionEvent) {
            if(cars.size() > 1){
                Car carToRemove = carSelectorId.getValue();
                int selectedIndex = carSelectorId.getSelectionModel().getSelectedIndex();
                int nextIndex;
                if(selectedIndex == 0){
                    nextIndex = 1;
                }else{
                    nextIndex = 0;
                }
                carSelectorId.getSelectionModel().select(nextIndex);
                cars.remove(carToRemove);
            }
        }
    //endregion Prawa kolumna

// region refresh wszyskiego
    private void refresh(){
        carImageView.setTranslateX(car.getCarPosition().getX());
        carImageView.setTranslateY(car.getCarPosition().getY());

        // region refresh samochod
        modelNameId.setText(car.getModel());
        registrationNumberId.setText(car.getRegistrationNumber());
        weightId.setText(String.valueOf(car.getWeight()));
        speedId.setText(String.valueOf(car.getSpeed()));
        //endregion refresh samochod

        // region refresh skrzynia biegow
        gearBoxId.setText(car.getGearBox().getName());
        gearBoxPriceId.setText(String.valueOf(car.getGearBox().getPrice()));
        gearBoxWeightId.setText(String.valueOf(car.getGearBox().getWeight()));
        gearBoxGearId.setText(String.valueOf(car.getGearBox().getCurrentGear()));
        //endregion refresh skrzynia biegow

        // region refresh silnik
        engineId.setText(car.getEngine().getName());
        enginePriceId.setText(String.valueOf(car.getEngine().getPrice()));
        engineWeightId.setText(String.valueOf(car.getEngine().getWeight()));
        engineRevsId.setText(String.valueOf(car.getEngine().getRevs()));
        //endregion refresh silnik

        // region refresh sprzeglo
        clutchId.setText(car.getClutch().getName());
        clutchPriceId.setText(String.valueOf(car.getClutch().getPrice()));
        clutchWeightId.setText(String.valueOf(car.getClutch().getWeight()));

        boolean stanSprzegla = car.getClutch().getClutchState();
        if  (stanSprzegla) {
            clutchIsPressedId.setText("Wcisniete");
        } else{
            clutchIsPressedId.setText("Nie wcisniety");
        }
        //endregion refresh sprzeglo

    }
// endregion refresh

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void createCars() {
        Clutch fiatClutch = new Clutch();
        cars.add(new Car(
                "Fiat", "KR 12345",
                new Engine(5000),
                new GearBox(0, fiatClutch),
                new Position(0, 0),
                500
        ));

        Clutch audiClutch = new Clutch();
        cars.add(new Car(
                "Audi", "KR 67890",
                new Engine(7000),
                new GearBox(0, audiClutch),
                new Position(100, 50),
                1400
        ));
    }

    private void setActiveCar(Car newCar){
            if( car != null){
                car.removeListener(this);
            }

            car = newCar;
            if( car != null){
                car.addListener(this);
            }
            refresh();
    }


    @FXML
    public void initialize() {
        createCars();
        carSelectorId.setItems(cars);
        carSelectorId.getSelectionModel().selectFirst();
        setActiveCar(carSelectorId.getValue());

        carSelectorId.setOnAction(event -> {
            setActiveCar(carSelectorId.getValue());
        });

        mapPaneId.setOnMouseClicked(event -> {
            Position target = new Position(event.getX(), event.getY());
            car.driveTo(target);
        });

        refresh();

    }

}
