package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "AdvLeftParkAuto")
public class

AdvLeftParkAuto extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // initialize out auto actions and put them in a var
        FunctionListAuto ListAuto = new FunctionListAuto(hardwareMap, telemetry);
        // waits until the start button gets pressed
        // EVERY TIME ListAuto.rotateBot(.5,  0); is put in it is to correct it to 0 degrees.
                waitForStart();
        ListAuto.shoot(5_000);
        ListAuto.driveBackwards(0.75, 10);
        ListAuto.driveRight(0.75, 50);
        ListAuto.driveForward(0.33, 25);
        ListAuto.UseIntake(3000);
        ListAuto.driveBackwards(0.75,10);
        ListAuto.rotateBot(0.25,  0);
        ListAuto.driveLeft(0.75, 52);
        ListAuto.rotateBot(0.25, 0);
        // 24 is a PLACEHOLDER - please find the correct value for your robot
        ListAuto.driveBackwards(0.75, 120);
        ListAuto.rotateBot(0.25,  180);
        ListAuto.driveForward(0.5, 10);
        ListAuto.shoot(5_000);
        ListAuto.driveBackwards(0.5, 25);
        ListAuto.driveLeft(0.75, 55);
    }
}