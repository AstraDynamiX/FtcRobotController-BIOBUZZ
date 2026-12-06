package org.firstinspires.ftc.teamcode.Mechanisms.commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Mechanisms.test.Robot;

public class DriveTo extends SubsystemBase {
    private Robot robot;
    private final Pose targetPose;

    public DriveTo(Pose targetPose){
        this.targetPose = targetPose;
    }
}
