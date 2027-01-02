package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Constants.OuttakeConstants;
import org.firstinspires.ftc.teamcode.Hardware.OuttakeHardware;
import org.firstinspires.ftc.teamcode.Utils.RobotTelemetry;

public class Outtake {
    public final DcMotor outtakeMotor;

    private final RobotTelemetry robotTelemetry;

    public boolean outtakeMode; // false = stop, true = start
    public OuttakeConstants.OuttakePowerMode powerMode;

    public Outtake(OuttakeHardware hardware, RobotTelemetry robotTelemetry) {
        outtakeMotor = hardware.outtakeMotor;
        this.robotTelemetry = robotTelemetry;

        outtakeMode = false;
        powerMode = OuttakeConstants.OuttakePowerMode.Low;   // 默认 0.70，保持和原来 pollen 一样
    }

    public void setOuttakeMode(boolean start) {
        if (start) startOuttake();
        else stopOuttake();
    }

    public void setPowerMode(OuttakeConstants.OuttakePowerMode mode) {
        powerMode = mode;
        if (outtakeMode) startOuttake();   // 正在转就立刻换功率
    }

    public void cyclePowerMode() {
        switch (powerMode) {
            case Low:
                setPowerMode(OuttakeConstants.OuttakePowerMode.Middle);
                break;
            case Middle:
                setPowerMode(OuttakeConstants.OuttakePowerMode.High);
                break;
            case High:
                setPowerMode(OuttakeConstants.OuttakePowerMode.Low);
                break;
        }
    }

    public void startOuttake() {
        double currentPower;
        switch (powerMode) {
            case Middle:
                currentPower = OuttakeConstants.POWER_MIDDLE;
                break;
            case High:
                currentPower = OuttakeConstants.POWER_HIGH;
                break;
            default:
                currentPower = OuttakeConstants.POWER_LOW;
                break;
        }
        outtakeMotor.setPower(currentPower);
        outtakeMode = true;
    }

    public void stopOuttake() {
        outtakeMotor.setPower(0);
        outtakeMode = false;
    }

    public void addTelemetry() {
        robotTelemetry.add("Outtake Mode", outtakeMode);
        robotTelemetry.add("Outtake Power Mode", powerMode);
    }
}