package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class Lift extends SubsystemBase
{
    private int upPos; ///Todo: change //in ticks
    private int downPos; ///Todo: change //in ticks
    private int middlePos; ///Todo: change //in ticks

    private double freePos; ///Todo: change
    private double stopPos; ///Todo: change

    private final MotorEx slidesMotor;
    private final ServoEx stopperServo;

    public enum SLIDES_STATE{
        UP,
        DOWN,
        MIDDLE
    }
    private SLIDES_STATE slidesState = SLIDES_STATE.DOWN;


    public Lift(HardwareMap hardwareMap)
    {
        slidesMotor = new MotorEx(hardwareMap, "slide_m");
        slidesMotor.setRunMode(Motor.RunMode.PositionControl);
        slidesMotor.setPositionTolerance(10);
        slidesMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        stopperServo = new ServoEx(hardwareMap, "stopper_s");
    }

    public void initialize()
    {
        this.up();
    }

    public void up(){
        slidesState = SLIDES_STATE.UP;
    }
    public void middle(){
        slidesState = SLIDES_STATE.MIDDLE;
    }
    public void down(){
        slidesState = SLIDES_STATE.DOWN;
    }

    public SLIDES_STATE getSlidesState() {return slidesState;}


    public void normal()
    {
        switch (slidesState)
        {
            case UP:
            {slidesMotor.setTargetPosition(upPos);}

            case MIDDLE:
            {slidesMotor.setTargetPosition(middlePos);}

            case DOWN:
            {slidesMotor.setTargetPosition(downPos);}
        }
    }

}
