package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "LeftParkBottomAuto")
public class LeftParkBottomAuto extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // initialize out auto actions and put them in a var
        FunctionListAuto ListAuto = new FunctionListAuto(hardwareMap, telemetry);
        // waits until the start button gets pressed
        // EVERY TIME ListAuto.rotateBot(.5,  0); is put in it is to correct it to 0 degrees.
        waitForStart();
        ListAuto.shoot(5_000);
        ListAuto.driveBackwards(0.75, 90);
        //ListAuto.rotateBot(0.5,0);
        ListAuto.driveRight(0.75, 43);
    }
}