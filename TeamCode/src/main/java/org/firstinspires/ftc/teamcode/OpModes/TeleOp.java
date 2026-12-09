package org.firstinspires.ftc.teamcode.OpModes;

import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Mechanisms.LaunchBoard;
import org.firstinspires.ftc.teamcode.Commands.SetIntake;
import org.firstinspires.ftc.teamcode.Commands.Shoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "TeleOp")
public class TeleOp extends CommandOpMode
{
    private final double MOTOR_MULTIPLIER = 0.95;
    private final double STRAFE_MULTIPLIER = 1.4;

    public ElapsedTime timer;
    public Robot robot;

    //Init loop booleans
    private boolean redAlliance = false;
    private boolean confirmed = false;

    private int launchState = 0;
    private double flywheelMultiplier = 475;
    private boolean autoAdjustment = false;
    private boolean robotCentricDrive = true;
    private boolean outtake = false;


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
                        new SetIntake(SetIntake.INTAKING_STATE.INTAKE_ALL), //this is a command
                        true
                );
        //Trigger objects can also be created and used to bind commands
        //such objects can be composed of multiple buttons and/or conditions
    }

    @Override
    public void initialize()
    {
        follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(startingPose == null ? new Pose() : startingPose);
        follower.update();

        telemetry.addData("BOOTED:", "");
    }

    @Override
    public void init_loop()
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
                LaunchBoard.init(hardwareMap, redAlliance);
            }

            telemetry.addData("", "() - change alliance, X - confirm");
            telemetry.addData("ALLIANCE", (redAlliance) ? "red" : "blue");
        }
    }

    @Override
    public void start()
    {
        //LaunchBoard.start();
        follower.startTeleopDrive(true);
    }

    @Override
    public void loop()
    {
        follower.setTeleOpDrive(
                -gamepad1.left_stick_y * MOTOR_MULTIPLIER / (gamepad1.left_trigger+1),
                -gamepad1.left_stick_x * MOTOR_MULTIPLIER * STRAFE_MULTIPLIER / (gamepad1.left_trigger+1),
                -gamepad1.right_stick_x * MOTOR_MULTIPLIER / (gamepad1.left_trigger+1),
                robotCentricDrive
        );
        follower.update();

        /*if (gamepad1.optionsWasPressed())
        {autoAdjustment = !autoAdjustment;}*/

        if (gamepad1.shareWasPressed())
        {robotCentricDrive = !robotCentricDrive;}

        //Shooting
        if (gamepad1.leftBumperWasPressed())
        {
            switch (launchState)
            {
                case 0: LaunchBoard.Intake(); break;
                case 1: LaunchBoard.Rev(); break;
            }
            launchState++;
            if (launchState == 2) {launchState = 0;}
        }

        if(gamepad1.x)
        {
            outtake = true;
            LaunchBoard.Outtake();
        }
        if (!gamepad1.x && outtake)
        {
            outtake = false;
            LaunchBoard.Intake();
        }

        if (gamepad1.rightBumperWasPressed())
        {LaunchBoard.Shoot();}

        if (gamepad1.y)
        {LaunchBoard.Idle();}

        //Flywheel and angle adjustment
        if (gamepad1.dpadUpWasPressed())
        {flywheelMultiplier += 12.5;}

        if (gamepad1.dpadDownWasPressed())
        {flywheelMultiplier -= 12.5;}

        //Functions that get called every loop with no input condition
        LaunchBoard.UpdateLaunch(autoAdjustment, flywheelMultiplier);

        // ------ Telemetry ------
        telemetry.addData("ROBOT CENTRIC", robotCentricDrive);
        telemetry.addData("AUTO ADJUSTMENT", autoAdjustment);
        telemetry.addData("DISTANCE", LaunchBoard.getDistance());
        telemetry.addData("LAUNCH ANGLE", LaunchBoard.getLaunchAngle());
        telemetry.addData("LAUNCH SPEED", LaunchBoard.getFlywheelSpeed());

        if (!autoAdjustment)
        {telemetry.addData("FLYWHEEL MULTIPLIER", flywheelMultiplier);}
    }

    /*@Override
    public void stop()
    {
        LaunchBoard.stop();
    }*/

}