//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       user u = new user();

       System.out.println( u.getName());

         u.setName("Priya");


       user us = new user("Sruthi","sruthi@gmail.com","practice","9284089120");

        System.out.println( us.getName());

        user us1 = new user("sreya","sreya@gmail.com","practiceMore","null");

        System.out.println( us1.getName());

        Student s = new Student("valli","valli@gmail.com",98, 100);

        System.out.println(s.getName());

         user us2 = new Student();
        //System.out.println(this);
        System.out.println(us2.getRole());



















    }
}