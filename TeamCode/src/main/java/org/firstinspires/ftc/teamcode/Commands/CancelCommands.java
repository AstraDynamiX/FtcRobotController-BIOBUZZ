package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class CancelCommands extends CommandBase
{
    private final Robot robot;

    public CancelCommands()
    {
        robot = Robot.getInstance();
        addRequirements(
                robot.drive,
                robot.intake,
                //robot.camera,
                robot.lift,
                robot.flowerRamp,
                robot.shooter,
                robot.slotReader
        );
    }

    @Override
    public void end(boolean interrupted)
    {
        CommandScheduler.getInstance().cancelAll();
    }
}
