//WAP where a parent class employee has a method show details() and a child class manager overrides this method
class Employee{
    void showDeails(){
        System.out.println("Employee detaills");

    }
}
class Manager extends Employee{
    void showDeails(){
        System.out.println("Manager details");
    }   
}
public class exp14{
    public static void main(String []args){
        Employee emp = new Employee();
        emp.showDeails();
        Manager mgr = new Manager();
        mgr.showDeails();

    }
}