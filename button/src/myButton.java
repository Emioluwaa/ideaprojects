import java.util.Scanner;

public class myButton {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] states = {"Off", "Auto-off", "On", "Auto-On", "Off"};
        int control = 0;

        System.out.println("Current State: " + states[control]);

        while (true) {
            System.out.print("Press Enter to click button");
            scanner.nextLine();

            control = (control + 1) % 5;
            System.out.println("Current State: " + states[control]);
        }
    }
}
