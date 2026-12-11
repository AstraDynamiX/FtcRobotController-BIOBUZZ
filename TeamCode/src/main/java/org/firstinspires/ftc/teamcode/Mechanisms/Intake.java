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
    private double DOWN_POS = 0.3;
    private double POLLEN_ONLY_POS = 0.25;
    private double OUTTAKE_POS = 0.8;
    private double REST_POS = 1;

    private double INTAKE_VEL = -0.7; // Between -1 and 1
    private double OUTTAKE_VEL = 0.9; // Between -1 and 1

    ElapsedTime timer = new ElapsedTime();
    double min_time = 50; // in milliseconds

    private final MotorEx intakeMotor;
    private final ServoEx intakeServo;


    public enum INTAKE_STATE
    {
        DOWN,
        REST,
        OUTTAKE,
        POLLEN_ONLY
    }
    INTAKE_STATE intakeState = INTAKE_STATE.REST;


    public Intake(HardwareMap hardwareMap)
    {
        this.intakeMotor = new MotorEx(hardwareMap, "intake");
        intakeMotor.setRunMode(Motor.RunMode.RawPower);
        intakeMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        this.intakeServo = new ServoEx(hardwareMap, "intakePositioner");
    }

    public void initialize()
    {
        this.down();
    }

    private void setState(INTAKE_STATE state)
    {
        this.intakeState = state;
        timer.reset();
    }

    public void down()
    {this.setState(INTAKE_STATE.DOWN);}

    public void rest()
    {this.setState(INTAKE_STATE.REST);}

    public void pollenOnly()
    {this.setState(INTAKE_STATE.POLLEN_ONLY);}

    public void outtake()
    {this.setState(INTAKE_STATE.OUTTAKE);}

    public void normal()
    {
        switch(this.intakeState)
        {
            case REST:
            {
                intakeServo.set(REST_POS);
                break;
            }

            case DOWN:
            {
                intakeServo.set(DOWN_POS);
                if(timer.now(TimeUnit.MILLISECONDS) > min_time) {
                    intakeMotor.setVelocity(INTAKE_VEL);
                }
                break;
            }

            case POLLEN_ONLY: {
                intakeServo.set(POLLEN_ONLY_POS);
                if(timer.now(TimeUnit.MILLISECONDS) > min_time)
                {intakeMotor.setVelocity(INTAKE_VEL);}
                break;
            }

            case OUTTAKE:
            {
                intakeServo.set(OUTTAKE_POS);
                if(timer.now(TimeUnit.MILLISECONDS) > min_time)
                {intakeMotor.setVelocity(OUTTAKE_VEL);}
                break;
            }
        }
    }

    public void periodic()
    {
        this.normal();

        //one of the main advantages of this command-based structure is the
        //fact it can model a number of states equal to the product of the numbers
        //of states of each subsystem, therefore defining a great number of states as
        //permutations of the abelian group of states

        // ok coaie holy buzzwords
    }

}
