package model;

public class User {
    


    private String Name;
    private String Father_Name;
    private String Address;
    private int National_ID;
    private String Gender;
    private int Age;
    private String Nationality;
    private String Course;
    private String Email;
    private String Password;

    public String getName(){
        return Name;
    }
    public void setName(String Name){
        this.Name=Name;
    }
    public String getFather_Name(){
        return Father_Name;
    }
    public void setFather_Name(String Father_Name){
        this.Father_Name = Father_Name;
    }
    public String getAddress(){
        return Address;
    }
    public void setAddress(String Address){
        this.Address=Address;
    }
    public  int getNational_ID(){
        return National_ID;
    }
    public void setNational_ID(int National_ID){
        this.National_ID=National_ID;
    }
    public String getGender(){
        return Gender;
    }
    public void setGender(String Gender){
        this.Gender=Gender;
    }
    public int getAge(){
        return Age;
    }
    public void setAge(int Age){
        this.Age=Age;  
    }
    
    public String getNationality(){
        return Nationality;
    }
    public void setNationality(String Nationality){
        this.Nationality=Nationality;
    }
    public String getCourse(){
        return Course;
    }
    public void setCourse(String Course){
        this.Course=Course;
    }
    public String getEmail(){
        return Email;
    }
    public void setEmail(String Email){
        this.Email=Email;
    }
    public String getPassword(){
        return Password;
    }
    public void setPassword(String Password){
        this.Password=Password;
    }



}
