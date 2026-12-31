package org.firstinspires.ftc.teamcode.Constants;


import org.opencv.core.Mat;

public class DrivetrainConstants {
    //Define SLOW mode and NORMAL mode
    //Do we need an overdrive mode
    //Like, you know, use rockets
    //Now we have SLOW mode, Middle mode and Normal mode
    public static final double SLOW_MODE_POWER_SCALE = 0.4;

    public static final double MIDDLE_MODE_POWER_SCALE = 0.67;
    public static final double NORMAL_MODE_POWER_SCALE = 1;

    public enum Powermode {
        Low,
        Middle,
        Normal
    }

    //FieldCentric - Dimension based on the field
    //RobotCentric - Dimension based on the robot itself
    public enum DriveType {
        FieldCentric,
        RobotCentric
    }

    public static final DriveType currentDriveType = DriveType.RobotCentric;

    //All length units are in inches


    public static final int ENCODER_TICKS_PER_REV = 538;
    public static final double WHEEL_DIAMETER = 4.09449;
    public static final double EXTERNAL_GEAR_RATIO = 1;

    public static final int TICKS_PER_REV = Math.toIntExact(Math.round(ENCODER_TICKS_PER_REV / EXTERNAL_GEAR_RATIO));
    public static final int TICKS_PER_INCH = Math.toIntExact(Math.round(TICKS_PER_REV / (3.14159 * WHEEL_DIAMETER)));

    //Tuning
    public static final double DRIVE_CORRECTION = 1;
    public static final double STRAFE_CORRECTION = 1.37;
    public static final double HEADING_TOLERANCE = 1;
    public static final double HEADING_KP = 0.01;
    public static final double MIN_TURN_POWER = 0.2;
}











































