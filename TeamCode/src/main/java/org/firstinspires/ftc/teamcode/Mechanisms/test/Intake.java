package org.firstinspires.ftc.teamcode.Mechanisms.test;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import java.util.concurrent.TimeUnit;

public class Intake extends SubsystemBase
{
    double downPos = 0.3;
    double polenOnlyPos = 0.25;
    double outtakePos = 0.8;
    double restPos = 1;

    double intakeVelocity = -0.7; //between -1 and 1
    double outtakeVelocity = 1; //between -1 and 1

    ElapsedTime timer = new ElapsedTime();
    double min_time = 50; // in milliseconds

    private final MotorEx intakeMotor;
    private final ServoEx intakeServo;


    public enum INTAKE_STATE{
        DOWN,
        REST,
        OUTTAKE,
        POLEN_ONLY
    }
    INTAKE_STATE intakeState = INTAKE_STATE.REST;


    public Intake(HardwareMap hardwareMap)
    {
        //create hardware and set its hardware properties
        this.intakeMotor = new MotorEx(hardwareMap, "in_m");
        intakeMotor.setRunMode(Motor.RunMode.RawPower);
        intakeMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        this.intakeServo = new ServoEx(hardwareMap, "in_s");
    }

    public void initialize()
    {
        //has movement
        this.down();
    }

    private void setState(INTAKE_STATE state)
    {
        //it is obvious what it does;
        //it is private because it seems like
        //it shouldn't be accessible elsewhere
        this.intakeState = state;
        timer.reset();
    }

    public void down()
    {
        this.setState(INTAKE_STATE.DOWN);
        this.normal();
        //runs normal() once to actually do the change,
        //but it is not necessary to do so for it will update next cycle
    }
    public void rest()
    {
        this.setState(INTAKE_STATE.REST);
        this.normal();
    }
    public void polenOnly()
    {
        this.setState(INTAKE_STATE.POLEN_ONLY);
        this.normal();
    }
    public void outtake()
    {
        this.setState(INTAKE_STATE.OUTTAKE);
        this.normal();
    }

    public void normal()
    {
        //this is the main state machine
        //it should not use anything outside this subsystem
        //with the exception of the states
        switch(this.intakeState)
        {
            case REST:
            {
                intakeServo.set(restPos);
                break;
            }

            case DOWN:
            {
                intakeServo.set(downPos);
                if(timer.now(TimeUnit.MILLISECONDS) > min_time) {
                    intakeMotor.setVelocity(intakeVelocity);
                }
                break;
            }

            case POLEN_ONLY: {
                intakeServo.set(polenOnlyPos);
                if(timer.now(TimeUnit.MILLISECONDS) > min_time)
                {intakeMotor.setVelocity(intakeVelocity);}
                break;
            }

            case OUTTAKE:
            {
                intakeServo.set(outtakePos);
                if(timer.now(TimeUnit.MILLISECONDS) > min_time)
                {intakeMotor.setVelocity(outtakeVelocity);}
                break;
            }
        }
    }

    public void periodic(){ //runs once per CommandSchedule cycle
        //for now, periodic() is functionally equivalent with normal()
        //but I chose to keep periodic separate from the main state machine
        this.normal();

        //one of the main advantages of this command-based structure is the
        //fact it can model a number of states equal to the product of the numbers
        //of states of each subsystem, therefore defining a great number of states as
        //permutations of the abelian group of states
    }

}
