import java.util.Scanner;
public class User implements Arraylists{
    private String name;
    Scanner sc=new Scanner(System.in);
    Scanner scc=new Scanner(System.in);
    public User(String name ){
        this.name=name;
    }
    public User(){
        this.name=null;
    }
    public String get_name(){
        return name;
    }
    public void set_name(String name){
        this.name = name;
    }
    public void see_passenger_information(String cin){
        for(Passenger i : passenger_List){
            if( i.get_passenger_cin().equals(cin))
                System.out.println(i.passenger_information());
        }
    }
    public void see_car_information(String plate){
        for(Car i : car_List){
            if( i.get_car_plate().equals(plate))
                System.out.println(i.car_information());
        }
    }
    public void see_booking_information(int id){
        for(Booking i : booking_List){
            if( i.get_car_booking_id()==id)
                System.out.println(i.booking_information());
        }
    }
    public void modify_passenger_informations(String cin){
        for(Passenger i : passenger_List){
            if(i.get_passenger_cin().equals(cin)){
                int x;
                System.out.println("what do you want to update :\n1-change name\n2-change contact info\nchoose option :");
                do{
                    x=sc.nextInt();
                }while( x > 2 || x < 1);
                switch(x){
                    case 1 :
                        System.out.println("put the new passenger name :");
                        String new_name=scc.nextLine();
                        i.set_paseenger_name(new_name);
                        System.out.println("passenger name updated successfully !");
                        break;
                    case 2 :
                        System.out.println("put the new passenger contact info :");
                        String new_contact=scc.nextLine();
                        i.set_passenger_contact(new_contact);
                        System.out.println("passenger contact info updated successfully");
                        break;
                }
            }
        }
    }
    public void list_car_booking(){
        System.out.println("avialable cars for booking : ");
        for(Car i :car_List){
            if (i.get_car_availibility().equals("available")){
                System.out.println(i.car_information());
            }
        }
    }
}