package org.firstinspires.ftc.teamcode;
// Example method to strafe in Autonomous (Time-based snippet)


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Autonomous(name="RightParkAuto")
public class RightParkAuto extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // initialize out auto actions and put them in a var
        FunctionListAuto ListAuto = new FunctionListAuto(hardwareMap, telemetry);
        // waits until the start button gets pressed
        waitForStart();


        // NO CHANGE IT WORKS ERIC.

        Utils.waitMillis(10_000); // waits 10 sec
        // 10_000 is 10k millis and the under score is to tell the seconds

        ListAuto.shoot(5_000);
        // 24 is a PLACEHOLDER - please find the correct value for your robot
        ListAuto.driveBackwards(0.50,25);
        ListAuto.rotateBot(0.10, 0); // keep correct degrees
        ListAuto.driveLeft(0.25,51);
        ListAuto.rotateBot(0.10, 0); // keep correct degrees
        ListAuto.driveForward(0.50, 7); 
    }
}
