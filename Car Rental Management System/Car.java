public class Car{
    final String car_plate;
    private String car_model;
    private boolean car_availibility;
    public Car(String car_plate,String car_model,boolean car_availibility){
        this.car_plate=car_plate;
        this.car_model=car_model;
        this.car_availibility=car_availibility;
    }
    public String get_car_plate(){
        return car_plate;
    }
    public String get_car_model(){
        return car_model;
    }
    public String get_car_availibility(){
        if (car_availibility)
            return "available";
        else
            return "not available";
    }
    public void set_car_model(String car_model){
        this.car_model=car_model;
    }
    public void set_car_availibility(boolean car_availibility){
        this.car_availibility=car_availibility;
    }
    public String car_information(){
        return "car id : "+get_car_plate()+" | car model : "+get_car_model()+" | car availibility : "+get_car_availibility();
    }
}