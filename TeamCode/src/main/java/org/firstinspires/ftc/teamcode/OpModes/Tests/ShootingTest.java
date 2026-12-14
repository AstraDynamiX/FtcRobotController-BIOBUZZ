package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp(name = "ShootingTest")
public class ShootingTest extends OpMode {

    public MotorEx flywheelLeft;
    public MotorEx flywheelRight;

    public static double kP = 0.01;
    public static double kI = 0;
    public static double kD = 0;
    PIDController pid = new PIDController(kP, kI, kD);
    public static double targetVelocity = 0.5;

    @Override
    public void init(){
        flywheelLeft = new MotorEx(hardwareMap, "flywheelLeft");
        flywheelRight = new MotorEx(hardwareMap, "flywheelRight");
        pid.reset();
    }

    @Override
    public void loop(){
        if(gamepad1.a){
            pid = new PIDController(kP, kI, kD);
            pid.reset();
        }
        //3:4 geared down
        double power = pid.calculate(targetVelocity, flywheelLeft.getVelocity()/4500);
        flywheelLeft.set(power);
        flywheelRight.set(-power);
        telemetry.addData("power: ", power);
        telemetry.addData("velo: ", flywheelLeft.getVelocity());
        telemetry.addData("target velocity: ", targetVelocity);
        telemetry.update();
    }
}
