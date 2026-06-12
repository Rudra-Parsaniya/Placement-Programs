// 8. WAP to calculate angle between hour and minute hand

import java.util.Scanner;

public class ClockAngle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        int hour = sc.nextInt();

        System.out.print("Enter minutes: ");
        int minute = sc.nextInt();

        // Calculate angles
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        // Find difference
        double angle = Math.abs(hourAngle - minuteAngle);

        // Smallest angle
        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Angle between hands = " + angle + " degrees");
    }
}