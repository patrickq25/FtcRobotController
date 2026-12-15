
package org.firstinspires.ftc.teamcode.Opmodes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior;
import com.qualcomm.robotcore.hardware.DcMotor.RunMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name = "Encoder Motor Test")
public class EncoderTest extends LinearOpMode {

    private DcMotor frontLeft;
    private DcMotor frontRight;
    private DcMotor backLeft;
    private DcMotor backRight;

    private DcMotor[] motors;
    private String[] motorNames = {
            "Front Left",
            "Front Right",
            "Back Left",
            "Back Right"
    };

    private int selectedMotor = 0;

    @Override
    public void runOpMode() {

        // Connect Java variables to configured robot hardware
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeftMotor");
        frontRight = hardwareMap.get(DcMotor.class, "frontRightMotor");
        backLeft = hardwareMap.get(DcMotor.class, "backLeftMotor");
        backRight = hardwareMap.get(DcMotor.class, "backRightMotor");

        motors = new DcMotor[] {
                frontLeft,
                frontRight,
                backLeft,
                backRight
        };

        // Initialize motors
        for (DcMotor motor : motors) {
            motor.setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
            motor.setMode(RunMode.STOP_AND_RESET_ENCODER);
            motor.setMode(RunMode.RUN_USING_ENCODER);
        }

        telemetry.addLine("Encoder Test Initialized");
        telemetry.addLine("Select a motor using the D-pad.");
        telemetry.addLine("A = +500 ticks | B = -500 ticks");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            // Select motor
            if (gamepad1.dpad_up) {
                selectedMotor = 0;
                while (opModeIsActive() && gamepad1.dpad_up) {
                    idle();
                }
            }
            else if (gamepad1.dpad_right) {
                selectedMotor = 1;
                while (opModeIsActive() && gamepad1.dpad_right) {
                    idle();
                }
            }
            else if (gamepad1.dpad_down) {
                selectedMotor = 2;
                while (opModeIsActive() && gamepad1.dpad_down) {
                    idle();
                }
            }
            else if (gamepad1.dpad_left) {
                selectedMotor = 3;
                while (opModeIsActive() && gamepad1.dpad_left) {
                    idle();
                }
            }

            DcMotor motor = motors[selectedMotor];

            // Move forward
            if (gamepad1.a) {
                moveMotor(motor, 500);

                while (opModeIsActive() && gamepad1.a) {
                    idle();
                }
            }

            // Move backward
            else if (gamepad1.b) {
                moveMotor(motor, -500);

                while (opModeIsActive() && gamepad1.b) {
                    idle();
                }
            }

            // Display encoder information
            telemetry.addData("Selected Motor", motorNames[selectedMotor]);

            for (int i = 0; i < motors.length; i++) {
                telemetry.addData(
                        motorNames[i],
                        motors[i].getCurrentPosition()
                );
            }

            telemetry.addLine("A = +500 | B = -500");
            telemetry.update();

            idle();
        }
    }

    private void moveMotor(DcMotor motor, int ticks) {

        int currentPosition = motor.getCurrentPosition();

        int targetPosition = currentPosition + ticks;

        motor.setTargetPosition(targetPosition);

        motor.setMode(RunMode.RUN_TO_POSITION);

        // Positive power is used for both target directions
        motor.setPower(0.25);

        ElapsedTime timer = new ElapsedTime();

        // Wait until target is reached or 5 seconds pass
        while (
                opModeIsActive()
                        && motor.isBusy()
                        && timer.seconds() < 5
        ) {
            telemetry.addData("Target", targetPosition);
            telemetry.addData(
                    "Current Position",
                    motor.getCurrentPosition()
            );
            telemetry.update();

            idle();
        }

        motor.setPower(0);

        motor.setMode(RunMode.RUN_USING_ENCODER);
    }
}
