package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@Configurable
@TeleOp(name = "SildeTest", group = "tests")
public class SlideTest extends OpMode
{
    public MotorEx slideMotor;

    @Override
    public void init(){
        slideMotor = new MotorEx(hardwareMap, "slide_m");
        slideMotor.setRunMode(Motor.RunMode.PositionControl);
        slideMotor.setPositionTolerance(10);
        slideMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        slideMotor.stopAndResetEncoder();
    }

    @Override
    public void loop(){
        if(gamepad1.a){slideMotor.setTargetPosition(1370);}
        if(gamepad1.b){slideMotor.setTargetPosition(0);}

        slideMotor.setPositionCoefficient(0.005);
        while (!slideMotor.atTargetPosition()) {
            slideMotor.set(0.5);
        }
        telemetry.addData("MOTOR Slide: ", slideMotor.getCurrentPosition());
        telemetry.addData("MOTOR Slide: ", slideMotor.encoder.getPosition());
    }
}
