package org.firstinspires.ftc.teamcode.Constants;


import org.opencv.core.Mat;

public class DrivetrainConstants {
    public static final double SLOW_MODE_POWER_SCALE = 0.4;
    public static final double NORMAL_MODE_POWER_SCALE = 1;

    public enum DriveType {
        FieldCentric,
        RobotCentric
    }

    public static final DriveType currentDriveType = DriveType.FieldCentric;

    //All length units are in inches


    public static final double ENCODER_TICKS_PER_REV = 1425.2;
    public static final double WHEEL_DIAMETER = 4.09449;
    public static final double EXTERNAL_GEAR_RATIO = 1;
    public static final double TICKS_PER_INCH = ENCODER_TICKS_PER_REV/(3.14159*WHEEL_DIAMETER*EXTERNAL_GEAR_RATIO);

    //Tuning
    public static final double STRAFE_CORRECTION = 1;
    public static final double HEADING_TOLERANCE = 5;
    public static final double HEADING_KP = 0.005;
    public static final double MIN_TURN_POWER = 0.02;
}











































