public class Admin extends User{
    private String password;
    public Admin(String name,String password){
        super(name);
        this.password=password;
    }
    public void change_password(){
        System.out.println("put the old password");
        String old_password=scc.nextLine();
        if(old_password.equals(password)){
            System.out.println("put the new password : ");
            String new_password=scc.nextLine();
            this.password=new_password;
            System.out.println("password changed successfully");
            }
        else
            System.out.println("you putted a wrong old password !");
        }
    public String get_password(){
        return password;
    }
    public void login(){
        System.out.println("logged in successfully !");
    }    
    public void logout(){
        System.out.println("logged out successfully !");
    }
    public void add_passenger(Passenger p){
        passenger_List.add(p);
    }
    public void add_car(Car c){
        car_List.add(c);
    }
    public void add_car_booking(Booking b){
        booking_List.add(b);
    }
    public void delete_passenger(String cin){
        int cmpt=0;
        for(Passenger i : passenger_List){
            if(!i.get_passenger_cin().equals(cin))
                cmpt++;
        }
        passenger_List.remove(cmpt);
    }
    public void delete_car(String plate){
        int cmpt=0;
        for(Car i : car_List){
            if(!i.get_car_plate().equals(plate))
                cmpt++;
        }
        car_List.remove(cmpt);
    }
    public void delete_booking(int id){
        int cmpt=0;
        for(Booking i : booking_List){
            if(i.get_car_booking_id()!=id)
                cmpt++;
        }
        booking_List.remove(cmpt);
    }
}