package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class SetFlower extends CommandBase {

    private final Robot robot;

    public enum FlowerState{
        UP,
        DOWN
    }
    private FlowerState flowerState;
    public SetFlower(FlowerState frontState)
    {
        robot = Robot.getInstance();
        this.flowerState = frontState;
        addRequirements(robot.flowerRamp);
    }

    @Override
    public void execute(){
        switch (flowerState){
            case UP:{
                robot.flowerRamp.up();
                break;
            }
            case DOWN:{
                robot.flowerRamp.down();
                break;
            }
        }
    }
}
