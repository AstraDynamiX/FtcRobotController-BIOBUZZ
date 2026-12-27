package org.firstinspires.ftc.teamcode.Mechanisms;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

@Config
public class OldShooter extends SubsystemBase
{
    public static double RAMP_POLLEN_POS0 = 0.29;
    public static double RAMP_POLLEN_POS1 = 0.29;
    public static double RAMP_POLLEN_POS2 = 0.29;
    public static double RAMP_POLLEN_POS3 = 0.29;

    public static double RAMP_NECTAR_POS0 = 1;
    public static double RAMP_NECTAR_POS1 = 1;
    public static double RAMP_NECTAR_POS2 = 1;
    public static double RAMP_NECTAR_POS3 = 1;

    public MotorEx flywheelLeftMotor;
    public MotorEx flywheelRightMotor;
    public ServoEx ramp0;
    public ServoEx ramp1;
    public ServoEx ramp2;
    public ServoEx ramp3;

    public static double targetVel = 0;

    public static double kP = 0.2;
    public static double kI = 0.08;
    public static double kD = 0;

    public static double kS = 0;
    public static double kV = 0;
    public static double kA = 0;


    public OldShooter(HardwareMap hardwareMap)
    {
        ramp0 = new ServoEx(hardwareMap, "ramp0");
        ramp1 = new ServoEx(hardwareMap, "ramp1");
        ramp2 = new ServoEx(hardwareMap, "ramp2");
        ramp3 = new ServoEx(hardwareMap, "ramp3");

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

        if(slotStatuses[0] == SlotReader.SlotStatus.NECTAR)
        {
            ramp0.set(RAMP_NECTAR_POS0);
        } else {
            ramp0.set(RAMP_POLLEN_POS0);
        }
        if (slotStatuses[1] == SlotReader.SlotStatus.NECTAR) {
            ramp1.set(RAMP_NECTAR_POS1);
        } else {
            ramp1.set(RAMP_POLLEN_POS1);
        }
        if (slotStatuses[2] == SlotReader.SlotStatus.NECTAR) {
            ramp2.set(RAMP_NECTAR_POS2);
        } else {
            ramp2.set(RAMP_POLLEN_POS2);
        }
        if (slotStatuses[3] == SlotReader.SlotStatus.NECTAR) {
            ramp3.set(RAMP_NECTAR_POS3);
        } else {
            ramp3.set(RAMP_POLLEN_POS3);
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
