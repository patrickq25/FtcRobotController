package org.firstinspires.ftc.teamcode.Utils;

public class MathUtils {
    public static double normalizeAngle(double angle){
        while (angle > 180) {
            angle -= 360;
        }

        while (angle < -180) {
            angle += 360;
        }

        return angle;
    }
}
