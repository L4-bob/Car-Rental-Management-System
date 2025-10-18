import java.util.ArrayList;
import java.util.Scanner;
public class Test{
    public static void main(String[] args) {
        ArrayList <Admin> admin_list =new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        Scanner scc=new Scanner(System.in);
        int option;
        do { 
            System.out.println("1-create an admin account.\n2-login as a guest.\n3-login admin account.\n4-exit");
            System.out.println("put a valid option choose from 1 to 4 :");
            option=sc.nextInt();
            switch(option){
                case 1 :
                    System.out.println("create an username : ");
                    String admin_name =scc.nextLine();
                    boolean test = false;
                    for(Admin i : admin_list){
                        if(i.get_name().equals(admin_name))
                            test=true;
                    }
                    if(test){
                        System.out.println("can't create account : this username does exist !");
                        break;
                    }
                    else{
                        System.out.println("create a password ! ");
                        String password = scc.nextLine();
                        Admin admin=new Admin(admin_name, password);
                        System.out.println("created successfully !");
                        admin_list.add(admin);
                        break;
                    }
                case 2 :
                    User user = new User();
                    int opt;
                    do{
                    System.out.println("\nhere what you can do as a guest : \n\n1-view passenger informations.\n2-view car informations\n3-view car booking informations.\n4-modify a passenger information.\n5-list available cars for booking.\n6-logout.");
                    System.out.println("put a valid option : ");
                    opt=sc.nextInt();
                    switch(opt){
                        case 1 :
                            System.out.println("enter passenger cin to see his informations : ");
                            String cin=scc.nextLine();
                            boolean test1=false;
                            for(Passenger i : User.passenger_List){
                                if(i.get_passenger_cin().equals(cin))
                                    test1=true;
                            }
                            if(!test1){
                                System.out.println("there is no passenger with this cin !");
                                break;
                            }
                            else
                                user.see_passenger_information(cin);
                            break;
                        case 2 :
                            System.out.println("enter car plate to see its informations : ");
                            String plate_car=scc.nextLine();
                            boolean test2=false;
                            for(Car i : User.car_List){
                                if(i.get_car_plate().equals(plate_car))
                                    test2=true;
                            }
                            if(!test2){
                                System.out.println("there is no car with this plate !");
                                break;
                            }
                            else
                                user.see_car_information(plate_car);    
                            break;
                        case 3 :
                            System.out.println("enter booking id to see informations :");
                            int id_booking=sc.nextInt();
                            boolean test3=false;
                            for(Booking i : User.booking_List){
                                if(i.get_car_booking_id()==id_booking)
                                    test3=true;
                            }
                            if(!test3){
                                System.out.println("there is no car booking with this id !");
                            }
                            else
                                user.see_booking_information(id_booking);
                            break;
                        case 4 :
                            System.out.println("enter passenger cin to update informations : ");
                            String cinn=scc.nextLine();
                            boolean test4=false;
                            for(Passenger i : User.passenger_List){
                                if(i.get_passenger_cin().equals(cinn))
                                    test4=true;
                            }
                            if(!test4) {
                                System.out.println("there is no passenger with this cin !");
                                break;
                            }
                            else
                                user.modify_passenger_informations(cinn);
                            break;
                        case 5 :
                            user.list_car_booking();
                            break;
                        case 6 :
                            System.out.println("logged out !");
                            break;
                        }
                        }while (opt < 1 || opt > 6 || opt != 6 ) ;   
                    break;
                case 3 :
                    Admin adm=null;
                    System.out.println("put the username : ");
                    String login_name=scc.nextLine();
                    System.out.println("put your password : ");
                    String login_password=scc.nextLine();
                    for(Admin i : admin_list){
                        if(i.get_name().equals(login_name) && i.get_password().equals(login_password))
                            adm=i;
                    }
                    if(adm==null){
                        System.out.println("there is no account with those informations ! ");
                        break;
                    }
                    else
                        adm.login();
                    int option1;
                    do{
                        System.out.println("\nhere what you can do as an admin:\n\n1-logout\n2-add a passenger\n3-add a car\n4-add car booking\n5-view passenger information\n6-view car information\n7-view car booking information\n8-delete a passenger\n9-delete a car\n10-delete car booking");
                        do{ 
                            System.out.println("put a valid option : ");
                            option1=sc.nextInt();
                        } while(option1 < 1 || option1 > 10);
                        switch(option1){
                            case 1 :
                                adm.logout();
                                break;
                            case 2 :
                                String passenger_cin;
                                do{
                                System.out.println("put the passenger cin (8 numbers): ");
                                passenger_cin=scc.nextLine();
                                }while( passenger_cin.length()!=8 || !passenger_cin.matches("[0-9]+"));
                                boolean test_pass=false;
                                for(Passenger i : Admin.passenger_List){
                                    if(i.get_passenger_cin().equals(passenger_cin))
                                        test_pass=true;
                                }
                                if(test_pass){
                                    System.out.println("this passenger cin is already used !");
                                    break;
                                }
                                System.out.println("put the passenger name : ");
                                String passenger_name=scc.nextLine();
                                System.out.println("put the passenger contact info : ");
                                String passenger_contact=scc.nextLine();
                                Passenger p=new Passenger(passenger_cin,passenger_name, passenger_contact);
                                adm.add_passenger(p);
                                System.out.println("passenger added successfully");
                                break;
                            case 3 :
                                String car_plate;
                                do{
                                System.out.println("put the car plate (in the format ###TUN####) : ");
                                car_plate=scc.nextLine();
                                }while (!car_plate.matches("\\d{3}TUN\\d{4}"));
                                boolean test_car=false;
                                for(Car i : Admin.car_List){
                                    if(i.get_car_plate().equals(car_plate))
                                        test_car=true;
                                }
                                if(test_car){
                                    System.out.println("this car plate does already exist !");
                                    break;
                                }
                                System.out.println("put the car model : ");
                                String car_model=scc.nextLine();
                                boolean car_availibility=true;
                                Car c = new Car(car_plate,car_model,car_availibility);
                                adm.add_car(c);
                                System.out.println("car added successfully ! ");
                                break;
                            case 4 :
                                int day;
                                do{
                                System.out.println("enter the day that the car is booked in (choose between 1 and 31 ) : ");
                                day=sc.nextInt();
                                }while( day < 1 || day > 31 );
                                int month;
                                do{
                                System.out.println("enter the month that the car is booked in (choose between 1 and 12 ) : ");
                                month=sc.nextInt();
                                }while( month < 1 || month > 12 );
                                String car_booking_date=day+"-"+month;
                                int return_day;
                                do{
                                System.out.println("enter the day that the booked car will return in (choose between 1 and 31 ) : ");
                                return_day=sc.nextInt();
                                }while( return_day < 1 || return_day > 31 );
                                int return_month;
                                do{
                                System.out.println("enter the month that the booked car will return in (choose between 1 and 12 ) : ");
                                return_month=sc.nextInt();
                                }while( return_month < 1 || return_month > 12 );
                                String return_car_booking_date=return_day+"-"+return_month;
                                System.out.println("enter passenger cin : ");
                                String pass_cin=scc.nextLine();
                                boolean msg=false;
                                for(Passenger i : Admin.passenger_List){
                                    if(pass_cin.equals(i.get_passenger_cin()))
                                        msg=true;
                                }
                                if(!msg){
                                    System.out.println("there is no passenger with this cin !");
                                    break;
                                }
                                boolean msg1=false;
                                System.out.println("enter car plate :");
                                String car_plate_boo=scc.nextLine();
                                for(Car i : Admin.car_List){
                                    if(i.get_car_plate().equals(car_plate_boo) && i.get_car_availibility().equals("available"))
                                        msg1=true;
                                }
                                if(!msg1){
                                    System.out.println("there is no car with this plate or it's not available !");
                                    break;
                                }
                                Booking b=new Booking(car_booking_date, return_car_booking_date,pass_cin,car_plate_boo);
                                adm.add_car_booking(b);
                                System.out.println("booking added successfully");
                                for( Car i : Admin.car_List){
                                    if(i.get_car_plate().equals(car_plate_boo))
                                        i.set_car_availibility(false);
                                }
                                break;
                            case 5 :
                                boolean msg2=false;
                                System.out.println("enter passenger cin to see his informations : ");
                                String passenger_cin_inf=scc.nextLine();
                                for(Passenger i : Admin.passenger_List){
                                    if(i.get_passenger_cin().equals(passenger_cin_inf))
                                        msg2=true;
                                }
                                if(!msg2){
                                    System.out.println("there is no passenger with this cin ! ");
                                    break;
                                }
                                else
                                    adm.see_passenger_information(passenger_cin_inf);
                                break;
                            case 6 :
                                boolean msg3=false;
                                System.out.println("enter car plate to see its informations : ");
                                String car_plate_inf=scc.nextLine();
                                for(Car i : Admin.car_List){
                                    if( i.get_car_plate().equals(car_plate_inf))
                                        msg3=true;
                                    }
                                if(!msg3){
                                    System.out.println("there is no car with this plate ! ");
                                    break;
                                }
                                else
                                    adm.see_car_information(car_plate_inf);
                                break;
                            case 7 :
                                int id_b;
                                boolean msg4=false;
                                System.out.println("enter booking id to see informations : ");
                                id_b=sc.nextInt();
                                for (Booking i : Admin.booking_List) {
                                    if(i.get_car_booking_id()==id_b)
                                        msg4=true;
                                }
                                if(!msg4){
                                    System.out.println("there is no car booking with this id !");
                                    break;
                                }
                                else
                                    adm.see_booking_information(id_b);
                                break;
                            case 8 :
                                boolean msg5=false;
                                System.out.println("enter passenger cin to delete : ");
                                String passenger_cin_del=scc.nextLine();
                                for (Passenger i : Admin.passenger_List) {
                                    if(i.get_passenger_cin().equals(passenger_cin_del))
                                        msg5=true;
                                }
                                if(!msg5){
                                    System.out.println("there is no passenger with this cin ! ");
                                    break;
                                }
                                else{
                                    adm.delete_passenger(passenger_cin_del);   
                                    System.out.println("passenger deleted successfully ! ");
                                }                               
                                break;
                            case 9 :
                                boolean msg6=false;
                                System.out.println("enter car plate to delete : ");
                                String car_plate_del=scc.nextLine();
                                for (Car i : Admin.car_List) {
                                    if(i.get_car_plate().equals(car_plate_del))
                                        msg6=true;
                                }
                                if(!msg6){
                                    System.out.println("there is no car with this plate ! ");
                                    break;
                                }
                                else{
                                    adm.delete_car(car_plate_del);
                                    System.out.println("car deleted successfully !");
                                }
                                break;
                            case 10 :
                                int id_book;
                                boolean msg7=false;
                                System.out.println("enter booking id to delete : ");
                                id_book=sc.nextInt();
                                for (Booking i : Admin.booking_List) {
                                    if(i.get_car_booking_id()==id_book)
                                        msg7=true;
                                }
                                if(!msg7){
                                    System.out.println("there is no booking with this id !");
                                    break;
                                }
                                else{
                                    adm.delete_booking(id_book);
                                    System.out.println("booking deleted successfully !");
                                }
                                break;
                        }
                    }while(option1 != 1);
                    break;
                case 4 :
                    System.out.println("exit !");
            }
        }while( option < 1 || option > 4 || option != 4);
    }
}