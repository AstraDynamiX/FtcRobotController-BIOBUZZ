package org.firstinspires.ftc.teamcode.Mechanisms.test;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Mathematics.Formulas;

public class SimpleDrive extends SubsystemBase {

    private final MotorEx rfMotor;
    private final MotorEx rbMotor;
    private final MotorEx lfMotor;
    private final MotorEx lbMotor;

    private double forwardCoef = 0.95;
    private double strafeCoef = 0.95;
    private double rotationCoef = 0.95;


    public SimpleDrive (HardwareMap hardwareMap) {
        rfMotor = new MotorEx(hardwareMap, "rf_m");
        rbMotor = new MotorEx(hardwareMap, "rb_m");
        lfMotor = new MotorEx(hardwareMap, "lf_m");
        lbMotor = new MotorEx(hardwareMap, "lb_m");
    }

    public void initialize(){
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

    public void setPowers(double rfPower, double rbPower, double lfPower, double lbPower){
        rfMotor.set(rfPower);
        rbMotor.set(rbPower);
        lfMotor.set(lfPower);
        lbMotor.set(lbPower);
    }

    public void giveMecanumPower(double forward, double strafe, double rotation){
        forward = Formulas.clamp(forward, -1, 1) * forwardCoef;
        strafe = Formulas.clamp(strafe, -1, 1) * strafeCoef;
        rotation = Formulas.clamp(rotation, -1, 1) * rotationCoef;

        //MECANUM FORMULAS
        double frontLeftPower = forward + strafe + rotation;
        double backLeftPower = forward - strafe + rotation;
        double frontRightPower = forward - strafe - rotation;
        double backRightPower = forward + strafe - rotation;

        this.setPowers(frontRightPower, backRightPower, frontLeftPower, backLeftPower);
    }
}
