import java.util.Scanner;

public class TimeDemo {

    int hours, minutes, seconds;

    void inputTime() throws HrsException, MinException, SecException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        hours = sc.nextInt();

        System.out.print("Enter minutes: ");
        minutes = sc.nextInt();

        System.out.print("Enter seconds: ");
        seconds = sc.nextInt();

        if (hours < 0 || hours > 24)
            throw new HrsException("hour is not greater than 24");

        if (minutes < 0 || minutes > 60)
            throw new MinException("minute is not greater than 60");

        if (seconds < 0 || seconds > 60)
            throw new SecException("second is not greater than 60");

        System.out.println("Correct Time -> " + hours + ":" + minutes + ":" + seconds);
    }

    public static void main(String[] args) {

        TimeDemo t = new TimeDemo();

        try {
            t.inputTime();
        } catch (HrsException | MinException | SecException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }
    }
}
