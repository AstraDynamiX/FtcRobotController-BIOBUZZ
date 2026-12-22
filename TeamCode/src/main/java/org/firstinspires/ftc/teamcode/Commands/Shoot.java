package org.firstinspires.ftc.teamcode.Commands;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;

public class Shoot extends CommandBase
{
    public static double TARGET_VEL = 2300;
    public static double REST_VEL = 1000;

    private final Robot robot;
    private ElapsedTime timer = new ElapsedTime();
    private boolean finished = false;

    public enum ShootState
    {
        READY,
        SHOOT,
        REST
    }
    public static ShootState shootState;


    public Shoot(ShootState state)
    {
        robot = Robot.getInstance();
        shootState = state;
        addRequirements(robot.shooter, robot.lift, robot.slotReader);
    }

    @Override
    public void initialize()
    {
        finished = false;
        timer.reset();
    }


    @Override
    public void execute()
    {
        switch (shootState)
        {
            case READY:
            {
                robot.shooter.setupShooters(robot.slotReader.getLockedSlotStatuses());
                robot.lift.ready();
                robot.shooter.setFlywheelVelocity(TARGET_VEL);

                
                finished = true;
                break;
            }
            case SHOOT:
            {
                robot.lift.shoot();

                timer.reset();
                shootState = ShootState.REST;

                break;
            }
            case REST:
            {
                if ((timer.milliseconds() >= 1000))
                {
                    robot.lift.rest();
                    robot.shooter.setFlywheelVelocity(REST_VEL);
                    robot.slotReader.ResetSlotStatuses();

                    finished = true;
                }
                break;
            }
        }
    }

    @Override
    public boolean isFinished()
    {return finished;}

}
