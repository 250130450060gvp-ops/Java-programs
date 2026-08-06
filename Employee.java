public class Employee {

        private String Ename;
        private int E_No;
        private char grade;
        
        public Employee(){

        }
        Employee(String En, int Eno){
    Ename =En;
    E_No = Eno;
 }
   void display(){
    System.out.println("Ename"+Ename +", E_No "+ E_No);
   }


        // private String getEname(){
        //     return Ename;
        // }

        // public void setE_No(int E_No){
        //     this.E_No = E_No;
        // }

        // public int getE_No(){
        //     return E_No;
        // }

        public void setgrade(char grade){
            this.grade = grade;
        }

        public char getgrade(){
            return grade;
        }
    }
