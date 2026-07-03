class facebook{
    String username;
    String gender;
    String gmail;
    String password;
    long phone;

    facebook(){}

    facebook(String username, String gender, String gmail, String password, long phone){
        this.username = username;
        this.gender = gender;
        this.gmail = gmail;
        this.password = password;
        this.phone = phone;
    }

    void clickPhoto(){
        System.out.println(username + " clicked photo");
    }

    void watchVideo(){
        System.out.println(username + " is watching video");
    }

    void uploadStories(){
        System.out.println(username + " uploaded a story");
    }

    void display(){
        System.out.println(username + ", " + gender + ", " + gmail + ", " + password + ", " + phone);
    }
}

public class Main{
    public static void main(String[] args){
        facebook fb=new facebook();
        fb=new facebook("Sandip Maity", "Male", "sandip.maity72@gmail.com", "password123", 1234567890L);
        fb.display();
        fb.clickPhoto();
        fb.watchVideo();
        fb.uploadStories();

        facebook fb1=new facebook("Priya","Female","priya@123","priya@gmail.com",9002838296L);
        fb1.display();
        fb1.clickPhoto();
        fb1.watchVideo();
        fb1.uploadStories();

    }
}