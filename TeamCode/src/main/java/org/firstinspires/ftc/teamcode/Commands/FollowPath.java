package org.firstinspires.ftc.teamcode.Commands;

import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

@Deprecated
public class FollowPath extends CommandBase
{
    private Robot robot;
    private final Path path;

    public FollowPath(Path path)
    {
        this.path = path;
        robot = Robot.getInstance();

        addRequirements(robot.drive);
    }

    @Override
    public void initialize()
    {
        robot.drive.follower.follow(path);
    }

    @Override
    public void execute()
    {
        robot.drive.follower.update();
    }

    @Override
    public void end(boolean interrupted)
    {
        robot.drive.follower.hold(robot.drive.follower.pose());
    }

    @Override
    public boolean isFinished()
    {
        return robot.drive.follower.isBusy();
    }
}
