package org.firstinspires.ftc.teamcode.Commands.elementary;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class PrepareToShoot extends CommandBase {
    private Robot robot;

    public PrepareToShoot()
    {
        robot = Robot.getInstance();
        addRequirements(robot.lift, robot.shooter);
    }

    public void initialize()
    {
        //robot.shooter.spinUp();
        robot.lift.ready();
    }

    public boolean isFinished()
    {return true;}
}
