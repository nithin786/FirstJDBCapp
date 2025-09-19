class Mansha{
    private String name;
    private int age;
    private String city;

    public Mansha(String name,int age,String city){
        this.name = name;
        this.age = age;
        this.city = city;

    }
//    public Mansha(){
//
//    }
    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", City: " + city;
    }
}
public class LaunchDEMO {
    public static void main(String[] args) {
        Mansha mansha =new Mansha("Mansha",24,"Armoor");
        System.out.println(mansha);
    }
}
