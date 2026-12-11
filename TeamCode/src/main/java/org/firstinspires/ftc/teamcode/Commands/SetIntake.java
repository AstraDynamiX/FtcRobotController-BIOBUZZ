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
        addRequirements(robot.intake, robot.flowerMechanism);
    }

    @Override
    public void initialize()
    {
        switch (intakeState)
        {
            case INTAKE_ALL:
            {
                robot.flowerMechanism.up();
                robot.intake.down();
                break;
            }
            case POLLEN_ONLY:
            {
                robot.flowerMechanism.up();
                robot.intake.pollenOnly();
                break;
            }
            case OUTTAKE:
            {
                robot.flowerMechanism.up();
                robot.intake.outtake();
                break;
            }
            case FLOWER:
            {
                robot.flowerMechanism.down();
                robot.intake.rest();
                break;
            }
            case REST:
            {
                robot.flowerMechanism.up();
                robot.intake.rest();
                break;
            }
        }
    }

    @Override
    public void execute()
    {
        robot.flowerMechanism.normal();
        robot.intake.normal();
    }

    @Override
    public void end(boolean interrupted)
    {
        robot.flowerMechanism.up();
        robot.intake.rest();
    }

}
