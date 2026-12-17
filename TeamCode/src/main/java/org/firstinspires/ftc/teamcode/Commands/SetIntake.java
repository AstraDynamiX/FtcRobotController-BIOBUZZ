package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class SetIntake extends CommandBase
{
    private final Robot robot;

    public enum INTAKE_STATE
    {
        INTAKE_ALL,
        LOCK_BALLS_IN,
        FLOWER,
        POLLEN_ONLY,
        OUTTAKE,
        REST
    }
    private final INTAKE_STATE intakeState;


    public SetIntake(INTAKE_STATE intakeState)
    {
        robot = Robot.getInstance();
        this.intakeState = intakeState;
        addRequirements(robot.intake, robot.flowerRamp, robot.lift);
    }

    @Override
    public void execute()
    {
        switch (intakeState)
        {
            case INTAKE_ALL:
            {
                //robot.flowerRamp.up();
                robot.intake.down();
                robot.lift.rest();
                break;
            }
            case LOCK_BALLS_IN:
            {
                //robot.flowerRamp.up();
                robot.intake.down();
                robot.lift.intake();
                break;
            }
            case POLLEN_ONLY:
            {
                //robot.flowerRamp.up();
                robot.intake.pollenOnly();
                break;
            }
            case OUTTAKE:
            {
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

}
