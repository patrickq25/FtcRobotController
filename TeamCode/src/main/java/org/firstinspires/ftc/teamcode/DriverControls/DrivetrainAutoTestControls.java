package org.firstinspires.ftc.teamcode.DriverControls;

import com.qualcomm.robotcore.hardware.Gamepad;

public class DrivetrainAutoTestControls {

    private final Gamepad gamepad;

    public DrivetrainAutoTestControls(Gamepad gamepad) {
        this.gamepad = gamepad;
    }

    public boolean Forward12Inches(){return gamepad.dpadUpWasPressed();}
    public boolean Backward12Inches(){return gamepad.dpadDownWasPressed();}
    public boolean Left12Inches(){return gamepad.dpadLeftWasPressed();}
    public boolean Right12Inches(){return gamepad.dpadRightWasPressed();}
    public boolean TurnTo90(){return gamepad.squareWasPressed();}
    public boolean TurnTo0(){return gamepad.circleWasPressed();}

}
