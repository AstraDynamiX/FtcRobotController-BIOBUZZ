package org.firstinspires.ftc.teamcode.Mechanisms.commands;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mathematics.Formulas; //ignore the error, it exists and it works
import org.firstinspires.ftc.teamcode.Mechanisms.test.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.test.Shooter;

import java.util.concurrent.TimeUnit;

public class Shoot extends CommandBase {
    private final Shooter.Ball_type[] balls = new Shooter.Ball_type[4];
    private final Robot robot;
    private ElapsedTime timer;
    private double maxTime = 1000;
    private ElapsedTime timer2;
    private double maxTime2 = 2000;



    public Shoot(Shooter.Ball_type ball1, Shooter.Ball_type ball2, Shooter.Ball_type ball3, Shooter.Ball_type ball4){
        robot = Robot.getInstance();
        this.balls[0] = ball1;
        this.balls[1] = ball2;
        this.balls[2] = ball3;
        this.balls[3] = ball4;

        addRequirements(robot.shooter, robot.slides);
    }

    public Shoot(Shooter.Ball_type[] balls) throws IllegalArgumentException{
        robot = Robot.getInstance();
        if (balls.length != 4)
        {
            throw new IllegalArgumentException("Array balls must have length 4!");
        }
        else
        {
            this.balls[0] = balls[0];
            this.balls[1] = balls[1];
            this.balls[2] = balls[2];
            this.balls[3] = balls[3];
        }

        addRequirements(robot.shooter, robot.slides);
    }

    @Override
    public void initialize(){
        robot.shooter.setSlots(balls[0], balls[1], balls[2], balls[3]);
        robot.shooter.setFlywheelVelocity(Formulas.computeShotPower(robot.drive.getRawPedroPose()));
        timer = new ElapsedTime();
        timer2 = new ElapsedTime();
        timer.reset();
    }

    @Override
    public void execute(){
        if (robot.shooter.isAtTargetVelocity(1e-3) || (timer.now(TimeUnit.MILLISECONDS)>maxTime)){
            robot.slides.up();
            timer2.reset();
        }
    }

    @Override
    public void end(boolean interrupeted){
        robot.shooter.setSlots(Shooter.Ball_type.BLOCKED, Shooter.Ball_type.BLOCKED, Shooter.Ball_type.BLOCKED, Shooter.Ball_type.BLOCKED);
        robot.slides.down();
    }

    @Override
    public boolean isFinished(){
        return timer2.now(TimeUnit.MILLISECONDS) > maxTime2;
    }
}
