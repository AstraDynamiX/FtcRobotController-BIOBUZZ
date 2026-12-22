package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.Commands.elementary.SetShooterServo;
import org.firstinspires.ftc.teamcode.Commands.elementary.SimpleShoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@Autonomous(name = "Last")
public class Red2LR extends CommandOpMode {

    private Robot robot;
    private ElapsedTime timer;
    private ElapsedTime timer2;

    @Override
    public void initialize(){
        robot =  Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.AUTO);

        register(
                robot.drive,
                robot.intake,
                robot.lift,
                robot.shooter,
                robot.slotReader
        );
        timer = new ElapsedTime();
        timer2 = new ElapsedTime();
    }

    @Override
    public void preRun(){
        timer.reset();
        timer2.reset();
    }

    @Override
    public void run(){
        if(timer.milliseconds() < 2000){
            robot.drive.driveRobotCentric(0.4, 0, 0);
            timer2.reset();
        }
        if(timer2.milliseconds() > 500 && timer2.milliseconds() < 600){
            new MotorEx(hardwareMap, "lfWheel").setRunMode(Motor.RunMode.RawPower).set(-0.2);
        }
        CommandScheduler.getInstance().run();
        robot.drive.follower.update();
    }


}