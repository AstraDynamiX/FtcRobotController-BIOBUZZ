package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.PerpetualCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.gamepad.SlewRateLimiter;

import org.firstinspires.ftc.teamcode.Commands.SetFlower;
import org.firstinspires.ftc.teamcode.Commands.SetFrontState;
import org.firstinspires.ftc.teamcode.Commands.Shoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp")
@Config
public class TeleOp extends CommandOpMode
{
    public Robot robot;
    public ElapsedTime timer;

    // Init loop booleans
    private boolean redAlliance = false;
    private boolean confirmed = false;
    private boolean isFtcDashboardEnabled = true;

    GamepadEx driver1;
    GamepadEx driver2;

    private boolean fieldCentric = false;
    private boolean isShootingReady = false;


    @Override
    public void initialize()
    {
        super.reset();

        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);

        register(
                robot.drive,
                robot.intake,
                robot.lift,
                robot.shooter,
                robot.flowerRamp,
                //robot.camera,
                robot.slotReader
        );

        driver1 = new GamepadEx(gamepad1)
                .setJoystickSlewRateLimiters(
                        new SlewRateLimiter(4.0), // left stick x
                        new SlewRateLimiter(4.0), // left stick y
                        new SlewRateLimiter(8.0), // right stick x (turning can respond faster)
                        null                      // right stick y (not limited)
                );

        robot.drive.setDefaultCommand(
                new PerpetualCommand(
                new InstantCommand(
                        ()-> {robot.drive.driveFieldCentric(
                                driver1.getLeftY(),
                                driver1.getLeftX(),
                                driver1.getRightX() * 0.7
                        );},
                        robot.drive
                )
        ));
    }

    /*@Override
    public void initialize_loop()
    {
        if (confirmed)
        {telemetry.addData("CONFIRMED", (redAlliance) ? "red" : "blue");}
        else
        {
            if (driver1.wasJustPressed(GamepadKeys.Button.CIRCLE))
            {redAlliance = !redAlliance;}

            if (driver1.wasJustPressed(GamepadKeys.Button.CROSS))
            {confirmed = true;}

            telemetry.addData("", "() - change alliance, X - confirm");
            telemetry.addData("ALLIANCE", (redAlliance) ? "red" : "blue");
        }
    }*/

    @Override
    public void preRun()
    {
        timer = new ElapsedTime();
        robot.start(new Pose(0, 0, 0));
    }

    @Override
    public void run()
    {
        // Drive
        if (gamepad1.optionsWasPressed()) {fieldCentric = !fieldCentric;}
        if (fieldCentric)
        {robot.drive.driveFieldCentric(driver1.getLeftY(), -driver1.getLeftX(), -driver1.getRightX());}
        else {robot.drive.driveRobotCentric(driver1.getLeftY(), -driver1.getLeftX(), -driver1.getRightX());}

        // Front state
        if (gamepad1.triangleWasPressed())
        {schedule(new SetFrontState(SetFrontState.FrontState.REST));}

        if (gamepad1.crossWasPressed())
        {schedule(new SetFrontState(SetFrontState.FrontState.INTAKE_ALL));}

        if (gamepad1.squareWasPressed())
        {schedule(new SetFrontState(SetFrontState.FrontState.LOCK_BALLS_IN));}

        if (gamepad1.circleWasPressed())
        {schedule(new SetFrontState(SetFrontState.FrontState.FLOWER));}

        if(gamepad1.leftBumperWasPressed())
        {schedule(new SetFrontState(SetFrontState.FrontState.OUTTAKE));}

        if(gamepad2.circleWasPressed())
        {schedule(new SetFrontState(SetFrontState.FrontState.POLLEN_ONLY));}

        // Slot correction
        boolean[] dpadKeys = new boolean[]
        {
                gamepad2.dpadUpWasPressed(),
                gamepad2.dpadRightWasPressed(),
                gamepad2.dpadDownWasPressed(),
                gamepad2.dpadLeftWasPressed()
        };
        for (int i = 0; i < 4; i++)
        {
            if (dpadKeys[i])
            {robot.slotReader.CorrectSlotStatus(i);}
        }

        // Shooting
        if (gamepad1.rightBumperWasPressed())
        {
            if (isShootingReady)
            {schedule(new Shoot(Shoot.ShootState.SHOOT));}
            else {schedule(new Shoot(Shoot.ShootState.READY));}

            isShootingReady = !isShootingReady;
        }

        // Telemetry
        telemetry.update();
        TelemetryPacket packet = new TelemetryPacket();
        packet.put("x", 3.7);
        packet.put("status", "alive");

        telemetry.addData("FIELD CENTRIC", fieldCentric);
        /*float[][] colors = robot.slotReader.getRawColors();
        double[] distances = robot.slotReader.getDistances();
        telemetry.addData("RAW RGB SLOT READINGS", "");*/
        for (int i = 0; i < 4; i++)
        {
            /*telemetry.addData(
                    "Slot " + i,
                    "R: %.3f G: %.3f B: %.3f A: %.3f D: %.3f",
                    colors[i][0], colors[i][1], colors[i][2], colors[i][3], distances[i]
            );*/
            telemetry.addData("Slot " + i, robot.slotReader.getLockedSlotStatuses()[i]);
        }
        telemetry.addData("LIFT POS", robot.lift.getLiftPosition());

        CommandScheduler.getInstance().run(); // This runs the command loop
        robot.drive.follower.update();

        /*the CommandScheduler runs stuff in this order:
         * 1 -> subsystem periodic() methods
         * 2 -> button polling and trigger bound commands
         * 3 -> execute running commands and finish interrupted/completed ones
         * 4 -> schedule default commands for idle subsystems
         * */
    }

}