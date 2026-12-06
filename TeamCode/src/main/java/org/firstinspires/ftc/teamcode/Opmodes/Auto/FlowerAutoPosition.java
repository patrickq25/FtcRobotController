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

@Autonomous(name = "Flower Position")
public class FlowerAutoPosition extends LinearOpMode {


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

        if (isStopRequested()) return;


        // 1. Drive forward 24 inches
        drivetrain.driveDistance(this, 24, 0.5);

        if (isStopRequested()) return;

        // 2. Strafe right 12 inches
        drivetrain.strafeDistance(this, 12, 0.5);

        if (isStopRequested()) return;

        // 3. Turn to 90 degrees
        drivetrain.turnToHeading(this, 90, 0.4);

        if (isStopRequested()) return;

        // 4. Drive forward another 12 inches
        drivetrain.driveDistance(this, 12, 0.4);

        // Stop robot
        drivetrain.stop();
    }
}