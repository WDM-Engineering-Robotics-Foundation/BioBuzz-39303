package org.firstinspires.ftc.teamcode;

public class Utils {

    // Utils is for things that are in function list

    public static void waitMillis(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
