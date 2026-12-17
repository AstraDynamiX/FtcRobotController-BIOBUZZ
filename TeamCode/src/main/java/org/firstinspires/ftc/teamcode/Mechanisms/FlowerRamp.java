package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

public class FlowerRamp extends SubsystemBase
{
    public double DOWN_POS = 0.32;
    public double UP_POS = 0.68;

    private final ServoEx flowerServo;

    public enum FLOWER_RAMP_STATE
    {
        UP,
        DOWN
    }
    FLOWER_RAMP_STATE flowerState = FLOWER_RAMP_STATE.UP;


    public FlowerRamp(HardwareMap hardwareMap)
    {
        this.flowerServo = new ServoEx(hardwareMap, "flowerRamp");
    }

    public void initialize()
    {this.up();}


    public void up()
    {flowerState = FLOWER_RAMP_STATE.UP;
        flowerServo.set(UP_POS);}

    public void down()
    {flowerState = FLOWER_RAMP_STATE.DOWN;
        flowerServo.set(DOWN_POS);}



    public void normal()
    {
        switch(flowerState)
        {
            case UP:
            {flowerServo.set(UP_POS);}

            case DOWN:
            {flowerServo.set(DOWN_POS);}
        }
    }

    public void periodic() {}//this.normal();}
}
