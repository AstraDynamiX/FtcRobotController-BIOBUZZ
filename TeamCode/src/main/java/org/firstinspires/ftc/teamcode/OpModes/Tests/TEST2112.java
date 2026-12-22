package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Mechanisms.simple.SimpleShooter;
import org.firstinspires.ftc.teamcode.Mechanisms.simple.SimpleDrive;

public class TEST2112 extends OpMode {
    private SimpleDrive drive;
    private SimpleShooter shooter;

    public void init(){
        shooter = new SimpleShooter(hardwareMap);
        drive = new SimpleDrive(hardwareMap);
    }

    public void start(){
        shooter.initialize();
        drive.initialize();
    }

    @Override
    public void loop() {
        drive.PowerMecanum(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        shooter.setFlywheelVelocity(5800);
    }
}
