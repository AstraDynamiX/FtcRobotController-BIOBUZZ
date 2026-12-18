package org.firstinspires.ftc.teamcode.Commands;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;

@Config
public class Shoot extends CommandBase
{
    private final Robot robot;
    private ElapsedTime timer = new ElapsedTime();
    public static double TARGET_VEL = 2500;
    public static double REST_VEL = 0;


    public enum ShootState
    {
        READY,
        SHOOT,
        REST
    }
    public ShootState shootState;


    public Shoot(ShootState state)
    {
        robot = Robot.getInstance();
        shootState = state;
        addRequirements(robot.shooter, robot.lift, robot.slotReader);
    }

    @Override
    public void initialize()
    {timer.reset();}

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

                timer.reset();
                this.shootState = ShootState.SHOOT;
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
                    robot.shooter.setFlywheelVelocity(REST_VEL);
                    robot.slotReader.ResetSlotStatuses();
                }
                break;
            }
        }
    }
}
