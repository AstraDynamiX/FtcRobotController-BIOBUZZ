package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Commands.elementary.SimpleShoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.simple.Shooter;
import org.firstinspires.ftc.teamcode.Mechanisms.simple.SimpleDrive;

@TeleOp(name = "Test 112", group = "test")
@Config
@Disabled
public class TEST2112 extends CommandOpMode {
    private Robot robot;
    public static double Vel;

    public void initialize(){
        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.AUTO);
        register(
                robot.shooter,
                robot.drive,
                robot.lift
        );
    }

    public void preRun(){
        robot.start();
    }

    public void run(){
        if (gamepad1.circleWasReleased()){
            robot.lift.shoot();
        }
        if (gamepad1.dpadDownWasPressed()){
            Vel-=20;
        }
        if (gamepad1.dpadUpWasPressed()){
            Vel+=20;
        }

        robot.shooter.setFlywheelVelocity(Vel);

        CommandScheduler.getInstance().run();

        TelemetryPacket packet = new TelemetryPacket();
        packet.put("VEL", Vel);
        packet.put("Real Velocity", robot.shooter.getVelocity());
        FtcDashboard dashboard = FtcDashboard.getInstance();
        dashboard.sendTelemetryPacket(packet);

        telemetry.addData("Target Velocity: ", Vel);
        telemetry.addData("Real Velocity: ", robot.shooter.getVelocity());
    }
}
