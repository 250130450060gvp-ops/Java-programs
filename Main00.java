public class Main00{

    public static void main(String[] args){

         Employee Ruchi = new Employee("Ruchi", 367);
         Ruchi.display();

        
        // Ruchi.setEname("Ruchi");
        // Ruchi.setE_No(367);
        Ruchi.setgrade('A');

        // System.out.println("EName = " + Ruchi.getEname());
        // System.out.println("E_No = " + Ruchi.getE_No());
        System.out.println("Grade = " + Ruchi.getgrade());

    }
}