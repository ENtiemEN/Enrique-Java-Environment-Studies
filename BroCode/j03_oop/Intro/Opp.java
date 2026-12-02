package BroCode.j03_oop.Intro;

public class Opp {
    public static void main(String[] args){
        Car car = new Car();

        //Since 'objects' are a reference data type if yout were to print it --> memory address
        System.out.println(car);

        System.out.println(car.isRunning);

        car.start();
        System.out.println(car.isRunning);
        
        car.stop();
        System.out.println(car.isRunning);
    }
}
