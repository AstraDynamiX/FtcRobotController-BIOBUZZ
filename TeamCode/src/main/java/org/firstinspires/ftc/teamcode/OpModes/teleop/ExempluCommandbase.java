package org.firstinspires.ftc.teamcode.OpModes.teleop;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.pedroCommand.HoldPointCommand; //pedro command

import org.firstinspires.ftc.teamcode.Commands.SetIntake;
import org.firstinspires.ftc.teamcode.Commands.Shoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;


@TeleOp(name = "EXEMPLU", group = "Exemple")
public class ExempluCommandbase extends CommandOpMode {
    //use only CommandOpMode (or !OpMode!, not preferable) not LinearOpMode because of Sloth!

    //a singleton class which abstracts away all subsystems and everything
    //useful to keep track of what is actually a robot action, to debug and
    //to use via command scheduler (for good theory see: https://dairyfoundation.mintlify.app/Mercurial/theory)
    //I prefer solverslib/ftclib to Mercurial or Marrow or Ivy, but they have a better explanation
    public Robot robot;
    public ElapsedTime timer;

    //Gamepad wrappers have some nice features such as .onPress or .onRelease
    //(actual method names may not match examples)
    GamepadEx driver = new GamepadEx(gamepad1);
    GamepadEx operator = new GamepadEx(gamepad2);

    private void configureBindings(){ //created by me, not standard, just good practice not to have huge init()s
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);

        Button shootButton = new GamepadButton(operator, GamepadKeys.Button.CROSS)
                .whenPressed(
                        new Shoot(Shooter.SlotStatus.NECTAR, Shooter.SlotStatus.NECTAR, Shooter.SlotStatus.NECTAR, Shooter.SlotStatus.NECTAR),
                        false
                );
        Button startIntakeButton = new GamepadButton(driver, GamepadKeys.Button.CIRCLE)
                .whenPressed(
                        new SetIntake(SetIntake.INTAKING_STATE.INTAKE_ALL), //this is a command
                        true
                );
        //Trigger objects can also be created and used to bind commands
        //such objects can be composed of multiple buttons and/or conditions
    }

    @Override
    public void initialize(){

        super.reset(); //reset the CommandScheduler

        robot = Robot.getInstance();
        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);

        register( //all subsystems
                robot.drive,
                robot.intake,
                robot.slides,
                robot.shooter,
                robot.flowerMechanism,
                robot.camera
        );
        //schedule( /*all commands which are to run on init*/);

        this.configureBindings();

        robot.drive.setDefaultCommand(
                new InstantCommand(
                        ()-> {
                            robot.drive.driveRobotCentric(driver.getLeftY(), driver.getLeftX(), driver.getRightX());
                        })
        );
    }

    @Override
    public void preRun(){ //equivalent to start, runs once after START is pressed, before run()
        timer = new ElapsedTime();
        robot.initHasMovement();
    }

    @Override
    public void run(){ //main loop

        //if somebody is driving, drive, else hold position not to be pushed
        if(Math.max(Math.max(driver.getLeftY(), driver.getLeftX()),driver.getRightX())>1e-3){
            //the following is a scheduling of a pedro command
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
