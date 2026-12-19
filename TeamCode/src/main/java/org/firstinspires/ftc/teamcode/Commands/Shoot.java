package org.firstinspires.ftc.teamcode.Commands;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;

public class Shoot extends CommandBase
{
    private final Robot robot;
    private ElapsedTime timer = new ElapsedTime();
    public static double TARGET_VEL = 2300;
    public static double REST_VEL = 1000;
    public static int counter = 0;
    public static int counter2 = 0;
    public static int counter3 = 0;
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
        timer = new ElapsedTime();
        this.finished = false;
        counter++;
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
                counter2++;
                this.shootState = ShootState.SHOOT;
                break;
            }
            case SHOOT:
            {
                if (robot.shooter.isAtTargetVelocity() || (timer.milliseconds() > 4000))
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
                    finished = true;
                    timer.reset();
                    counter3++;
                }
                break;
            }
        }
    }

    public boolean isFinished()
    {
        return this.finished;
    }

    public void end(boolean interrupted){
        robot.lift.rest();
        robot.shooter.setFlywheelVelocity(REST_VEL);
        robot.slotReader.ResetSlotStatuses();
    }
}
