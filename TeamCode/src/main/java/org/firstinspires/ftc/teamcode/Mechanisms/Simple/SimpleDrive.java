package org.firstinspires.ftc.teamcode.Mechanisms.Simple;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;


public class SimpleDrive
{
    private MotorEx rfMotor;
    private MotorEx rbMotor;
    private MotorEx lfMotor;
    private MotorEx lbMotor;

    private final double FORWARD_COEF = 0.95;
    private final double STRAFE_COEF = 0.95;
    private final double YAW_COEF = 0.95;


    public void initialize(HardwareMap hardwareMap)
    {
        rfMotor = new MotorEx(hardwareMap, "rfWheel");
        rbMotor = new MotorEx(hardwareMap, "rbWheel");
        lfMotor = new MotorEx(hardwareMap, "lfWheel");
        lbMotor = new MotorEx(hardwareMap, "lbWheel");

        lbMotor.setInverted(true);
        lfMotor.setInverted(true);

        rfMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        rbMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        lfMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        lbMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        rfMotor.setRunMode(Motor.RunMode.RawPower);
        rbMotor.setRunMode(Motor.RunMode.RawPower);
        lfMotor.setRunMode(Motor.RunMode.RawPower);
        lbMotor.setRunMode(Motor.RunMode.RawPower);
    }


    public void PowerMecanum(double forward, double strafe, double yaw)
    {
        double modForward = forward * FORWARD_COEF;
        double modStrafe = strafe * STRAFE_COEF;
        double modYaw = yaw * YAW_COEF;

        double denominator = Math.max(Math.abs(modForward) + Math.abs(modStrafe) + Math.abs(modYaw), 1);

        double lfPower = (modForward + modStrafe + modYaw) / denominator;
        double lbPower = modForward - modStrafe + modYaw;
        double rfPower = modForward - modStrafe - modYaw;
        double rbPower = modForward + modStrafe - modYaw;

        rfMotor.set(rfPower);
        rbMotor.set(rbPower);
        lfMotor.set(lfPower);
        lbMotor.set(lbPower);
    }
}
