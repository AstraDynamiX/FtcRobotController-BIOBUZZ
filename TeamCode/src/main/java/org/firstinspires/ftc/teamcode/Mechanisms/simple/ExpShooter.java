package org.firstinspires.ftc.teamcode.Mechanisms.simple;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Functions.Extra;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@Config
public class ExpShooter extends SubsystemBase
{
    public static double RAMP_POLLEN_POS = 0.29;
    public static double RAMP_NECTAR_POS = 1;

    public MotorEx flywheelLeftMotor;
    public MotorEx flywheelRightMotor;
    public ServoEx[] rampServos = new ServoEx[4];

    public static double targetVel = 0;
    public static boolean isActive = false;

    public static double TOLERANCE = 0.01;

    public static double kP = 2e-4;
    public static double kI = 8e-5;
    public static double kD = 0;
    public static double F = 0;
    public PIDFController pid = new PIDFController(kP, kI, kD, F);



    public ExpShooter(HardwareMap hardwareMap)
    {
        for (int i = 0; i < 4; i++)
        {
            rampServos[i] = new ServoEx(hardwareMap, "ramp" + i);
            rampServos[i].set(RAMP_POLLEN_POS);
        }

        flywheelLeftMotor = new MotorEx(hardwareMap, "flywheelLeft");
        flywheelRightMotor = new MotorEx(hardwareMap, "flywheelRight");
        flywheelLeftMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        flywheelRightMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        flywheelRightMotor.setInverted(false);
        flywheelLeftMotor.setInverted(true);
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

    public void setIsActive(boolean active){
        isActive = active;
    }
    public void activate(){this.setIsActive(true);}
    public void deactivate(){this.setIsActive(false);}

    public boolean isAtTargetVelocity()
    {return Math.abs(flywheelLeftMotor.getVelocity()- targetVel) <= TOLERANCE;}

    public double getVelocity()
    {return flywheelLeftMotor.getVelocity();}


    public void initialize() {
        setupShooters(new SlotReader.SlotStatus[] {
                SlotReader.SlotStatus.POLLEN,
                SlotReader.SlotStatus.POLLEN,
                SlotReader.SlotStatus.POLLEN,
                SlotReader.SlotStatus.POLLEN
        });
    }

    public void normal()
    {
        if(isActive){
            double pow = pid.calculate(flywheelLeftMotor.getCorrectedVelocity(), targetVel);
            flywheelRightMotor.set(Extra.clamp(pow, -1, 1));
            flywheelLeftMotor.set(Extra.clamp(pow, -1, 1));
        }else {
            flywheelRightMotor.set(0);
            flywheelLeftMotor.set(0);
        }

    }

    public void periodic() {this.normal();}

}
