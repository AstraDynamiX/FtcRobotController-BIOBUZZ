package org.firstinspires.ftc.teamcode.Mechanisms;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Functions.Extra;

@Config
public class Shooter extends SubsystemBase
{
    public static double RAMP_POLLEN_POS = 0.29;
    public static double RAMP_NECTAR_POS = 1;

    public MotorEx flywheelLeftMotor;
    public MotorEx flywheelRightMotor;
    public ServoEx[] rampServos = new ServoEx[4];

    public static double targetVel = 0;

    public static double kP = 0.2;
    public static double kI = 0.08;
    public static double kD = 0;

    public static double kS = 0;
    public static double kV = 0;
    public static double kA = 0;


    public Shooter(HardwareMap hardwareMap)
    {
        for (int i = 0; i < 4; i++)
        {
            rampServos[i] = new ServoEx(hardwareMap, "ramp" + i);
            rampServos[i].set(RAMP_POLLEN_POS);
        }

        flywheelLeftMotor = initMotor(hardwareMap, "flywheelLeft");
        flywheelRightMotor = initMotor(hardwareMap, "flywheelRight");
        flywheelLeftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        flywheelRightMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        flywheelRightMotor.setInverted(false);
        flywheelLeftMotor.setInverted(true);
    }

    public MotorEx initMotor(HardwareMap hardwareMap, String id)
    {
        MotorEx motor = new MotorEx(hardwareMap, id);
        motor.setVeloCoefficients(kP, kI, kD);
        motor.setFeedforwardCoefficients(kS, kV, kA);

        return motor;
    }

    public void setupShooters(SlotReader.SlotStatus[] slotStatuses)
    {
        if (slotStatuses.length != 4) {throw new IllegalArgumentException("There must be 4 slot statuses!");}

        for (int i = 0; i < 4; i++)
        {
            switch (slotStatuses[i])
            {
                case POLLEN:
                {
                    rampServos[i].set(RAMP_POLLEN_POS);
                    break;
                }
                case NECTAR:
                {
                    rampServos[i].set(RAMP_NECTAR_POS);
                    break;
                }
            }
        }
    }

    public void setFlywheelVelocity(double targetVelocity)
    {targetVel = targetVelocity;}

    public boolean isAtTargetVelocity()
    {return Math.abs(flywheelLeftMotor.getVelocity()- targetVel) <= 0.01;}

    public double getVelocity()
    {return flywheelLeftMotor.getVelocity();}


    public void initialize() {}

    public void normal()
    {
        flywheelLeftMotor.setVelocity(targetVel);
        flywheelRightMotor.setVelocity(targetVel);
    }

    public void periodic() {this.normal();}

}
