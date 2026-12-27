package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@TeleOp(name = "Shooter Setup", group = "Setup")
public class ShooterSetupTest extends OpMode
{
    private Robot robot;

    @Override
    public void init()
    {
        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);
        robot.start();
    }

    @Override
    public void loop()
    {
        robot.shooter.setupShooters(
                new SlotReader.SlotStatus[]
                        {SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN}
        );
        sendAllTelemetry();
    }

    public void sendAllTelemetry()
    {
        TelemetryPacket packet = new TelemetryPacket();
        packet.put("Ramp 0", robot.shooter.ramp0.get());
        packet.put("Ramp 1", robot.shooter.ramp1.get());
        packet.put("Ramp 2", robot.shooter.ramp2.get());
        packet.put("Ramp 3", robot.shooter.ramp3.get());
        FtcDashboard dash = FtcDashboard.getInstance();
        dash.sendTelemetryPacket(packet);

        telemetry.addData("Ramp 0", robot.shooter.ramp0.get());
        telemetry.addData("Ramp 1", robot.shooter.ramp1.get());
        telemetry.addData("Ramp 2", robot.shooter.ramp2.get());
        telemetry.addData("Ramp 3", robot.shooter.ramp3.get());
        telemetry.update();
    }
}
