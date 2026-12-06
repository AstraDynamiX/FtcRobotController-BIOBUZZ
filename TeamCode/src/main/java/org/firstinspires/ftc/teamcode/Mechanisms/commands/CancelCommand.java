package org.firstinspires.ftc.teamcode.Mechanisms.commands;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Mechanisms.test.Robot;

public class CancelCommand extends CommandBase {
    private final Robot robot;

    /**
     * Cancels all other commands (empty command with requirements for all subsystems)
     * and sets the robot back to a known state
     */
    public CancelCommand() {
        robot = Robot.getInstance();
        addRequirements(robot.drive, robot.flowerMechanism, robot.intake, robot.shooter);
    }

    @Override
    public void initialize() {
        robot.intake.rest();
        robot.flowerMechanism.up();
    }

    @Override
    public boolean isFinished() {
        return true;
    }

    @Override
    public void end(boolean interrupted) {
        CommandScheduler.getInstance().cancelAll();
    }
}
