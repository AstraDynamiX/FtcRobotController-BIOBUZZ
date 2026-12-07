package org.firstinspires.ftc.teamcode.OpModes.teleop;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Mechanisms.test.Robot;

@Configurable
@TeleOp(name = "TEST Drive")
public class TestTeleop extends OpMode {
    Robot robot = Robot.getInstance();
    MotorGroup flywheelMotor;
    ServoEx intakeServo;
    ServoEx flowerServo;
    MotorEx intakeMotor;

    GamepadEx driver;


    public static double VEL = 0;
    public static double POS = 0.5;
    public static double FLO = 0.5;
    public static double POW = 0;
    public static double kP = 0.05;
    public static double kI = 0.01;
    public static double kD = 0.31;

    public static double kS = 0.92;
    public static double kV = 0.47;
    public static double kA = 0.3;


    @Override
    public void init(){
        driver = new GamepadEx(gamepad1);

        robot.init(hardwareMap, Robot.OP_MODE_TYPE.TELEOP);
        robot.initHasMovement();

        intakeServo = new ServoEx(hardwareMap, "in_s");
        flowerServo = new ServoEx(hardwareMap, "flower_s");
        intakeMotor = new MotorEx(hardwareMap, "in_m");
        intakeMotor.setRunMode(Motor.RunMode.RawPower);



        flywheelMotor = new MotorGroup(
                new MotorEx(hardwareMap, "fly_left").setInverted(true),
                new MotorEx(hardwareMap, "fly_right")
        );

        flywheelMotor.setRunMode(Motor.RunMode.VelocityControl);

        flywheelMotor.setVeloCoefficients(kP, kI, kD); ///Todo: change
        flywheelMotor.setFeedforwardCoefficients(0.92, 0.47, 0.3); ///Todo: change
    }

    @Override
    public void loop(){
        //robot.drive.giveMecanumPower(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        flywheelMotor.set(VEL);
        robot.drive.driveRobotCentric(-gamepad1.left_stick_y, -gamepad1.left_stick_x, -gamepad1.right_stick_x);

       /* if(gamepad1.a){
            flywheelMotor.setVeloCoefficients(kP, kI, kD);
            flywheelMotor.setFeedforwardCoefficients(kS, kV, kA);
        }

        if(gamepad1.b){
            VEL = 0;
        }*/
        if(gamepad1.y){POW = -0.75;}
        if(gamepad1.x){POW = 0;}
        intakeMotor.set(POW);

        if(driver.getButton(GamepadKeys.Button.DPAD_UP)){POS = 0.30;}
        if(driver.getButton(GamepadKeys.Button.DPAD_DOWN)){POS = 0.35;}

        if(driver.getButton(GamepadKeys.Button.A)){POS = 0.45;} //nectar only
        if(driver.getButton(GamepadKeys.Button.B)){POS = 1;} //up max
        intakeServo.set(POS);

        if(driver.getButton(GamepadKeys.Button.DPAD_RIGHT)){FLO = 1;}
        if(driver.getButton(GamepadKeys.Button.DPAD_LEFT)){FLO = 0;}
        flowerServo.set(FLO);

        telemetry.addData("Voltage: ", robot.getVoltage());
        telemetry.addData("kS: ", kS);
        telemetry.addData("kV: ", kV);
        telemetry.addData("kA: ", kA);
        telemetry.addData("kP: ", kP);
        telemetry.addData("kI: ", kI);
        telemetry.addData("kD: ", kD);
        telemetry.addData("VEL: ", VEL);
        telemetry.addData("POS: ", POS);
        telemetry.addData("FLO: ", FLO);
        telemetry.addData("Flywheel RPM: ", flywheelMotor.getVelocity());
    }
}
