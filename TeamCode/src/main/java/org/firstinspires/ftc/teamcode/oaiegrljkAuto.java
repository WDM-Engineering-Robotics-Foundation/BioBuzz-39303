package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@Autonomous(name = "oaiegrljkAuto")
public class oaiegrljkAuto extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        // initialize our auto actions
        FunctionListAuto listAuto = new FunctionListAuto(hardwareMap, telemetry);

        waitForStart();
        if (isStopRequested()) return;

        listAuto.rotateBot(0.5, 180);

        // keep reporting the heading until Stop is pressed
        while (opModeIsActive()) {
            double botDegrees = listAuto.imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
            telemetry.addData("Current Degrees", botDegrees);
            telemetry.update();
        }
    }
}