public class Passenger{
    final String passenger_cin;
    private String passenger_name;
    private String passenger_contact;
    public Passenger(String passenger_cin,String passenger_name,String passenger_contact){
        this.passenger_cin=passenger_cin;
        this.passenger_name=passenger_name;
        this.passenger_contact=passenger_contact;
    }
    public String get_passenger_cin(){
        return passenger_cin;
    }
    public String get_passenger_name(){
        return passenger_name;
    }
    public String get_passenger_contact(){
        return passenger_contact;
    }
    public void set_paseenger_name(String passenger_name){
        this.passenger_name=passenger_name;
    }
    public void set_passenger_contact(String passenger_contact){
        this.passenger_contact=passenger_contact;
    }
    public String passenger_information(){
        return "passenger cin : "+get_passenger_cin()+" | passenger name : "+get_passenger_name()+" | passenger contact : "+get_passenger_contact();
    }
}