package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;


public class SimpleDrive extends SubsystemBase
{
    private final MotorEx rfMotor;
    private final MotorEx rbMotor;
    private final MotorEx lfMotor;
    private final MotorEx lbMotor;

    private final double FORWARD_COEF = 0.95;
    private final double STRAFE_COEF = 0.95;
    private final double YAW_COEF = 0.95;


    public SimpleDrive (HardwareMap hardwareMap)
    {
        rfMotor = new MotorEx(hardwareMap, "rf_m");
        rbMotor = new MotorEx(hardwareMap, "rb_m");
        lfMotor = new MotorEx(hardwareMap, "lf_m");
        lbMotor = new MotorEx(hardwareMap, "lb_m");
    }

    public void initialize()
    {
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

    public void setPowers(double rfPower, double rbPower, double lfPower, double lbPower)
    {
        rfMotor.set(rfPower);
        rbMotor.set(rbPower);
        lfMotor.set(lfPower);
        lbMotor.set(lbPower);
    }

    public void giveMecanumPower(double forward, double strafe, double yaw)
    {
        double modForward = forward * FORWARD_COEF;
        double modStrafe = strafe * STRAFE_COEF;
        double modYaw = yaw * YAW_COEF;

        double denominator = Math.max(Math.abs(modForward) + Math.abs(modStrafe) + Math.abs(modYaw), 1);

        //MECANUM FORMULAS
        double frontLeftPower = (modForward + modStrafe + modYaw) / denominator;
        double backLeftPower = modForward - modStrafe + modYaw;
        double frontRightPower = modForward - modStrafe - modYaw;
        double backRightPower = modForward + modStrafe - modYaw;

        this.setPowers(frontRightPower, backRightPower, frontLeftPower, backLeftPower);
    }
}
