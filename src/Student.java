public class Student extends user {

          double psp;
          double attendence;

         Student(){

         }

         Student(String name,String email,double psp,double attendence){
                super(name,email);// this constructer should present in user
                 this.psp = psp;
                 this.attendence = attendence;
         }

        public String getRole(){
           return "student";
         }


















}
