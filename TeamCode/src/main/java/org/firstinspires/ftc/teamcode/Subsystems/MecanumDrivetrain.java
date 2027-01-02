package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Constants.DrivetrainConstants;
import org.firstinspires.ftc.teamcode.Hardware.DrivetrainHardware;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Types.MotorPowers;
import org.firstinspires.ftc.teamcode.Utils.MathUtils;
import org.firstinspires.ftc.teamcode.Utils.MecanumDrivetrainUtils;
import org.firstinspires.ftc.teamcode.Utils.RobotTelemetry;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;


public class MecanumDrivetrain {

    public final DcMotor frontLeftMotor;
    private final DcMotor frontRightMotor;
    private final DcMotor backLeftMotor;
    private final DcMotor backRightMotor;
    private final RobotTelemetry telemetry;

    private final IMU imu;


    public DrivetrainConstants.Powermode powermode;
    private double powerScale = DrivetrainConstants.NORMAL_MODE_POWER_SCALE;
    public boolean isAutoMode;



    public MecanumDrivetrain(DrivetrainHardware hardware, RobotTelemetry telemetry){




        this.frontLeftMotor = hardware.frontLeftMotor;
        this.frontRightMotor = hardware.frontRightMotor;
        this.backLeftMotor = hardware.backLeftMotor;
        this.backRightMotor = hardware.backRightMotor;

        this.imu = hardware.imu;
        this.telemetry = telemetry;

        resetHeading();
        setBrakeMode(true);

        setPowerMode(DrivetrainConstants.Powermode.Normal);

    }

    public void drive(double x, double y, double turn) {

        switch (DrivetrainConstants.currentDriveType) {

            case RobotCentric:
                robotCentricDrive(x, y, turn);
                break;

            case FieldCentric:
                fieldCentricDrive(x, y, turn);
                break;
        }
    }

    private void robotCentricDrive(double x, double y, double turn) {


        MotorPowers motorPowers = MecanumDrivetrainUtils.robotCentricPowers(x, y, turn);
        motorPowers.multiply(powerScale);

        setMotorPowers(
                motorPowers
        );
    }

    private void fieldCentricDrive(double x, double y, double turn) {

        double heading = imu.getRobotYawPitchRollAngles()
                .getYaw(AngleUnit.RADIANS);
        MotorPowers motorPowers = MecanumDrivetrainUtils.fieldCentricPowers(x, y, turn, heading);
        motorPowers.multiply(powerScale);

        setMotorPowers(
                motorPowers
        );
    }



    public void resetHeading() {
        imu.resetYaw();
    }

    public void setPowerMode(DrivetrainConstants.Powermode mode) {
        powermode = mode;

        switch (mode) {
            case Low:
                setPowerScale(DrivetrainConstants.SLOW_MODE_POWER_SCALE);
                break;
            case Middle:
                setPowerScale(DrivetrainConstants.MIDDLE_MODE_POWER_SCALE);
                break;
            case Normal:
                setPowerScale(DrivetrainConstants.NORMAL_MODE_POWER_SCALE);
                break;
        }
    }

    public void cyclePowerMode() {
        switch (powermode) {
            case Low:
                setPowerMode(DrivetrainConstants.Powermode.Middle);
                break;
            case Middle:
                setPowerMode(DrivetrainConstants.Powermode.Normal);
                break;
            case Normal:
                setPowerMode(DrivetrainConstants.Powermode.Low);
                break;
        }
    }

    public void stop() {
        setMotorPowers(new MotorPowers(0, 0, 0, 0));
    }

    public void setPowerScale(double power) {
        powerScale = power;
    }



    public void setMotorPowers(
            MotorPowers motorPowers) {


        frontLeftMotor.setPower(motorPowers.frontLeft);
        frontRightMotor.setPower(motorPowers.frontRight);
        backLeftMotor.setPower(motorPowers.backLeft);
        backRightMotor.setPower(motorPowers.backRight);

    }

    public void addTelemetry(){
        telemetry.add("Power Mode", powermode);
        telemetry.add("Power Scale", powerScale);

        telemetry.add(
                "FL",
                frontLeftMotor.getPower()
        );
        telemetry.add(
                "FR",
                frontRightMotor.getPower()
        );
        telemetry.add(
                "BL",
                backLeftMotor.getPower()
        );
        telemetry.add(
                "BR",
                backRightMotor.getPower()
        );


    }


