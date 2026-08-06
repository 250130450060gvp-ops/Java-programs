public class Main44 {

    public static void main(String[] args) {

        Vehicle car = new Vehicle("ghd", 456);
        car.display();

        // car.setbrand("BMW");
        // car.setvehicleNo(7777);
        car.setvehiclename("M5");
        car.setwheelno(4);

        // System.out.println("Brand : " + car.getbrand());
        // System.out.println("Vehicle No : " + car.getvehicleNo());
        System.out.println("Vehicle Name : " + car.getvehiclename());
        System.out.println("Wheel No : " + car.getwheelno());
    }
}