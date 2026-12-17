package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.PerpetualCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.gamepad.SlewRateLimiter;

import org.firstinspires.ftc.teamcode.Commands.SetFlower;
import org.firstinspires.ftc.teamcode.Commands.SetIntake;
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
                new SetIntake(SetIntake.FrontState.REST),
                true
        );

        driver1.getGamepadButton(GamepadKeys.Button.CROSS).whenPressed(
                new SetIntake(SetIntake.FrontState.INTAKE_ALL),
                true
        );

        driver1.getGamepadButton(GamepadKeys.Button.SQUARE).whenPressed(
                new SetIntake(SetIntake.FrontState.LOCK_BALLS_IN),
                true
        );

        driver1.getGamepadButton(GamepadKeys.Button.CIRCLE).whenPressed(
                new SetIntake(SetIntake.FrontState.FLOWER),
                true
        );

        driver1.getGamepadButton(GamepadKeys.Button.DPAD_UP).whenPressed(
                new SetFlower(SetFlower.FlowerState.UP)
        );
        driver1.getGamepadButton(GamepadKeys.Button.DPAD_DOWN).whenPressed(
                new SetFlower(SetFlower.FlowerState.DOWN)
        );

        driver2 = new GamepadEx(gamepad2);

       driver2.getGamepadButton(GamepadKeys.Button.CIRCLE).whenPressed(
                new SetIntake(SetIntake.FrontState.OUTTAKE),
                true
        );
        // Trigger objects can also be created and used to bind commands
        // Such objects can be composed of multiple buttons and/or conditions
    }

    @Override
    public void initialize()
    {
        super.reset(); // Reset CommandScheduler

        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);

        register( // All subsystems
                robot.drive,
                robot.intake,
                robot.lift//,
                //robot.shooter,
                //robot.flowerRamp
                //robot.camera,
                //robot.slotReader
        );
        //schedule( /*all commands which are to run on init*/);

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
        //if somebody is driving, drive, else hold position not to be pushed
        /*if(Math.max(Math.max(driver1.getLeftY(), driver1.getLeftX()), driver1.getRightX()) < 1e-3)
        {
            // Pedro command
            schedule(new HoldPointCommand(robot.drive.follower, new Pose(0,0,0), false));
            robot.drive.follower.update();
        }*/
        robot.drive.driveRobotCentric(driver1.getLeftY(), -driver1.getLeftX(), -driver1.getRightX());

        telemetry.update();
        TelemetryPacket packet = new TelemetryPacket();
        packet.put("x", 3.7);
        packet.put("status", "alive");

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