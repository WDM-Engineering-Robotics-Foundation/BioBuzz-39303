package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;

public class Utils {

    // Utils is for things that are in function list

    public static void waitMillis(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Configures the IMU with the given rotation, with (0,0,0) being usb ports facing forward, logo facing up.
     * The rotation is relative to the robots rotation
     * @param imu the imu to configure
     * @param pitch the new pitch of the imu
     * @param roll the new roll of the imu
     * @param yaw the new yaw of the imu
     */
    public static void configureIMU(IMU imu, double pitch, double roll, double yaw) {
        imu.initialize(new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        new Orientation(
                                AxesReference.INTRINSIC,
                                AxesOrder.XYZ,
                                AngleUnit.DEGREES,
                                (float) pitch, //pitch // it is 260
                                (float) roll, //roll
                                (float) yaw, //yaw abc
                                0L
                        )
                )
        ));
    }
}
