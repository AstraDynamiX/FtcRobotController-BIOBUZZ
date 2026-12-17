package org.firstinspires.ftc.teamcode.Mechanisms;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

@Config
public class FlowerRamp extends SubsystemBase
{
    private double DOWN_POS = 0.32;
    private double UP_POS = 0.68;

    private final ServoEx flowerServo;

    public enum FlowerRampState
    {
        UP,
        DOWN
    }
    public FlowerRampState flowerState = FlowerRampState.UP;


    public FlowerRamp(HardwareMap hardwareMap)
    {
        this.flowerServo = new ServoEx(hardwareMap, "flowerRamp");
    }

    public void initialize()
    {this.down();}


    public void up()
    {
        flowerState = FlowerRampState.UP;
        flowerServo.set(UP_POS);
    }

    public void down()
    {
        flowerState = FlowerRampState.DOWN;
        flowerServo.set(DOWN_POS);
    }

}
