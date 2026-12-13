package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

@Config
@TeleOp(name = "Intake TEST", group = "Test")
public class IntakeTest extends OpMode {
    public ServoEx servo;
    public MotorEx motor;
    public static double pow = 0;
    public static double pos = 0;

    public void init(){
        servo = new ServoEx(hardwareMap, "intakePos");
        motor = new MotorEx(hardwareMap, "intake");
        motor.setRunMode(Motor.RunMode.RawPower);
    }
    public void loop(){
        servo.set(pos);
        motor.set(pow);
        telemetry.addData("POS:", pos);
        telemetry.addData("POW:", pow);
    }
}
