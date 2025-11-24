class vehicle{
    void run(){
        System.out.println("The vehicle is running ");
    }
}
class car extends vehicle{
    void run(){
        System.out.println("car running smoothly");
    }
}
class bike extends vehicle{
    void run(){
        System.out.println("bike running fast");
    }
}
public class Exp8{
    public static void main(String[] args){
        vehicle v1 = new car();
        vehicle v2 = new bike();

        v1.run();
        v2.run();
    }
}