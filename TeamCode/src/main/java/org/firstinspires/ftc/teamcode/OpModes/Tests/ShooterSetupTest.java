package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@TeleOp(group = "tests")
public class ShooterSetupTest extends OpMode
{
    private Robot robot;

    @Override
    public void init()
    {
        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);
        robot.start(new Pose(0, 0, 0));
    }

    @Override
    public void loop()
    {
        robot.shooter.setupShooters(new SlotReader.SlotStatus[]
        {SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN});
    }
}
