package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

@TeleOp(group = "tests basic")
@Disabled
public class MotorAndServoTest extends OpMode
{
    private MotorEx motor1;
    private MotorEx motor2;
    private ServoEx servo;

    private double speed = 0;
    private double angle = 0.5;
    private boolean flywheelMode = false;
    private boolean motor2Enabled = false;

    @Override
    public void init()
    {
        motor1 = initMotor(hardwareMap, true, "intake",
                4, 0.5, 0);
        motor2 = initMotor(hardwareMap, false, "rfWheel",
                4, 0.5, 0);
        servo = new ServoEx(hardwareMap, "intakeAngle");
    }

    private MotorEx initMotor(
            HardwareMap hwMap, boolean inverted, String name,
            double kp, double ki, double kd
    )
    {
        MotorEx motor;
        motor = new MotorEx(hwMap, name, Motor.GoBILDA.RPM_435);
        motor.setRunMode(MotorEx.RunMode.VelocityControl);
        motor.setVeloCoefficients(kp, ki, kd);
        motor.setInverted(inverted);
        return motor;
    }

    @Override
    public void loop()
    {
        if (gamepad1.shareWasPressed()) {flywheelMode = !flywheelMode;}
        if (gamepad1.optionsWasPressed()) {motor2Enabled = !motor2Enabled;}

        if (flywheelMode)
        {
            if (gamepad1.leftBumperWasPressed()) speed = 0;
            if (gamepad1.rightBumperWasPressed()) speed = 1400;
            if (gamepad1.dpadDownWasPressed()) speed -= 20;
            if (gamepad1.dpadUpWasPressed()) speed += 20;

            telemetry.addData("TARGET SPEED", speed);

            motor1.setVelocity(speed);
            if (motor2Enabled) {motor2.setVelocity(speed);}
        }
        else
        {
            motor1.set(-gamepad1.left_stick_y);
            motor2.set(-gamepad1.right_stick_y);
        }

        telemetry.addData("MOTOR 1 SPEED", motor1.getVelocity());
        if (motor2Enabled) {telemetry.addData("MOTOR 2 SPEED", motor2.getVelocity());}

        if (gamepad1.yWasPressed()) angle += 0.025;
        if (gamepad1.aWasPressed()) angle -= 0.025;
        telemetry.addData("SERVO TARGET ANGLE", angle);
        servo.set(angle);
    }

}

