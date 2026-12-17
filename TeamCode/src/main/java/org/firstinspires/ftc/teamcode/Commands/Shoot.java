package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;


public class Shoot extends CommandBase
{
    private double MAX_WAIT_TIME = 2000;
    private double SHOOT_TIME = 500;

    private final Robot robot;
    private ElapsedTime timer = new ElapsedTime();
    private ElapsedTime finishTimer = new ElapsedTime();


    public Shoot()
    {
        robot = Robot.getInstance();

        addRequirements(robot.shooter, robot.lift, robot.slotReader);
    }

    @Override
    public void initialize()
    {
        robot.shooter.setupShooters(robot.slotReader.getLockedSlotStatuses());
        robot.shooter.setFlywheelVelocity(0);
        robot.slotReader.ResetSlotStatuses();

        robot.lift.ready();

        timer.startTime();
        finishTimer.startTime();
    }

    @Override
    public void execute()
    {
        if (robot.shooter.isAtTargetVelocity(1e-3) || (timer.milliseconds() > MAX_WAIT_TIME))
        {
            robot.lift.shoot();
            finishTimer.reset();
        }
    }

    @Override
    public void end(boolean interrupted)
    {
        robot.lift.rest();
    }

    @Override
    public boolean isFinished()
    {return finishTimer.milliseconds() > SHOOT_TIME;}
}
