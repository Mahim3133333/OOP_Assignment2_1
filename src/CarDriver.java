public class CarDriver {
    public static void main(String[] args) {

        Car car1 = new Car("Toyota Corolla");
        car1.fillTank();

        System.out.println("Car: " + car1.getTypeName());
        System.out.println("Fuel: " + car1.getGasolineLevel());
        System.out.println("Speed: " + car1.getSpeed());

        Car car2 = new Car("BMW", 60, 30);
        car2.fillTank();

        System.out.println("Car: " + car2.getTypeName());
        System.out.println("Fuel: " + car2.getGasolineLevel());
        System.out.println("Speed: " + car2.getSpeed());

        car2.accelerate();
        System.out.println("Speed after acceleration: " + car2.getSpeed());

        car2.decelerate(15);
        System.out.println("Speed after deceleration: " + car2.getSpeed());

        System.out.println("Cruise control test");

        car2.setTargetSpeed(70);
        System.out.println("Target speed: " + car2.getTargetSpeed());

        boolean success = car2.turnOnCruiseControl();

        if (success) {
            System.out.println("Cruise control is on");
            System.out.println("Speed: " + car2.getSpeed());
        } else {
            System.out.println("Cruise control failed");
        }

        car2.turnOffCruiseControl();
        System.out.println("Cruise control is off");

        System.out.println("Cruise control without fuel:");

        Car car3 = new Car("Honda");
        car3.setTargetSpeed(60);

        if (car3.turnOnCruiseControl()) {
            System.out.println("Cruise control is on");
        } else {
            System.out.println("Cruise control failed");
        }

        System.out.println("Cruise control active: "
                + car3.isCruiseControlOn());
    }
}