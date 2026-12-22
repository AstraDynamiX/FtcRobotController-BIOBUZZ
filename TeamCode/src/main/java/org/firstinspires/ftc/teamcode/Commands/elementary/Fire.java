package org.firstinspires.ftc.teamcode.Commands.elementary;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

public class Fire extends CommandBase {
    private Robot robot;
    private double targetVel;
    private Pose robotPose;
    private ElapsedTime timer;
    private boolean finished = false;

    public Fire(double targetVel){
        this.robot = Robot.getInstance();
        this.targetVel = targetVel;
        this.finished = false;

        addRequirements(robot.shooter, robot.lift);
    }

    public Fire(Pose pose) throws UnsupportedOperationException{
        this.robotPose = pose;
        throw new UnsupportedOperationException("This instantiation is not currently possible!");
    }

    public void initialize(){
        robot.shooter.setFlywheelVelocity(targetVel);
        timer = new ElapsedTime();
        timer.reset();
    }

    public void execute(){
        if(timer.milliseconds()>1000){
            robot.lift.shoot();
            finished = true;
        }
    }


    public void end(boolean interrupted){
        if(!interrupted){
            //robot.shooter.deactivate();
        }
    }

    @Override
    public boolean isFinished() {
        return finished;
    }
}
