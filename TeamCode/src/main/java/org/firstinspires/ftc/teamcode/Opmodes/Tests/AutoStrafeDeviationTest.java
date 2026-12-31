//Is it left, is it right?

package org.firstinspires.ftc.teamcode.Opmodes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.DrivetrainHardware;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDrivetrain;
import org.firstinspires.ftc.teamcode.Utils.RobotTelemetry;

@Autonomous(name = "Test Moving Sideways")

public class AutoStrafeDeviationTest extends LinearOpMode{

    @Override
    public void runOpMode(){
        RobotTelemetry robotTelemetry = new RobotTelemetry(telemetry);
        DrivetrainHardware drivetrainHardware = new DrivetrainHardware(hardwareMap);
        MecanumDrivetrain drivetrain = new MecanumDrivetrain(drivetrainHardware, robotTelemetry);
        robotTelemetry.add("Status", "Initialized");
        robotTelemetry.update();

        waitForStart();

        if (isStopRequested()) return;
        drivetrain.strafeDistance(this, 24, 0.5);

        if (isStopRequested()) return;
        drivetrain.strafeDistance(this, -24, 0.5);

        drivetrain.stop();
    }
}
