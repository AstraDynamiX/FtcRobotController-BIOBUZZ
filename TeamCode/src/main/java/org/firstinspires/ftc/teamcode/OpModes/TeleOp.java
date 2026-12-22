package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.RobotLog;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.PerpetualCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.gamepad.SlewRateLimiter;

import org.firstinspires.ftc.teamcode.Commands.SetFrontState;
import org.firstinspires.ftc.teamcode.Commands.Shoot;
import org.firstinspires.ftc.teamcode.Commands.elementary.SimpleShoot;
import org.firstinspires.ftc.teamcode.Commands.elementary.SwitchShooterServo;
import org.firstinspires.ftc.teamcode.Functions.Extra;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;

import java.io.FileWriter;
import java.io.IOException;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp")
@Config
public class TeleOp extends CommandOpMode
{
    private FileWriter writer;
    private double lastLogTime = 0;
    public static volatile long SHOOT_VEL = 2250;
    private ElapsedTime now = new ElapsedTime();

    public Robot robot;
    public ElapsedTime timer;

    // Init loop booleans
    private boolean redAlliance = false;
    private boolean confirmed = false;
    private boolean isFtcDashboardEnabled = true;
    private int counter = 0;


    GamepadEx driver1;
    GamepadEx driver2;


    private void configureBindings()
    {
        driver1 = new GamepadEx(gamepad1)
                .setJoystickSlewRateLimiters(
                        new SlewRateLimiter(4.0), // left stick x
                        new SlewRateLimiter(4.0), // left stick y
                        new SlewRateLimiter(8.0), // right stick x (turning can respond faster)
                        null                      // right stick y (not limited)
                );
        driver1.getGamepadButton(GamepadKeys.Button.TRIANGLE).whenPressed(
                new SetFrontState(SetFrontState.FrontState.REST),
                true
        );
        driver1.getGamepadButton(GamepadKeys.Button.CROSS).whenPressed(
                new SetFrontState(SetFrontState.FrontState.INTAKE_ALL),
                true
        );
        driver1.getGamepadButton(GamepadKeys.Button.SQUARE).whenPressed(
                new SetFrontState(SetFrontState.FrontState.LOCK_BALLS_IN),
                true
        );
        driver1.getGamepadButton(GamepadKeys.Button.CIRCLE).whenPressed(
                new SetFrontState(SetFrontState.FrontState.FLOWER),
                true
        );
        driver1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(
                new SetFrontState(SetFrontState.FrontState.OUTTAKE),
                true
        );
        driver1.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenReleased(
                new SimpleShoot(SHOOT_VEL),
                true
        );


        driver2 = new GamepadEx(gamepad2);
        driver2.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                new SwitchShooterServo(0)
        );
        driver2.getGamepadButton(GamepadKeys.Button.DPAD_LEFT).whenPressed(
                new SwitchShooterServo(1)
        );
        driver2.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(
                new SwitchShooterServo(2)
        );
        driver2.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT).whenPressed(
                new SwitchShooterServo(3)
        );


        // Trigger objects can also be created and used to bind commands
        // Such objects can be composed of multiple buttons and/or conditions
    }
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
        //schedule(/*all commands which are to run on init*/);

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
        robot.start(PoseFactory.degrees().of(8.7913, 5.7683, 90));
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
        float[][] colors = robot.slotReader.getRawColors();
        double[] distances = robot.slotReader.getDistances();
        telemetry.addData("RAW RGB SLOT READINGS", "");
        for (int i = 0; i < 4; i++)
        {
            telemetry.addData(
                    "Slot " + i,
                    "R: %.3f G: %.3f B: %.3f A: %.3f D: %.3f",
                    colors[i][0], colors[i][1], colors[i][2], colors[i][3], distances[i]
            );
            telemetry.addData("Slot " + i, robot.slotReader.getLockedSlotStatuses()[i]);
            telemetry.addData("", robot.slotReader.getCurrentSlotStatuses()[i]);
        }
        telemetry.addData("LIFT POS", robot.lift.getLiftPosition());

        if(driver1.getButton(GamepadKeys.Button.DPAD_DOWN)){
            schedule(new SimpleShoot(SHOOT_VEL));
            counter++;
        }

        if (writer != null && now.seconds() - lastLogTime >= 0.05) // 20 Hz
        {
            try {
                writer.write(
                        now.seconds() + "," +
                                robot.drive.follower.pose().x() + "," +
                                robot.drive.follower.pose().y() + "," +
                                robot.shooter.getVelocity() + "," +
                                Shooter.targetVel + "," +
                                robot.getVoltage() + "\n"
                );
                writer.flush();
            }
            catch (IOException e)
            {RobotLog.e("Write failed: " + e.getMessage());}

            lastLogTime = now.seconds();
        }



        CommandScheduler.getInstance().run(); // This runs the command loop
        robot.drive.follower.update();



        final PoseFactory f = PoseFactory.degrees();
        packet.put("Voltage", robot.getVoltage());
        packet.put("Velocity:", -robot.shooter.getVelocity());
        packet.put("Pose", robot.drive.follower.pose());
        packet.put("Distance:", robot.drive.follower.pose().distance(Extra.UP_RED_HIVE_POSE));
        packet.put("Target Velocity", Shooter.targetVel);
        packet.fieldOverlay().setFill("blue").fillCircle(robot.drive.follower.pose().x(), robot.drive.follower.pose().y(), 10);
        FtcDashboard dashboard = FtcDashboard.getInstance();
        dashboard.sendTelemetryPacket(packet);

        telemetry.update();

        /*the CommandScheduler runs stuff in this order:
         * 1 -> subsystem periodic() methods
         * 2 -> button polling and trigger bound commands
         * 3 -> execute running commands and finish interrupted/completed ones
         * 4 -> schedule default commands for idle subsystems
         * */
    }

    @Override
    public void end()
    {
        if (writer != null)
        {
            try { writer.flush(); writer.close(); }
            catch (IOException e) { RobotLog.e("Close failed: " + e.getMessage()); }
        }
    }

}
