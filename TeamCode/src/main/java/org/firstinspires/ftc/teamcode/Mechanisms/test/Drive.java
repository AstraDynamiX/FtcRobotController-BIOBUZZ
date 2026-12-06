package org.firstinspires.ftc.teamcode.Mechanisms.test;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.teamcode.Mathematics.Formulas;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class Drive extends SubsystemBase {

    private Follower follower;

    public Drive (HardwareMap hardwareMap){
        follower = Constants.create(hardwareMap);
    }
    public void initialize(Pose startPose){
        follower.setPose(startPose);
    }
    public void driveRobotCentric(double forward, double lateral, double turn){
        ManualDrive.driveOrHold(
                follower,
                forward,
                lateral,
                turn
        );
        follower.update(); ///HAS UPDATE
    }
    public void driveFieldCentric(double y1, double x1, double x2){
        DrivePowers powers = ManualDrive.fieldCentric(
                y1,
                x1,
                x2,
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
        follower.update(); ///HAS UPDATE
    }
    public Pose getRawPedroPose(){
        return follower.pose();
    }
}