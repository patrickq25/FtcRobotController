package org.firstinspires.ftc.teamcode.Opmodes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.DriverControls.DrivetrainAutoTestControls;
import org.firstinspires.ftc.teamcode.DriverControls.MecanumTestDriverControls;
import org.firstinspires.ftc.teamcode.Hardware.DrivetrainHardware;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDrivetrain;
import org.firstinspires.ftc.teamcode.Utils.RobotTelemetry;

@TeleOp(name="Drivetrain Auto Test", group="LinearOpMode")
public class DrivetrainAutoTest extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException{


        // Initialize

        RobotTelemetry robotTelemetry = new RobotTelemetry(telemetry);

        DrivetrainHardware drivetrainHardware = new DrivetrainHardware(hardwareMap);

        MecanumDrivetrain drivetrain = new MecanumDrivetrain(drivetrainHardware, robotTelemetry);

        DrivetrainAutoTestControls driverControls = new DrivetrainAutoTestControls(gamepad1);


        robotTelemetry.add(
                "Status",
                "Initialized"
        );
        robotTelemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            if (!drivetrain.isAutoMode){
                if (driverControls.Forward12Inches()){
                    drivetrain.driveDistance(this, 48, 0.5);
                }
                if (driverControls.Backward12Inches()){
                    drivetrain.driveDistance(this, -48, 0.5);
                }
                if (driverControls.Left12Inches()){
                    drivetrain.strafeDistance(this, -48, 0.5);
                }
                if (driverControls.Right12Inches()){
                    drivetrain.strafeDistance(this, 48, 0.5);
                }
                if (driverControls.TurnTo90()){
                    drivetrain.turnToHeading(this, 90, 0.5);
                }
                if (driverControls.TurnTo0()){
                    drivetrain.turnToHeading(this, 0, 0.5);
                }
            }

            drivetrain.addTelemetry();

            robotTelemetry.add("Is Auto Mode", drivetrain.isAutoMode);
            robotTelemetry.update();




        }
    }
}
