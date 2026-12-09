package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;

import java.util.concurrent.TimeUnit;


public class Shoot extends CommandBase
{
    private double MAX_WAIT_TIME = 1000;
    private double SHOOT_TIME = 2000;

    private final Robot robot;
    private ElapsedTime timer;
    private ElapsedTime timer2;


    public Shoot()
    {
        robot = Robot.getInstance();

        addRequirements(robot.shooter, robot.lift, robot.slotReading);
    }

    @Override
    public void initialize()
    {
        robot.shooter.setupShooters(robot.slotReading.getSlotStatuses());
        robot.shooter.setFlywheelVelocity(0);

        timer = new ElapsedTime();
        timer2 = new ElapsedTime();
        timer.reset();
    }

    @Override
    public void execute()
    {
        if (robot.shooter.isAtTargetVelocity(1e-3) || (timer.now(TimeUnit.MILLISECONDS) > MAX_WAIT_TIME))
        {
            robot.lift.up();
            timer2.reset();
        }
    }

    @Override
    public void end(boolean interrupted)
    {
        robot.lift.down();
    }

    @Override
    public boolean isFinished(){
        return timer2.now(TimeUnit.MILLISECONDS) > SHOOT_TIME;
    }
}