    public void setBrakeMode(boolean brake) {
        DcMotor.ZeroPowerBehavior behavior =
                brake
                        ? DcMotor.ZeroPowerBehavior.BRAKE
                        : DcMotor.ZeroPowerBehavior.FLOAT;

        frontLeftMotor.setZeroPowerBehavior(behavior);
        frontRightMotor.setZeroPowerBehavior(behavior);
        backLeftMotor.setZeroPowerBehavior(behavior);
        backRightMotor.setZeroPowerBehavior(behavior);
    }






    //AUTO things

    public void runToPosition(
            LinearOpMode opMode,
            int frontLeftTarget,
            int frontRightTarget,
            int backLeftTarget,
            int backRightTarget,
            double power,
            double timeoutSeconds
    ) {
        isAutoMode = true;
        DcMotor[] motors = {
                frontLeftMotor,
                frontRightMotor,
                backLeftMotor,
                backRightMotor
        };

        int[] targets = {
                frontLeftTarget,
                frontRightTarget,
                backLeftTarget,
                backRightTarget
        };

        // Set encoder targets
        for (int i = 0; i < motors.length; i++) {
            motors[i].setTargetPosition(targets[i]);
            motors[i].setMode(DcMotor.RunMode.RUN_TO_POSITION);
            motors[i].setPower(Math.abs(power));
        }

        ElapsedTime timer = new ElapsedTime();

        // Wait until motors finish
        while (opMode.opModeIsActive()
                && timer.seconds() < timeoutSeconds
                && (frontLeftMotor.isBusy()
                || frontRightMotor.isBusy()
                || backLeftMotor.isBusy()
                || backRightMotor.isBusy())) {

            telemetry.add("Ticks", frontLeftTarget);
            telemetry.update();
            opMode.idle();
        }

        // Stop motors
        stop();

        // Restore encoder mode
        for (DcMotor motor : motors) {
            motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
        isAutoMode = false;
    }


    public void driveDistance(
            LinearOpMode opMode,
            double inches,
            double power
    ) {

        int ticks = (int) Math.round(
                inches * DrivetrainConstants.TICKS_PER_INCH * DrivetrainConstants.DRIVE_CORRECTION
        );



        runToPosition(
                opMode,

                frontLeftMotor.getCurrentPosition() + ticks,
                frontRightMotor.getCurrentPosition() + ticks,
                backLeftMotor.getCurrentPosition() + ticks,
                backRightMotor.getCurrentPosition() + ticks,

                power,
                8.0
        );
    }



    public void strafeDistance(
            LinearOpMode opMode,
            double inches,
            double power
    ) {

        int ticks = (int) Math.round(
                inches
                        * DrivetrainConstants.TICKS_PER_INCH
                        * DrivetrainConstants.STRAFE_CORRECTION
        );


        runToPosition(
                opMode,

                frontLeftMotor.getCurrentPosition() + ticks,
                frontRightMotor.getCurrentPosition() - ticks,
                backLeftMotor.getCurrentPosition() - ticks,
                backRightMotor.getCurrentPosition() + ticks,

                power,
                8.0
        );


    }


    public double getHeadingDegrees() {
        return imu.getRobotYawPitchRollAngles()
                .getYaw(AngleUnit.DEGREES);
    }

    private double getHeadingError(double target) {

        double error = target - getHeadingDegrees();

        error = MathUtils.normalizeAngle(error);
        return error;
    }


    public void turnToHeading(
            LinearOpMode opMode,
            double targetHeading,
            double maxPower
    ) {
        isAutoMode = true;

        ElapsedTime timer = new ElapsedTime();

        final double timeoutSeconds = 5.0;

        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        try {

            while (opMode.opModeIsActive()
                    && timer.seconds() < timeoutSeconds) {

                double error = getHeadingError(targetHeading);

                if (Math.abs(error)
                        <= DrivetrainConstants.HEADING_TOLERANCE) {
                    break;
                }

                double turnPower = Range.clip(
                        error * DrivetrainConstants.HEADING_KP,
                        -maxPower,
                        maxPower
                );

                if (Math.abs(turnPower)
                        < DrivetrainConstants.MIN_TURN_POWER) {
                    turnPower = Math.copySign(
                            DrivetrainConstants.MIN_TURN_POWER,
                            turnPower
                    );
                }

                // Rotate the robot
                frontLeftMotor.setPower(-turnPower);
                frontRightMotor.setPower(turnPower);
                backLeftMotor.setPower(-turnPower);
                backRightMotor.setPower(turnPower);

                opMode.idle();
            }

        } finally {

            stop();

            frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

            isAutoMode = false;

        }
    }




}
