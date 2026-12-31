package org.firstinspires.ftc.teamcode.DriverControls;

import com.qualcomm.robotcore.hardware.Gamepad;

public class FinalTeleOpDriverControls {

    private final Gamepad gamepad1, gamepad2;
    //676767

    public FinalTeleOpDriverControls(Gamepad gamepad1, Gamepad gamepad2) {
        this.gamepad1 = gamepad1;
        this.gamepad2 = gamepad2;
    }

    public double driveX() {
        return -gamepad1.left_stick_x;
    }

    public double driveY() {
        return gamepad1.left_stick_y * 1.1;
    }

    public double turn() {
        return gamepad1.right_stick_x;
    }

    public boolean toggleSlowMode() {return gamepad1.circleWasPressed();}

    public boolean frontIntakeStart() {return gamepad1.right_bumper;}
    public boolean frontIntakeReverse() {return gamepad1.left_bumper;}

    public boolean backIntakeStart(){return gamepad1.right_trigger_pressed;}
    public boolean backIntakeReverse(){return gamepad1.left_trigger_pressed;}

    public boolean toggleOuttake(){return gamepad2.squareWasPressed();}

    public boolean toggleBallSize(){return gamepad2.triangleWasPressed();}

}
