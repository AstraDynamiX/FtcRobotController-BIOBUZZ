package org.firstinspires.ftc.teamcode.Commands.elementary;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import java.util.concurrent.TimeUnit;

@Config
public class SimpleShoot extends CommandBase {
    private Robot robot;
    private ElapsedTime timer;
    private ElapsedTime timer2;
    public double vel;
    public static double REST_VELOCITY = 1500;

    public SimpleShoot(double Vel){
        robot = Robot.getInstance();
        vel = Vel;
        addRequirements(robot.shooter, robot.lift);
    }

    @Override
    public void initialize(){
        robot.shooter.setFlywheelVelocity(vel);
        robot.lift.rest();
        robot.shooter.setupShooters(robot.slotReader.getLockedSlotStatuses());
        timer = new ElapsedTime();
        timer.reset();
    }

    @Override
    public void execute(){
        if(timer != null && timer.milliseconds()>4000){
            robot.lift.shoot();
            timer2 = new ElapsedTime();
            timer2.reset();
        }
    }

    @Override
    public void end(boolean interrupted)
    {robot.shooter.setFlywheelVelocity(REST_VELOCITY);
        robot.lift.rest();
    }

    @Override
    public boolean isFinished()
    {return timer2!=null && timer2.now(TimeUnit.MILLISECONDS)>500;}


}
