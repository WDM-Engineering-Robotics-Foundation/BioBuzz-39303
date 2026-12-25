package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "StraightParkTopAuto")
public class StraightParkTopAuto extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {

        FunctionListAuto ListAuto = new FunctionListAuto(hardwareMap, telemetry);


        waitForStart();
        ListAuto.driveForward(0.50,42);
        ListAuto.driveRight(0.25,1);
    }
}