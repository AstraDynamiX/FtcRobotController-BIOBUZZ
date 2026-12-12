package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class SetIntake extends CommandBase
{
    private final Robot robot;

    public enum INTAKE_STATE
    {
        FLOWER,
        POLLEN_ONLY,
        OUTTAKE,
        REST,
        INTAKE_ALL
    }
    private INTAKE_STATE intakeState;


    public SetIntake(INTAKE_STATE intakeState)
    {
        robot = Robot.getInstance();
        this.intakeState = intakeState;
        addRequirements(robot.intake, robot.flowerRamp);
    }

    @Override
    public void initialize()
    {
        switch (intakeState)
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
        robot.flowerRamp.normal();
        robot.intake.normal();
    }

    @Override
    public void end(boolean interrupted)
    {
        robot.flowerRamp.up();
        robot.intake.rest();
    }

}
