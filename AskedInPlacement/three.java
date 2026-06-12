

import java.util.*;

class three{
    int hr,min,sec;

    three(int hr, int min, int sec){
        this.hr = hr;
        this.min = min;
        this.sec = sec;
    }

    void addSeconds(int seconds) {
        sec += seconds;

        min += sec / 60;
        sec = sec % 60;

        hr += min / 60;
        min = min % 60;
    }

    void subtractSeconds(int seconds) {
        sec -= seconds;

        while (sec < 0) {
            sec += 60;
            min--;
        }

        while (min < 0) {
            min += 60;
            hr--;
        }
    }
    
    void display() {
        System.out.printf("%02d : %02d : %02d\n", hr, min, sec);
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ent hours: ");
        int h = sc.nextInt();

        System.out.println("ent minutes: ");
        int m = sc.nextInt();

        System.out.println("ent seconds: ");
        int s = sc.nextInt();

        three t = new three(h,m,s);

        System.out.print("Enter seconds to add: ");
        int add = sc.nextInt();

        t.addSeconds(add);
        System.out.print("Time after adding seconds = ");
        t.display();

        System.out.print("Enter seconds to subtract: ");
        int sub = sc.nextInt();

        t.subtractSeconds(sub);
        System.out.print("Time after subtracting seconds = ");
        t.display();

        sc.close();
    }

}