package org.firstinspires.ftc.teamcode.pedro.custom;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class CompensatedMecanum extends Mecanum {

    private double STRAFE_YAW_COMPENSATION;
    private double STRAFE_RIGHT_COMPENSATION;
    private double STRAFE_LEFT_COMPENSATION;
    private boolean USE_ASYMMETRIC_COMPENSATION;

    public CompensatedMecanum(HardwareMap hardwareMap, CompensatedMecanumConfig config){

        super(hardwareMap, config.getMecanumConfig());

        this.USE_ASYMMETRIC_COMPENSATION = config.USE_ASYMMETRIC_COMPENSATION.get();
        this.STRAFE_YAW_COMPENSATION = config.STRAFE_YAW_COMPENSATION.get();
        this.STRAFE_LEFT_COMPENSATION = config.STRAFE_LEFT_COMPENSATION.get();
        this.STRAFE_RIGHT_COMPENSATION = config.STRAFE_RIGHT_COMPENSATION.get();
    }

    private double getCompensation(double strafe) {

        if (!USE_ASYMMETRIC_COMPENSATION) {
            return STRAFE_YAW_COMPENSATION * strafe;
        }

        if (strafe > 0) {
            return STRAFE_LEFT_COMPENSATION * strafe;
        }

        if (strafe < 0) {
            return STRAFE_RIGHT_COMPENSATION * strafe;
        }

        return 0.0;
    }

    @Override
    public double[] computeWheelPowersUnnormalized(DrivePowers powers){

        double forward = powers.forward();
        double strafe = powers.strafe();
        double turn = powers.turn();

        double compensation = getCompensation(strafe);
        double correctedTurn = turn + compensation;

        double fl = forward - strafe - correctedTurn;
        double fr = forward + strafe + correctedTurn;
        double bl = forward + strafe - correctedTurn;
        double br = forward - strafe + correctedTurn;

        return new double[]{
                fl,
                fr,
                bl,
                br
        };
    }

}
