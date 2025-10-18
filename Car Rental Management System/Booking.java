public class Booking{
    private static int car_booking_id_= 0 ;
    final int car_booking_id;
    private String car_booking_date;
    private String booked_car_return_date;
    private String passenger_cin;
    private String car_plate;
    public Booking(String car_booking_date,String booked_car_return_date,String passenger_cin,String car_plate){
        car_booking_id_++;
        car_booking_id=car_booking_id_;
        this.car_booking_date=car_booking_date;
        this.booked_car_return_date=booked_car_return_date;
        this.passenger_cin=passenger_cin;
        this.car_plate=car_plate;
    }
    public int get_car_booking_id(){
        return car_booking_id;
    }
    public String get_car_booking_date(){
        return car_booking_date;
    }
    public String get_booked_car_return_date(){
        return booked_car_return_date;
    }
    public String get_passenger_cin(){
        return passenger_cin;
    }  
    public String get_car_plate(){
        return car_plate;
    }   
    public void set_car_booking_date(String car_booking_date){
        this.car_booking_date=car_booking_date;
    }
    public void set_booked_car_return_date(String booked_car_return_date){
        this.booked_car_return_date=booked_car_return_date;
    }    
    public void set_passenger_cin(String passenger_cin){
        this.passenger_cin=passenger_cin;
    }   
    public void set_car_plate(String car_plate){
        this.car_plate=car_plate;
    } 
    public String booking_information(){
        return "car booking id : "+get_car_booking_id()+" | car booking date : "+get_car_booking_date()+" | booked car return date : "+get_booked_car_return_date()+" | passenger cin : "+get_passenger_cin()+" | car id : "+get_car_plate();
    } 
}