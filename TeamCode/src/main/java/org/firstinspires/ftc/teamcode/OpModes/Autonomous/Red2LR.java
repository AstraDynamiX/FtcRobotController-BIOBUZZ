package org.firstinspires.ftc.teamcode.OpModes.Autonomous;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.Commands.elementary.SetShooterServo;
import org.firstinspires.ftc.teamcode.Commands.elementary.SimpleShoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@Autonomous(name = "Last")
public class Red2LR extends CommandOpMode {

    private Robot robot;

    @Override
    public void initialize(){
        robot =  Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.AUTO);

        register(
                robot.drive,
                robot.intake,
                robot.lift,
                robot.shooter,
                robot.slotReader
        );
    }

    @Override
    public void preRun(){
        robot.start(PoseFactory.degrees().of(8.7913, 134.2317, 90));
        schedule(new SequentialCommandGroup(
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, path1(), true)
                        //new SetShooterServo(0, SlotReader.SlotStatus.POLLEN),
                        //new SetShooterServo(1, SlotReader.SlotStatus.POLLEN),
                        //new SetShooterServo(2, SlotReader.SlotStatus.POLLEN),
                        //new SetShooterServo(3, SlotReader.SlotStatus.POLLEN)
                ),
                new SimpleShoot(2500),
                new FollowPathCommand(robot.drive.follower, path2())
        ));
    }

    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        robot.drive.follower.update();
    }



    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(8.7913, 134.2317, 90);
    private final Pose path1 = poseFactory.of(58, 124, 90);
    private final Pose path1Control1 = poseFactory.of(8.7913, 94, 0);
    private final Pose path1Control2 = poseFactory.of(58, 94, 0);
    private final Pose point2Start = poseFactory.of(58, 124, 90);
    private final Pose point2 = poseFactory.of(5.7683, 124, 90);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1Control2, path1).tangent();
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }
}