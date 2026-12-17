package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import java.util.concurrent.TimeUnit;

public class Lift extends SubsystemBase
{
    private int READY_POS = 1600; //TODO
    private int SHOOT_POS = 2000;
    private int INTAKE_POS = 500;
    private int REST_POS = -5;

    ElapsedTime timer = new ElapsedTime();
    private final MotorEx liftMotor; // Note: gear ratio 14/16
    private boolean isReset = false;

    public enum LiftState
    {
        READY,
        SHOOT,
        INTAKE,
        REST
    }
    private LiftState liftState = LiftState.REST;


    public Lift(HardwareMap hardwareMap)
    {
        liftMotor = new MotorEx(hardwareMap, "lift");
        liftMotor.setRunMode(Motor.RunMode.PositionControl);
        liftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        liftMotor.setPositionTolerance(10);
        liftMotor.setPositionCoefficient(0.006);
        liftMotor.stopAndResetEncoder();
    }

    public void initialize()
    {
        this.intake();

        isReset = false;
        timer.reset();
    }


    public void ready()
    {liftState = LiftState.READY;}

    public void shoot()
    {liftState = LiftState.SHOOT;}

    public void rest()
    {
        liftState = LiftState.REST;
        timer.reset();
    }

    public void intake()
    {liftState = LiftState.INTAKE;}

    public double getLiftPosition()
    {return liftMotor.getCurrentPosition();}

    public LiftState getLiftState()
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
                /*if (!isReset && timer.now(TimeUnit.MILLISECONDS) > 400){
                    liftMotor.stopAndResetEncoder();
                    isReset = true;
                }*/
                break;
            }
            case INTAKE:
            {
                liftMotor.setTargetPosition(INTAKE_POS);
                break;
            }
        }

        if (liftMotor.atTargetPosition()) {liftMotor.set(0);}
        else {liftMotor.set(0.4);}
    }

    public void periodic() {this.normal();}

}
