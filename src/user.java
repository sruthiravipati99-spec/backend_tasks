public class user {
     private String name;
     public String email;
     private String password;
     private String phone_number;

        user(){

        }

      user(String name,String email,String password,String phone_number) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.phone_number = phone_number;
      }

     user(String name,String email) {

        System.out.print(this);//
            this.name = name;
        this.email = email;
     }

    public String getName(){
        return this.name;
     }

    public void setName(String name){
       this.name = "priya";
    }

    public  String  getRole(){
           return "user";
    }











}