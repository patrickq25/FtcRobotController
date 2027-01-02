//                      Flower               Four                   P = Parking Area
//                        ↓                  Balls                  S#1 = Available Starting Point #1
//            +-----+-----◯-----+-----+-----+-----+                 S#2 = Available Starting Point #2
//            |     |     |     |     |     |     |             Robot Direction
//            +--+--+-----+-----+-----+-----+-----+             Example:         o degrees
//            | P|  |     |     |     |     |     |
//            +--+--+-----+-----+-----+-----+-----◯ ← Flower                         ↑
//            |     |     |  Blankets |     |     |                  270 degrees  ←  +  →   90 degrees
//     RED    +-----+-----+-----+-----+-----+-----+    BLUE                          ↓
//            |     |     | Blankets  |     |     |
//   Flower → ◯-----+-----+-----+-----+-----+-----+                             180 degrees
//            |     |     |     |     |     |  |P |
//            +-----+-----+-----+-----+-----+-----+                     Direction for robot:
//            |     |     |     |     |     |     |                     (       ) for S#1,
//            +-----+-----+-----+-----◯-----+-----+                     (       ) for S#2
//             Balls                  ↑
//             Four (wtf)           Flower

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

@Autonomous(name = "#1 Conceptualized Autonomous")

public class ConceptualizedAutonomousOne extends LinearOpMode{

    @Override
    public void runOpMode(){

        // Initializing stuff

        RobotTelemetry robotTelemetry = new RobotTelemetry(telemetry);
        // `telemetry` is a display object built into `LinearOpMode` for the Driver Station.
        // `RobotTelemetry` is a custom wrapper you’ve created (in `RobotTelemetry.java`) that performs just two functions:
        // `add(caption, value)` acts as an equivalent to `telemetry.addData(...)`,
        // and `update()` corresponds to `telemetry.update()`.
        // This line instantiates that wrapper object,
        // making it easy to print status updates to the Driver Station later—for example,
        // by using `robotTelemetry.add("Status", "Initialized")`.

        DrivetrainHardware drivetrainHardware = new DrivetrainHardware(hardwareMap);
        IntakeHardware intakeHardware = new IntakeHardware(hardwareMap);
        OuttakeHardware outtakeHardware = new OuttakeHardware(hardwareMap);
        // `hardwareMap` is a lookup table created by the SDK based on the hardware names configured within the Robot Controller.
        // Each of these three constructors uses `hardwareMap.get(type, "name")` to retrieve the configured hardware components,
        // performing the following tasks:
        // `DrivetrainHardware.java`: Retrieves the four drivetrain motors—
        // `frontLeftMotor`, `frontRightMotor`, `backLeftMotor`, and `backRightMotor`—
        // sets the direction of the two motors on the right side to `REVERSE`, and also retrieves the `imu`.
        // `IntakeHardware.java`: Retrieves the two intake motors, `intakeFrontMotor` and `intakeBackMotor`.
        // `OuttakeHardware.java`: Retrieves the `outtakeMotor`.
        // Note that this process only involves "fetching" the objects and setting their directions;
        // it does not power on the motors, nor does it involve PID control or encoders —
        // it is strictly about establishing the hardware connections.
        // If any of these names are missing from the configuration in the Driver Station,
        // an exception will be thrown at this stage; this is a common place to look when troubleshooting "hardware not found" issues.

        MecanumDrivetrain drivetrain = new MecanumDrivetrain(drivetrainHardware, robotTelemetry);
        Intake intake = new Intake(intakeHardware, robotTelemetry);
        Outtake outtake = new Outtake(outtakeHardware, robotTelemetry);
        //This layer delegates "hardware" and "telemetry" to their respective subsystem classes,
        // creating objects that are truly capable of performing actions.
        // The constructors simply store references to the hardware and telemetry systems,
        // while initializing the intake's front/rear modes to "Stop" and the outtake mode to "false"—none of this causes the motors to start moving.
        // Subsequent autonomous actions are executed by calling methods on these objects,
        // such as `drivetrain.driveDistance(this, 12, 0.5)`, `intake.startIntakeFront()`, `outtake.startOuttake()`, and `drivetrain.stop()`.


        waitForStart();

    }
}
