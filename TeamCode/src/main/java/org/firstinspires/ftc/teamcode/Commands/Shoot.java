package org.firstinspires.ftc.teamcode.Commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;

public class Shoot extends CommandBase
{
    private final Robot robot;
    private ElapsedTime timer = new ElapsedTime();


    public enum ShootState
    {
        READY,
        SHOOT,
        REST
    }
    private ShootState shootState;


    public Shoot(ShootState state)
    {
        robot = Robot.getInstance();
        shootState = state;
        addRequirements(robot.shooter, robot.lift, robot.slotReader);
    }

    @Override
    public void initialize()
    {
        robot.shooter.setupShooters(robot.slotReader.getLockedSlotStatuses());
        robot.slotReader.ResetSlotStatuses();

        timer.reset();
    }

    @Override
    public void execute()
    {
        switch (shootState)
        {
            case READY:
            {
                robot.lift.ready();
                robot.shooter.setFlywheelVelocity(20 * 2 * Math.PI);

                timer.reset();
                shootState = ShootState.SHOOT;
                break;
            }
            case SHOOT:
            {
                if (robot.shooter.isAtTargetVelocity() || (timer.milliseconds() > 2000))
                {
                    robot.lift.shoot();

                    timer.reset();
                    shootState = ShootState.REST;
                }
                break;
            }
            case REST:
            {
                if ((timer.milliseconds() > 800))
                {
                    robot.lift.rest();
                    robot.shooter.setFlywheelVelocity(0);
                }
                break;
            }
        }
    }

}
