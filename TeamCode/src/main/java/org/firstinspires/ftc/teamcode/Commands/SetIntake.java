package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.robotcore.internal.system.Deadline;
import org.firstinspires.ftc.teamcode.Mechanisms.FlowerRamp;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;

public class SetIntake extends CommandBase
{
    private final Robot robot;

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

    private FlowerRamp.FlowerRampState flowerRampState;
    private Intake.IntakeState intakeState;
    private ElapsedTime timer;

    public SetIntake(FrontState frontState)
    {
        robot = Robot.getInstance();
        this.frontState = frontState;
        flowerRampState = robot.flowerRamp.flowerState;
        intakeState = robot.intake.intakeState;
        addRequirements(robot.intake, robot.lift);
    }

    public void flowerRampMove(FlowerRamp.FlowerRampState state)
    {
        if (flowerRampState != state)
        {
            Deadline deadline = new Deadline(400, TimeUnit.MILLISECONDS);

            if (intakeState != Intake.IntakeState.DOWN)
            {robot.intake.down();}

            if(deadline.hasExpired())
            {robot.flowerRamp.up();}
        }
    }

    @Override
    public void execute() {
        switch (frontState) {
            case INTAKE_ALL: {
                //flowerRampMove(FlowerRamp.FlowerRampState.UP);
                robot.intake.down();
                robot.lift.rest();
                break;
            }
            case LOCK_BALLS_IN: {
                robot.intake.down();
                robot.lift.intake();
                break;
            }
            case POLLEN_ONLY: {
                //flowerRampMove(FlowerRamp.FlowerRampState.UP);
                robot.intake.pollenOnly();
                robot.lift.intake();
                break;
            }
            case OUTTAKE: {
                robot.intake.outtake();
                break;
            }
            case FLOWER: {
                //flowerRampMove(FlowerRamp.FlowerRampState.DOWN);
                robot.intake.rest();
                break;
            }
            case REST: {
                //flowerRampMove(FlowerRamp.FlowerRampState.UP);
                robot.intake.rest();
                break;
            }
        }
    }

    @Override
    public boolean isFinished(){return false;}

}
