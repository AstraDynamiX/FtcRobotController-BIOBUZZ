package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@Config
@TeleOp (name = "Lift TEST", group = "Test")
public class LiftTest extends OpMode {
    public MotorEx liftMotor;
    public static int pos = 0;
    public static double pow;
    public static double tolerance = 10;
    public static volatile double kP = 0.01;

    @Override
    public void init() {
        liftMotor = new MotorEx(hardwareMap, "lift");
        liftMotor.setRunMode(Motor.RunMode.PositionControl);
        liftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        liftMotor.setPositionTolerance(15);
        liftMotor.setPositionCoefficient(kP);
    }

    @Override
    public void loop() {
        liftMotor.setPositionCoefficient(kP);
        liftMotor.setTargetPosition(pos);
        if(liftMotor.getCurrentPosition() - pos < -tolerance){
            liftMotor.set(pow);
        }else {
            liftMotor.set(0);
        }

        telemetry.addData("pos", liftMotor.getCurrentPosition());
    }
}
