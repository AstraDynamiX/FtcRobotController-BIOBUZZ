package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.FlowerRamp;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class SetFrontState extends CommandBase
{
    private final double INTAKE_WAIT = 600; //TODO
    private final double FLOWER_WAIT = 900; //TODO

    private final Robot robot;
    private ElapsedTime timer = new ElapsedTime();

    public enum FrontState
    {
        INTAKE_ALL,
        LOCK_BALLS_IN,
        FLOWER,
        POLLEN_ONLY,
        OUTTAKE,
        REST
    }
    private final FrontState frontState;

    private double intakeWaitTime = 0;
    private double flowerWaitTime = 0;


    public SetFrontState(FrontState state)
    {
        robot = Robot.getInstance();
        frontState = state;
        addRequirements(robot.intake, robot.lift);
    }

    public boolean flowerRampMove(FlowerRamp.FlowerRampState state)
    {
        boolean flowerMovementFinished = false;

        if (robot.flowerRamp.getState() != state)
        {
            if (!robot.intake.isDown())
            {
                robot.intake.down();
                intakeWaitTime = INTAKE_WAIT;
                flowerWaitTime = INTAKE_WAIT + FLOWER_WAIT;
            }
            else if (intakeWaitTime != INTAKE_WAIT)
            {
                intakeWaitTime = 0;
                flowerWaitTime = INTAKE_WAIT;
            }
        }

        if (timer.milliseconds() >= intakeWaitTime)
        {robot.flowerRamp.setState(state);}

        if (timer.milliseconds() >= flowerWaitTime)
        {
            flowerMovementFinished = true;
            timer.reset();
            intakeWaitTime = 0;
            flowerWaitTime = 0;
        }

        return flowerMovementFinished;

    }


    @Override
    public void initialize()
    {timer.reset();}

    @Override
    public void execute()
    {
        switch (frontState)
        {
            case INTAKE_ALL:
            {
                robot.lift.rest();
                if (!flowerRampMove(FlowerRamp.FlowerRampState.UP)) break;
                robot.intake.down();
                break;
            }
            case LOCK_BALLS_IN:
            {
                robot.intake.down();
                robot.lift.intake();
                break;
            }
            case POLLEN_ONLY:
            {
                 if (!flowerRampMove(FlowerRamp.FlowerRampState.UP)) break;
                robot.intake.pollenOnly();
                robot.lift.intake();
                break;
            }
            case OUTTAKE:
            {
                robot.intake.outtake();
                break;
            }
            case FLOWER:
            {
                if (!flowerRampMove(FlowerRamp.FlowerRampState.DOWN)) break;
                robot.intake.rest();
                break;
            }
            case REST:
            {
                if (!flowerRampMove(FlowerRamp.FlowerRampState.UP)) break;
                robot.intake.rest();
                break;
            }
        }
    }

    @Override
    public boolean isFinished()
    {return false;}

}
