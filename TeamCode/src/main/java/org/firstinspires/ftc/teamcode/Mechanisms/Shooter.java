package org.firstinspires.ftc.teamcode.Mechanisms;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDController;
import com.seattlesolvers.solverslib.controller.wpilibcontroller.SimpleMotorFeedforward;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Functions.Extra;
import org.jetbrains.annotations.ApiStatus;

@Configurable
public class Shooter extends SubsystemBase
{
    private double RAMP_POLLEN_POS; //TODO
    private double RAMP_NECTAR_POS; //TODO
    private double SUPPORT_FREE_POS; //TODO
    private double SUPPORT_STOP_POS; //TODO

    private double SPIN_UP_VEL; //TODO
    private double VEL_TOLERANCE; //TODO

    private final MotorGroup flywheelMotor;
    private final ServoEx supportServo;
    private final ServoEx[] rampServos = new ServoEx[4];

    public static double targetVel;

    public static double kP = 0.01;
    public static double kI = 0;
    public static double kD = 0;
    PIDController pid = new PIDController(kP, kI, kD);

    public static double kS = 0;
    public static double kV = 0;
    public static double kA = 0;
    SimpleMotorFeedforward ff = new SimpleMotorFeedforward(kS, kV, kA);


    public enum STOPPER_STATE
    {
        FREE,
        STOP
    }
    private STOPPER_STATE stopperState = STOPPER_STATE.STOP;


    public Shooter(HardwareMap hardwareMap)
    {
        for (int i = 0; i < 3; i++)
        {rampServos[i] = hardwareMap.get(ServoEx.class, "ramp" + i);}

        flywheelMotor = new MotorGroup(
                new MotorEx(hardwareMap, "flywheelLeft"),
                new MotorEx(hardwareMap, "flywheelRight").setInverted(true)
        );

        supportServo = new ServoEx(hardwareMap, "support");
    }

    public void setupShooters(SlotReader.SlotStatus[] slotStatuses)
    {
        if (slotStatuses.length != 4){throw new IllegalArgumentException("There must be 4 slot statuses!");}

        for (int i = 0; i < 4; i++)
        {
            switch (slotStatuses[i])
            {
                case POLLEN: {rampServos[i].set(RAMP_POLLEN_POS);}
                case NECTAR: {rampServos[i].set(RAMP_NECTAR_POS);}
            }

            //TODO: set up stopper , nu cred ca mai avem stopper
        }
    }

    @Deprecated
    public void spinUp(){
        flywheelMotor.set(SPIN_UP_VEL);
    }

    @Deprecated
    public boolean isSpunUp(double tolerance)
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= tolerance;}

    @Deprecated
    public boolean isSpunUp()
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= VEL_TOLERANCE;}

    public void setFlywheelVelocity(double targetVelocity){
        this.targetVel = targetVelocity;
    }

    public boolean isAtTargetVelocity(double tolerance)
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= tolerance;}

    public boolean isAtTargetVelocity()
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= VEL_TOLERANCE;}

    @Deprecated
    public void stopperDown(){
        stopperState = STOPPER_STATE.STOP;
    }
    @Deprecated
    public void stopperFree(){
        stopperState = STOPPER_STATE.FREE;
    }
    public STOPPER_STATE getStopperState() {return stopperState;}


    public void initialize()
    {
        flywheelMotor.setRunMode(Motor.RunMode.RawPower);
        this.stopperFree();
        pid.reset();
    }

    public double getVelocity()
    {
        return flywheelMotor.getCorrectedVelocity();
    }

    public void normal() {
        flywheelMotor.set(Extra.clamp(
                pid.calculate(flywheelMotor.getCorrectedVelocity(), targetVel) + ff.calculate(targetVel),
                0,
                1
        ));
    }


    public void periodic(){this.normal();}
}
