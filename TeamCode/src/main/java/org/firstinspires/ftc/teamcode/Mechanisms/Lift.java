package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class Lift extends SubsystemBase
{
    private int READY_POS = 1600; //TODO
    private int SHOOT_POS = 2000;
    private int INTAKE_POS = 500;
    private int REST_POS = -5;

    ElapsedTime timer = new ElapsedTime();
    private final MotorEx liftMotor; // Note: gear ratio 14/16

    public enum LIFT_STATE
    {
        READY,
        SHOOT,
        INTAKE,
        REST
    }
    private LIFT_STATE liftState = LIFT_STATE.REST;


    public Lift(HardwareMap hardwareMap)
    {
        liftMotor = new MotorEx(hardwareMap, "lift", Motor.GoBILDA.RPM_312);
        liftMotor.stopAndResetEncoder();
        liftMotor.setRunMode(Motor.RunMode.PositionControl);
        liftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        liftMotor.setPositionTolerance(10);
        liftMotor.setPositionCoefficient(0.006);
    }

    public void initialize()
    {
        this.intake();

        timer.startTime();
    }


    public void ready()
    {liftState = LIFT_STATE.READY;}

    public void shoot()
    {liftState = LIFT_STATE.SHOOT;}

    public void rest()
    {
        liftState = LIFT_STATE.REST;
        timer.reset();
    }

    public void intake()
    {liftState = LIFT_STATE.INTAKE;}

    public double getLiftPosition()
    {return liftMotor.getCurrentPosition();}

    public LIFT_STATE getLiftState()
    {return liftState;}


    public void normal()
    {
        switch (this.liftState)
        {
            case READY:
            {
                liftMotor.setTargetPosition(READY_POS);
                break;
            }
            case SHOOT:
            {
                liftMotor.setTargetPosition(SHOOT_POS);
                break;
            }
            case REST:
            {
                liftMotor.setTargetPosition(REST_POS);
                break;
            }
            case INTAKE:
            {
                liftMotor.setTargetPosition(INTAKE_POS);
                break;
            }
        }

        if (liftMotor.atTargetPosition()) {liftMotor.set(0);}
        else {liftMotor.set(0.7);}
    }

    public void periodic() {this.normal();}

}
