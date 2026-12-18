package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.RobotLog;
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
import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TestShooting", group = "tests")
@Config
public class TestShooting extends CommandOpMode
{
    private FileWriter writer;
    private double lastLogTime = 0;
    private ElapsedTime now = new ElapsedTime();

    public Robot robot;
    public ElapsedTime timer;

    // Init loop booleans
    private boolean redAlliance = false;
    private boolean confirmed = false;
    private boolean isFtcDashboardEnabled = true;

    private Boolean goodShot = false;

    public static volatile double targetVel = 0.5;
    public static int testDash = 0;

    public static volatile double kP = 0.01;
    public static volatile double kI = 0;
    public static volatile double kD = 0;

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

        driver1.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER).whenPressed(
                new Shoot(Shoot.ShootState.READY),
                true
        );

        driver2 = new GamepadEx(gamepad2);

        driver1.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER).whenPressed(
                new SetFrontState(SetFrontState.FrontState.OUTTAKE),
                true
        );

        driver1.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                () -> {new Shoot(Shoot.ShootState.SHOOT);
                }
        );
        driver1.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(
                new Shoot(Shoot.ShootState.REST)
        );
        // Trigger objects can also be created and used to bind commands
        // Such objects can be composed of multiple buttons and/or conditions
    }

    @Override
    public void initialize()
    {
        super.reset();

        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);

        register( // All subsystems
                robot.drive,
                robot.intake,
                robot.lift,
                robot.shooter,
                robot.flowerRamp,
                //robot.camera,
                robot.slotReader
        );
        //schedule(/*all commands which are to run on init*/);

        this.configureBindings();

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

        File file = new File("/sdcard/FIRST/shootingData.csv");

        try {
            writer = new FileWriter(file, false);
            writer.write("timestamp,robotX,robotY,Velocity,TargetVelocity,Voltage\n"); // header
        }
        catch (IOException e)
        {
            RobotLog.e("Failed to open file: " + e.getMessage());}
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
        robot.start();
    }

    @Override
    public void run()
    {
        robot.drive.driveRobotCentric(driver1.getLeftY(), -driver1.getLeftX(), -driver1.getRightX());

        telemetry.update();
        TelemetryPacket packet = new TelemetryPacket();
        packet.put("Voltage", robot.getVoltage());
        packet.put("Velocity:", robot.shooter.getVelocity());
        packet.put("Target Velocity", Shooter.targetVel);
        packet.fieldOverlay().setFill("blue").fillCircle(robot.drive.follower.pose().x(), robot.drive.follower.pose().y(), 10);
        FtcDashboard dashboard = FtcDashboard.getInstance();
        dashboard.sendTelemetryPacket(packet);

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
            telemetry.addData("", robot.slotReader.getCurrentSlotStatuses()[i]);
        }
        telemetry.addData("LIFT POS", robot.lift.getLiftPosition());

        if (writer != null && now.seconds() - lastLogTime >= 0.05) // 20 Hz
        {
            try {
                writer.write(
                        now.seconds() + "," +
                                robot.drive.follower.pose().x() + "," +
                                robot.drive.follower.pose().y() + "," +
                                robot.shooter.getVelocity() + "," +
                                Shooter.targetVel + "," +
                                goodShot.toString() + "," +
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
