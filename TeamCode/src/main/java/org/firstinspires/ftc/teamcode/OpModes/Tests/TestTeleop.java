package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Mechanisms.test.*;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Config
@TeleOp(name = "TeleOp")
public class TestTeleop extends OpMode
{
    private Follower follower;
    public static Pose startingPose;
    private Robot robot = Robot.getInstance();
    GamepadEx gamepadEx1 = new GamepadEx(gamepad1);
    GamepadEx gamepadEx2 = new GamepadEx(gamepad2);
    public static int VEL;
    public static double MOTOR_MULTIPLIER = 1;
    public static double STRAFE_MULTIPLIER = 1;
    private boolean robotCentricDrive = false;


    @Override
    public void init()
    {
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);
        robot.initHasMovement();

        follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(startingPose == null ? new Pose() : startingPose);
        follower.update();

        telemetry.addData("BOOTED:", "");
    }

    @Override
    public void start(){
        follower.startTeleopDrive(true);
    }

    @Override
    public void loop() {
        follower.setTeleOpDrive(
                -gamepad1.left_stick_y * MOTOR_MULTIPLIER / (gamepad1.left_trigger+1),
                -gamepad1.left_stick_x * MOTOR_MULTIPLIER * STRAFE_MULTIPLIER / (gamepad1.left_trigger+1),
                -gamepad1.right_stick_x * MOTOR_MULTIPLIER / (gamepad1.left_trigger+1),
                robotCentricDrive
        );
        follower.update();


        if (gamepadEx1.getButton(GamepadKeys.Button.A)){
            robot.shooter.setFlywheelVelocity(VEL);
        }

        double y = -gamepad1.left_stick_y; // Y axis is inverted on gamepads
        double x = gamepad1.left_stick_x;
        double rx = gamepad1.right_stick_x;

        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;



        telemetry.addData("VEL: ", VEL);
    }

}
