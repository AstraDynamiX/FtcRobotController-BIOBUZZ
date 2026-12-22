package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.ConditionalCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.Commands.SetFrontState;
import org.firstinspires.ftc.teamcode.Commands.elementary.SetShooterServo;
import org.firstinspires.ftc.teamcode.Commands.elementary.SimpleShoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

public class Re2_v2 extends CommandOpMode {
    private Robot robot;

    @Override
    public void initialize(){
        robot =  Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.AUTO);
    }

    @Override
    public void preRun(){
        robot.start(start);
        schedule(new SequentialCommandGroup(
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, path1(), true),
                        new SetShooterServo(0, SlotReader.SlotStatus.POLLEN),
                        new SetShooterServo(1, SlotReader.SlotStatus.POLLEN),
                        new SetShooterServo(2, SlotReader.SlotStatus.POLLEN),
                        new SetShooterServo(3, SlotReader.SlotStatus.POLLEN)
                ),
                new SimpleShoot(2500),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, path2()),
                        new SetFrontState(SetFrontState.FrontState.FLOWER)
                ),
                new FollowPathCommand(robot.drive.follower, path3()),
                new SetFrontState(SetFrontState.FrontState.INTAKE_ALL),
                new FollowPathCommand(robot.drive.follower, path4())
        ));
    }







    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(8.7913, 134.2317, 90);
    private final Pose path1 = poseFactory.of(58, 124, 90);
    private final Pose path1Control1 = poseFactory.of(8.7913, 94, 0);
    private final Pose path1Control2 = poseFactory.of(58, 94, 0);
    private final Pose point2Start = poseFactory.of(58, 124, 90);
    private final Pose point2 = poseFactory.of(46, 124, 90);
    private final Pose point2Control1 = poseFactory.of(51.8084, 103.7398, 0);
    private final Pose point3 = poseFactory.of(46, 110, 90);
    private final Pose point4Start = poseFactory.of(46, 110, 90);
    private final Pose point4 = poseFactory.of(8, 110, 90);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1Control2, path1).tangent();
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).reverseTangent();
    }

    public Path path4() {
        return Paths.line(point4Start, point4).linear(point4Start, point4);
    }
}
