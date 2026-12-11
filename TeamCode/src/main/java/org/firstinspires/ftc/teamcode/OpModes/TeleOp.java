package org.firstinspires.ftc.teamcode.OpModes;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.pedroCommand.HoldPointCommand;

import org.firstinspires.ftc.teamcode.Commands.SetIntake;
import org.firstinspires.ftc.teamcode.Commands.Shoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp")
public class TeleOp extends CommandOpMode
{
    private final double MOTOR_MULTIPLIER = 0.95;
    private final double STRAFE_MULTIPLIER = 1.4;

    public Robot robot;
    public ElapsedTime timer;

    // Init loop booleans
    private boolean redAlliance = false;
    private boolean confirmed = false;

    GamepadEx driver1 = new GamepadEx(gamepad1);
    GamepadEx driver2 = new GamepadEx(gamepad2);

    private void configureBindings()
    {
        driver1 = new GamepadEx(gamepad1);
        driver2 = new GamepadEx(gamepad2);

        Button shootButton = new GamepadButton(driver1, GamepadKeys.Button.CROSS)
                .whenPressed(
                        new Shoot(),
                        false
                );
        Button startIntakeButton = new GamepadButton(driver2, GamepadKeys.Button.CIRCLE)
                .whenPressed(
                        new SetIntake(SetIntake.INTAKE_STATE.INTAKE_ALL),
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
                robot.lift,
                robot.shooter,
                robot.flowerMechanism,
                robot.camera
        );
        //schedule( /*all commands which are to run on init*/);

        this.configureBindings();

        robot.drive.setDefaultCommand(
                new InstantCommand
                (()-> {robot.drive.driveRobotCentric(driver1.getLeftY(), driver1.getLeftX(), driver1.getRightX());})
        );
    }

    @Override
    public void initialize_loop()
    {
        if (confirmed)
        {telemetry.addData("CONFIRMED", (redAlliance) ? "red" : "blue");}
        else
        {
            if (gamepad1.bWasPressed())
            {redAlliance = !redAlliance;}

            if (gamepad1.a)
            {
                confirmed = true;
            }

            telemetry.addData("", "() - change alliance, X - confirm");
            telemetry.addData("ALLIANCE", (redAlliance) ? "red" : "blue");
        }
    }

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
        if(Math.max(Math.max(driver1.getLeftY(), driver1.getLeftX()),driver1.getRightX()) > 1e-3)
        {
            // Pedro command
            schedule(new HoldPointCommand(robot.drive.follower, new Pose(0,0,0), false));
        }

        ///* THIS IS HIGHLY IMPORTANT *\\\
        /// DO NOT DELETE ANYTHING IN run() AFTER THIS COMMENT
        CommandScheduler.getInstance().run(); //this runs the command loop

        /*the CommandScheduler runs stuff in this order:
         * 1 -> subsystem periodic() methods
         * 2 -> button polling and trigger bound commands
         * 3 -> execute running commands and finish interrupted/completed ones
         * 4 -> schedule default commands for idle subsystems
         * */
    }

}