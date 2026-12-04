package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

@TeleOp(group = "tests")
public class FlywheelTest extends OpMode
{
    private MotorEx leftFlywheel;
    private MotorEx rightFlywheel;
    private ServoEx shooterSupport;

    private double speed = 0;
    private double angle = 0.5;

    @Override
    public void init()
    {
        leftFlywheel = initMotor(hardwareMap, true, "leftFlywheel",
                4, 0.5, 0);
        rightFlywheel = initMotor(hardwareMap, false, "rightFlywheel",
                4, 0.5, 0);
        shooterSupport = new ServoEx(hardwareMap, "shooterSupport");
        shooterSupport.set(0.5);
    }

    private MotorEx initMotor(
            HardwareMap hwMap, boolean inverted, String name,
            double kp, double ki, double kd
    )
    {
        MotorEx motor;
        motor = new MotorEx(hwMap, name, Motor.GoBILDA.BARE);
        motor.setRunMode(MotorEx.RunMode.VelocityControl);
        motor.setVeloCoefficients(kp, ki, kd);
        motor.setInverted(inverted);
        return motor;
    }
    @Override
    public void loop()
    {
        if (gamepad1.leftBumperWasPressed()) speed = 0;
        if (gamepad1.rightBumperWasPressed()) speed = 1400;
        if (gamepad1.dpadDownWasPressed()) speed -= 20;
        if (gamepad1.dpadUpWasPressed()) speed += 20;

        if (gamepad1.bWasPressed()) angle += 0.025;
        if (gamepad1.aWasPressed()) angle -= 0.025A;


        telemetry.addData("TARGET SPEED", speed);
        telemetry.addData("LEFT  FLYWHEEL SPEED", leftFlywheel.getVelocity());
        telemetry.addData("RIGHT FLYWHEEL SPEED", rightFlywheel.getVelocity());
        telemetry.addData("SHOOTER SUPPORT TARGET ANGLE", angle);

        leftFlywheel.setVelocity(speed);
        rightFlywheel.setVelocity(speed);
        shooterSupport.set(angle);
    }
}

