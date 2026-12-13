package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class SetIntake extends CommandBase
{
    private final Robot robot;

    public enum INTAKING_STATE
    {
        FLOWER,
        POLLEN_ONLY,
        OUTTAKE,
        REST,
        INTAKE_ALL
    }
    private INTAKING_STATE intakingState;


    public SetIntake(INTAKING_STATE intakingState)
    {
        robot = Robot.getInstance();
        this.intakingState = intakingState;
        addRequirements(robot.intake, robot.flowerRamp);
    }

    @Override
    public void initialize()
    {
        switch (intakingState)
        {
            case INTAKE_ALL:
            {
                robot.flowerRamp.up();
                robot.intake.down();
                break;
            }
            case POLLEN_ONLY:
            {
                robot.flowerRamp.up();
                robot.intake.pollenOnly();
                break;
            }
            case OUTTAKE:
            {
                robot.flowerRamp.up();
                robot.intake.outtake();
                break;
            }
            case FLOWER:
            {
                robot.flowerRamp.down();
                robot.intake.rest();
                break;
            }
            case REST:
            {
                robot.flowerRamp.up();
                robot.intake.rest();
                break;
            }
        }
    }

    @Override
    public void execute()
    {
    }

    @Override
    public void end(boolean interrupted)
    {
    }

    @Override
    public boolean isFinished()
    {
        return false;
    }

}
