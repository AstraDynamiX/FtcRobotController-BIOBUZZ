package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@TeleOp(name = "TEST pollen")
@Disabled
public class SetupForPollen extends OpMode {
    private Robot robot;

    @Override
    public void init(){
        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);
        //robot.start();
    }

    @Override
    public void loop(){
        robot.shooter.setupShooters(new SlotReader.SlotStatus[]
                {SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN, SlotReader.SlotStatus.POLLEN});
    }
}
