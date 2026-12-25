package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Autonomous(name="RightParkBottomAuto")
public class RightParkBottomAuto extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // initialize out auto actions and put them in a var
        FunctionListAuto ListAuto = new FunctionListAuto(hardwareMap, telemetry);
        // waits until the start button gets pressed
        waitForStart();
        Utils.waitMillis(12_000);

        ListAuto.shoot(5_000);
        // 24 is a PLACEHOLDER - please find the correct value for your robot
        ListAuto.driveBackwards(0.50,15);
        ListAuto.rotateBot(0.10, 0); // keep correct degrees
        ListAuto.driveLeft(0.75,48);
    }
}
