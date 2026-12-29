package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.AbsoluteAnalogEncoder;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@TeleOp(name = "Basic Servo Test", group = "tests basic")
@Config
public class BasicServoTest extends OpMode
{
    private Servo servo1;
    private Servo servo2;
    private CRServoEx crServo;
    private AbsoluteAnalogEncoder crServoAngle;

    public static double servoPos1 = 0.5;


    @Override
    public void init()
    {
        servo1 = hardwareMap.get(Servo.class, "intakeAngle");
        /*crServoAngle = new AbsoluteAnalogEncoder(hardwareMap, "", 3.3, AngleUnit.RADIANS);
        crServo = new CRServoEx(hardwareMap, "");
        crServo.setRunMode(CRServoEx.RunMode.RawPower);
        crServo.setCachingTolerance(0.01);*/
    }

    @Override
    public void loop()
    {
        if (gamepad1.dpadDownWasPressed()) servoPos1 -= 0.05;
        if (gamepad1.dpadUpWasPressed()) servoPos1 += 0.05;

        telemetry.addData("SERVO 1", servoPos1);
        servo1.setPosition(servoPos1);

        /*if (gamepad1.right_trigger > 0.2) {crServo.set(gamepad1.right_trigger);}
        else {crServo.set(-gamepad1.left_trigger);}

        telemetry.addData("CR SERVO", Math.toDegrees(crServoAngle.getCurrentPosition()));*/
    }
}
