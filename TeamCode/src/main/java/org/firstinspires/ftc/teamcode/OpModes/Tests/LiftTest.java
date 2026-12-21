package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp (group = "tests")
@Disabled
public class LiftTest extends OpMode
{
    public MotorEx liftMotor;
    public static int pos = 0;
    public static double pow = 0.4;

    @Override
    public void init()
    {
        liftMotor = new MotorEx(hardwareMap, "lift", Motor.GoBILDA.RPM_312);
        liftMotor.setRunMode(Motor.RunMode.PositionControl);
        liftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        liftMotor.setPositionTolerance(10);
        liftMotor.setPositionCoefficient(0.02);
    }

    @Override
    public void loop()
    {
        if (gamepad1.dpadUpWasPressed()) pos += 20;
        if (gamepad1.dpadDownWasPressed()) pos -= 20;
        liftMotor.setTargetPosition(pos);

        if(gamepad1.a){liftMotor.stopAndResetEncoder();}

        if (liftMotor.atTargetPosition()) {liftMotor.set(0);}
        else {liftMotor.set(pow);}

        telemetry.addData("TARGET POS", pos);
        telemetry.addData("CURRENT POS", liftMotor.getCurrentPosition());
    }
}
