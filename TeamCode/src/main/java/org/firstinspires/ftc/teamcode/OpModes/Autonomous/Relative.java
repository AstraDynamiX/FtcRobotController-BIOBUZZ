package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.Commands.elementary.SimpleShoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

@Autonomous(name = "Relative")
public class Relative extends CommandOpMode {

    private Robot robot;

    @Override
    public void initialize(){
        super.reset();
        robot =  Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.AUTO);
        register(
                robot.drive,
                robot.shooter,
                robot.intake,
                robot.lift,
                robot.flowerRamp,
                robot.slotReader
        );
    }

    @Override
    public void preRun(){
        robot.start(start);
        robot.lift.shoot();
        schedule(
                new FollowPathCommand(robot.drive.follower, path1()),
                new WaitCommand(100000000),
                new SimpleShoot(2000)
        );
    }

    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        robot.drive.follower.update();


        TelemetryPacket packet = new TelemetryPacket();
        packet.put("POSE X", robot.drive.follower.pose().x());
        packet.put("POSE Y", robot.drive.follower.pose().y());
        packet.put("POSE Heading", robot.drive.follower.pose().heading());
    }

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(0, 0, 90);
    private final Pose path1 = poseFactory.of(0, 100, 90);

    public Path path1() {
        return Paths.line(start, path1).tangent();
    }


}
