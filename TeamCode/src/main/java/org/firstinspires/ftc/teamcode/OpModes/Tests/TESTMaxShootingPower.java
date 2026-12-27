package org.firstinspires.ftc.teamcode.OpModes.Tests;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp(name = "TEST Max Shooting Power", group = "test")
@Disabled
public class TESTMaxShootingPower extends OpMode {

    private MotorEx flywheelLeftMotor;
    private MotorEx flywheelRightMotor;

    private double maxVelocity = 0;
    private double maxCorrectedVelocity = 0;
    private double maxAcceleration = 0;

    @Override
    public void init(){
        flywheelLeftMotor = new MotorEx(hardwareMap, "flywheelLeft");
        flywheelRightMotor = new MotorEx(hardwareMap, "flywheelRight");
        flywheelLeftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        flywheelRightMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        flywheelRightMotor.setInverted(false);
        flywheelLeftMotor.setInverted(true);

        flywheelRightMotor.setRunMode(Motor.RunMode.RawPower);
        flywheelLeftMotor.setRunMode(Motor.RunMode.RawPower);
    }

    @Override
    public void loop(){
        flywheelRightMotor.set(1);
        flywheelLeftMotor.set(1);

        if(maxVelocity<flywheelRightMotor.getVelocity()){
            maxVelocity = flywheelRightMotor.getVelocity();
        }
        if(maxCorrectedVelocity<flywheelRightMotor.getCorrectedVelocity()){
            maxVelocity = flywheelRightMotor.getCorrectedVelocity();
        }
        if(maxAcceleration<flywheelRightMotor.getAcceleration()){
            maxAcceleration = flywheelRightMotor.getAcceleration();
        }


        TelemetryPacket packet = createPacket();
        FtcDashboard dashboard = FtcDashboard.getInstance();
        dashboard.sendTelemetryPacket(packet);
    }

    @NonNull
    private TelemetryPacket createPacket() {
        TelemetryPacket packet = new TelemetryPacket();
        packet.put("Right Flywheel Velocity", flywheelRightMotor.getVelocity());
        packet.put("Right Flywheel Corrected Velocity", flywheelRightMotor.getCorrectedVelocity());
        packet.put("Right Flywheel Acceleration", flywheelRightMotor.getAcceleration());

        packet.put("Left Flywheel Velocity", flywheelLeftMotor.getVelocity());
        packet.put("Left Flywheel Corrected Velocity", flywheelLeftMotor.getCorrectedVelocity());
        packet.put("Left Flywheel Acceleration", flywheelLeftMotor.getAcceleration());

        packet.put("Maximum Acceleration", maxAcceleration);
        packet.put("Maximum Velocity", maxVelocity);
        packet.put("Maximum Corrected Velocity", maxCorrectedVelocity);
        return packet;
    }
}
