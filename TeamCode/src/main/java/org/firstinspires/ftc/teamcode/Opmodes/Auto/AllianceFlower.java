package org.firstinspires.ftc.teamcode.Opmodes.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.DrivetrainHardware;
import org.firstinspires.ftc.teamcode.Hardware.IntakeHardware;
import org.firstinspires.ftc.teamcode.Hardware.OuttakeHardware;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.MecanumDrivetrain;
import org.firstinspires.ftc.teamcode.Subsystems.Outtake;
import org.firstinspires.ftc.teamcode.Utils.RobotTelemetry;

@Autonomous(name = "Alliance Flower")
public class AllianceFlower extends LinearOpMode {


    @Override
    public void runOpMode() {

        // Initialize hardware and subsystems

        RobotTelemetry robotTelemetry = new RobotTelemetry(telemetry);

        DrivetrainHardware drivetrainHardware = new DrivetrainHardware(hardwareMap);
        IntakeHardware intakeHardware = new IntakeHardware(hardwareMap);
        OuttakeHardware outtakeHardware = new OuttakeHardware(hardwareMap);

        MecanumDrivetrain drivetrain = new MecanumDrivetrain(drivetrainHardware, robotTelemetry);
        Intake intake = new Intake(intakeHardware, robotTelemetry);
        Outtake outtake = new Outtake(outtakeHardware, robotTelemetry);


        robotTelemetry.add("Status", "Initialized");
        robotTelemetry.update();

        waitForStart();

        outtake.startOuttake();

        if (isStopRequested()) return;

        drivetrain.turnToHeading(this, 90, 0.5);

        if (isStopRequested()) return;

        drivetrain.driveDistance(this, -12, 0.5);

        if (isStopRequested()) return;

        drivetrain.strafeDistance(this, 48, 0.5);

        if (isStopRequested()) return;

        drivetrain.strafeDistance(this, -48, 0.5);

        if (isStopRequested()) return;

        drivetrain.driveDistance(this, 72, 0.5);

        if (isStopRequested()) return;

        drivetrain.turnToHeading(this, 90, 0.5);

        if (isStopRequested()) return;




        // Stop robot
        drivetrain.stop();
    }
}