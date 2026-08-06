public class Vehicle {

    private String brand;
    private int vehicleNo;
    private String vehiclename;
    private int wheelno;


public Vehicle(){

}
 Vehicle(String b, int v){
    brand =b;
    vehicleNo = v;
 }
   void display(){
    System.out.println("Brand"+brand +", vehicleNo "+ vehicleNo);
   }

    // public void setbrand(String brand) {
    //     this.brand = brand;
    // }

    // public String getbrand() {
    //     return brand;
    // }

    // public void setvehicleNo(int vehicleNo) {
    //     this.vehicleNo = vehicleNo;
    // }

    // public int getvehicleNo() {
    //     return vehicleNo;
    // }

    public void setvehiclename(String vehiclename) {
        this.vehiclename = vehiclename;
    }

    public String getvehiclename() {
        return vehiclename;
    }

    public void setwheelno(int wheelno) {
        this.wheelno = wheelno;
    }

    public int getwheelno() {
        return wheelno;
    }
}