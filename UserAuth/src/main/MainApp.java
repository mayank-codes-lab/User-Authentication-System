package main;
import java.util.Scanner;
import dao.UserDAO;
import model.User;

public class MainApp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO dao = new UserDAO();

        System.out.println("1. Register");
        
        System.out.println("2. Login");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice==1){
            User user = new User();

            System.out.println("NAME: ");
            user.setName(sc.nextLine());
            
            
            System.out.println("FATHER'S NAME: ");
            user.setFather_Name(sc.nextLine());
            
            System.out.println("ADDRESS: ");
            user.setAddress(sc.nextLine());


            System.out.println("NATIONAL ID: ");
            user.setNational_ID(sc.nextInt());
            sc.nextLine();
            System.out.println("GENDER");
            user.setGender(sc.nextLine());
            System.out.println("AGE: ");
            user.setAge(sc.nextInt());
            sc.nextLine();
            System.out.println("NATIONALITY: ");
            user.setNationality(sc.nextLine());
            
            System.out.println("COURSE: ");
            user.setCourse(sc.nextLine());
            
            System.out.println("E-mail:");
            user.setEmail(sc.nextLine());
            
            System.out.println("PASSWORD: ");
            user.setPassword(sc.nextLine());

            boolean result = dao.registerUser(user);
            System.out.println(result ? "Registration Succesful" : "Registration Failed");

        }else if(choice==2){
            System.out.println("E-mail: ");
            String Email = sc.nextLine();

            System.out.println("PASSWORD: ");
            String Password = sc.nextLine();

            User user = dao.getUserByLogin(Email);
            if (user != null) {
                System.out.println("----------------------------------Login Succesfully---------------------------------------------");
                System.out.println("-------------------------------------USER PROFILE-------------------------------------------------");
                System.out.println("NAME: " + user.getName());
                System.out.println("FATHERS'S NAME: " + user.getFather_Name());
                System.out.println("ADDRESS: " + user.getAddress());
                System.out.println("NATIONAL ID: " + user.getNational_ID());
                System.out.println("GENDER: " + user.getGender());
                System.out.println("AGE: " + user.getAge());
               // System.out.println("GENDER: " + user.getGender());
               // System.out.println("AGE: " + user.getAge());
                System.out.println("NATIONALITY: " + user.getNationality());
                System.out.println("COURSE: " + user.getCourse());
                System.out.println("E-MAIL: " + user.getEmail());


            }else{
                System.out.println("Invalid E-mail or Password!");
            }
        }
        sc.close();
    }
    
}
