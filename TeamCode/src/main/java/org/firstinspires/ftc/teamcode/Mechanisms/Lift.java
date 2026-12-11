package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class Lift extends SubsystemBase
{
    private int UP_POS; //TODO
    private int DOWN_POS; //TODO
    private int MIDDLE_POS; //TODO

    private final MotorEx liftMotor;

    public enum LIFT_STATE
    {
        UP,
        DOWN,
        MIDDLE
    }
    private LIFT_STATE liftState = LIFT_STATE.DOWN;


    public Lift(HardwareMap hardwareMap)
    {
        liftMotor = new MotorEx(hardwareMap, "lift");
        liftMotor.setRunMode(Motor.RunMode.PositionControl);
        liftMotor.setPositionTolerance(10);
        liftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
    }

    public void initialize()
    {
        this.up();
    }

    public void up(){
        liftState = LIFT_STATE.UP;
    }
    public void middle(){
        liftState = LIFT_STATE.MIDDLE;
    }
    public void down(){
        liftState = LIFT_STATE.DOWN;
    }

    public LIFT_STATE getLiftState() {return liftState;}

    public void normal()
    {
        switch (liftState)
        {
            case UP:
            {liftMotor.setTargetPosition(UP_POS);}

            case MIDDLE:
            {liftMotor.setTargetPosition(MIDDLE_POS);}

            case DOWN:
            {liftMotor.setTargetPosition(DOWN_POS);}
        }
    }

}
