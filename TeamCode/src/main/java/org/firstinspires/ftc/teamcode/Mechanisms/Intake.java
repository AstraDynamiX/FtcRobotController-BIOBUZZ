package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import java.util.concurrent.TimeUnit;

public class Intake extends SubsystemBase
{
    private double DOWN_POS = 0.09;
    private double POLLEN_ONLY_POS = 0;
    private double OUTTAKE_POS = 0.4;
    private double REST_POS = 0.6; //0.702

    private double INTAKE_POW = -0.95;
    private double OUTTAKE_POW = 0.95;


    ElapsedTime timer = new ElapsedTime();

    private final MotorEx intakeMotor;
    private final ServoEx intakeServo;

    public enum IntakeState
    {
        DOWN,
        REST,
        OUTTAKE,
        POLLEN_ONLY
    }
    public IntakeState intakeState = IntakeState.REST;


    public Intake(HardwareMap hardwareMap)
    {
        this.intakeMotor = new MotorEx(hardwareMap, "intake");
        intakeMotor.setRunMode(Motor.RunMode.RawPower);
        intakeMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        this.intakeServo = new ServoEx(hardwareMap, "intakeAngle");
    }

    public void initialize()
    {this.rest();}


    private void setState(IntakeState state)
    {
        this.intakeState = state;
        timer.reset();
    }

    private boolean isDown()
    {return (intakeState == IntakeState.DOWN);}

    public void down()
    {
        this.setState(IntakeState.DOWN);
        intakeMotor.set(INTAKE_POW);
    }

    public void rest()
    {this.setState(IntakeState.REST);}

    public void pollenOnly()
    {this.setState(IntakeState.POLLEN_ONLY);}

    public void outtake()
    {this.setState(IntakeState.OUTTAKE);}


    public void normal()
    {
        switch(this.intakeState)
        {
            case REST:
            {
                intakeServo.set(REST_POS);
                intakeMotor.set(0);
                break;
            }

            case DOWN:
            {
                intakeServo.set(DOWN_POS);
                //intakeMotor.set(INTAKE_POW);
                break;
            }

            case POLLEN_ONLY:
            {
                intakeServo.set(POLLEN_ONLY_POS);
                intakeMotor.set(INTAKE_POW);
                break;
            }

            case OUTTAKE:
            {
                intakeServo.set(OUTTAKE_POS);
                intakeMotor.set(OUTTAKE_POW);
                break;
            }
        }
    }

    public void periodic() {this.normal();}

}
