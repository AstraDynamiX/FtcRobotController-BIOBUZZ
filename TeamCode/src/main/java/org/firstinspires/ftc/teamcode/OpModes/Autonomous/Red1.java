package org.firstinspires.ftc.teamcode.OpModes.Autonomous;


import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

@Autonomous(name = "RED1")
public class Red1 extends CommandOpMode
{
    /*
    * This is a sample auto for us as single team on the field
    * it considers that there are no other robots on our side of the field
    * and that our alliance partner only parks
    *
    * ESTIMATED TIME: ~27 seconds
    *
    * https://visualizer.pedropathing.com/
    * */

    public Robot robot;


    @Override
    public void initialize()
    {
        super.reset(); //resets the CommandScheduler
        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);

        register( //all subsystems
                robot.drive
                //robot.intake
                //robot.lift,
                //robot.shooter,
                //robot.flowerMechanism,
                //robot.camera
        );

        schedule(new SequentialCommandGroup(
                //new CancelCommand(),
                //new Shoot(Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, getFlower1())
                        //new SetIntake(SetIntake.INTAKING_STATE.FLOWER)
                ),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, gotoUpShootingPos())
                        //new SetIntake(SetIntake.INTAKING_STATE.REST)
                ),
                //new Shoot(Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, getFlower2())
                        //new SetIntake(SetIntake.INTAKING_STATE.FLOWER)
                ),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, gotoShootingPosUp2())
                        //new SetIntake(SetIntake.INTAKING_STATE.REST)
                ),
                new FollowPathCommand(robot.drive.follower, gotoGetLine()),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, gotoGetLine2())
                        //new SetIntake(SetIntake.INTAKING_STATE.POLEN_ONLY)
                ),
                new FollowPathCommand(robot.drive.follower, gotoShootingPosDown())
                //new Shoot(Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN),
                //new CancelCommand()
        ));
    }

    @Override
    public void preRun()
    {
        robot.start(new Pose(0, 0, 0));
    }

    @Override
    public void run()
    {
        schedule(new SequentialCommandGroup(
                //new CancelCommand(),
                //new Shoot(Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, getFlower1())
                        //new SetIntake(SetIntake.INTAKING_STATE.FLOWER)
                ),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, gotoUpShootingPos())
                        //new SetIntake(SetIntake.INTAKING_STATE.REST)
                ),
                //new Shoot(Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, getFlower2())
                        //new SetIntake(SetIntake.INTAKING_STATE.FLOWER)
                ),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, gotoShootingPosUp2())
                        //new SetIntake(SetIntake.INTAKING_STATE.REST)
                ),
                new FollowPathCommand(robot.drive.follower, gotoGetLine()),
                new ParallelCommandGroup(
                        new FollowPathCommand(robot.drive.follower, gotoGetLine2())
                        //new SetIntake(SetIntake.INTAKING_STATE.POLEN_ONLY)
                ),
                new FollowPathCommand(robot.drive.follower, gotoShootingPosDown())
                //new Shoot(Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN, Shooter.Ball_type.POLEN),
                //new CancelCommand()
        ));

        ///* THIS IS HIGHLY IMPORTANT *\\\
        /// DO NOT DELETE ANYTHING IN run() AFTER THIS COMMENT
        CommandScheduler.getInstance().run();
        robot.drive.follower.update();
    }






    ///ignore bellow this line
    ///there are only pedro path definitions

    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startPose = poseFactory.of(57, 9.1, 270);
    private final Pose getFlower1 = poseFactory.of(9.1092, 46.0677, 180);
    private final Pose getFlower1Control1 = poseFactory.of(60.4242, 44.4446, 0);
    private final Pose gotoUpShootingPosStart = poseFactory.of(9.1092, 46.0677, 180);
    private final Pose gotoUpShootingPos = poseFactory.of(62.4789, 134.3208, 90);
    private final Pose gotoUpShootingPosControl1 = poseFactory.of(49.4791, 56.4675, 0);
    private final Pose gotoUpShootingPosControl2 = poseFactory.of(0, 133.7102, 0);
    private final Pose gotoUpShootingPosControl3 = poseFactory.of(56.7955, 92.9016, 0);
    private final Pose getFlower2Start = poseFactory.of(62.4789, 134.3208, 90);
    private final Pose getFlower2 = poseFactory.of(46.7355, 131.5582, 90);
    private final Pose getFlower2Control1 = poseFactory.of(55.5835, 93.3072, 0);
    private final Pose gotoShootingPosUp2Start = poseFactory.of(46.7355, 131.5582, 90);
    private final Pose gotoShootingPosUp2 = poseFactory.of(62.1603, 133.859, 90);
    private final Pose gotoShootingPosUp2Control1 = poseFactory.of(55.4696, 106.0538, 0);
    private final Pose gotoGetLine = poseFactory.of(8.8442, 26.0424, 270);
    private final Pose gotoGetLineControl1 = poseFactory.of(71.5436, 102.2809, 0);
    private final Pose gotoGetLineControl2 = poseFactory.of(5.4787, 115.7136, 0);
    private final Pose gotoGetLineControl3 = poseFactory.of(39.1208, 60.9209, 0);
    private final Pose gotoGetLineControl4 = poseFactory.of(37.2475, 28.7823, 0);
    private final Pose gotoGetLineSegment2Start = poseFactory.of(8.8442, 26.0424, 90);
    private final Pose gotoGetLineSegment2End = poseFactory.of(8.8442, 26.0424, 270);
    private final Pose gotoGetLine2Start = poseFactory.of(8.8442, 26.0424, 270);
    private final Pose gotoGetLine2 = poseFactory.of(8.4871, 9.4115, 270);
    private final Pose gotoShootingPosDownStart = poseFactory.of(8.4871, 9.4115, 270);
    private final Pose gotoShootingPosDown = poseFactory.of(56.879, 9.2951, 270);
    private final Pose gotoShootingPosDownControl1 = poseFactory.of(36.604, 32.1352, 0);

    public Path getFlower1() {
        return Paths.curve(startPose, getFlower1Control1, getFlower1).linear(startPose, getFlower1);
    }

    public Path gotoUpShootingPos() {
        return Paths.curve(gotoUpShootingPosStart, gotoUpShootingPosControl1, gotoUpShootingPosControl2, gotoUpShootingPosControl3, gotoUpShootingPos).linear(gotoUpShootingPosStart, gotoUpShootingPos);
    }

    public Path getFlower2() {
        return Paths.curve(getFlower2Start, getFlower2Control1, getFlower2).linear(getFlower2Start, getFlower2);
    }

    public Path gotoShootingPosUp2() {
        return Paths.curve(gotoShootingPosUp2Start, gotoShootingPosUp2Control1, gotoShootingPosUp2).linear(gotoShootingPosUp2Start, gotoShootingPosUp2);
    }

    public Path gotoGetLine() {
        return Paths.curve(gotoShootingPosUp2, gotoGetLineControl1, gotoGetLineControl2, gotoGetLineControl3, gotoGetLineControl4, gotoGetLine).heading(Interpolator.piecewise().until(0.5373, Interpolator.tangent.reverse()).until(1, Interpolator.linear(gotoGetLineSegment2Start, gotoGetLineSegment2End)));
    }

    public Path gotoGetLine2() {
        return Paths.line(gotoGetLine2Start, gotoGetLine2).linear(gotoGetLine2Start, gotoGetLine2);
    }

    public Path gotoShootingPosDown() {
        return Paths.curve(gotoShootingPosDownStart, gotoShootingPosDownControl1, gotoShootingPosDown).linear(gotoShootingPosDownStart, gotoShootingPosDown);
    }
}
