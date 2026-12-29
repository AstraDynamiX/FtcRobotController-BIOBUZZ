package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

@TeleOp(name = "TEST Move", group = "test")
public class TESTMove extends CommandOpMode {
    private Robot robot;

    public void initialize(){
        robot = robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);
        robot.start();

        register(robot.drive);
    }

    public void run(){
        robot.drive.driveRobotCentric(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        CommandScheduler.getInstance().run();
        robot.drive.follower.update();
    }
}
