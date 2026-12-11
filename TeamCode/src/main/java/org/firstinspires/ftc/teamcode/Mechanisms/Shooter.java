package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;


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

    private double targetVel;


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

    public void setupShooters(SlotReading.SlotStatus[] slotStatuses)
    {
        for (int i = 0; i < 4; i++)
        {
            switch (slotStatuses[i])
            {
                case POLLEN: {rampServos[i].set(RAMP_POLLEN_POS);}
                case NECTAR: {rampServos[i].set(RAMP_NECTAR_POS);}
            }

            //TODO: set up stopper
        }
    }

    public void spinUp(){
        flywheelMotor.set(SPIN_UP_VEL);
    }

    public boolean isSpunUp(double tolerance)
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= tolerance;}

    public boolean isSpunUp()
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= VEL_TOLERANCE;}

    public void setFlywheelVelocity(double targetVelocity){
        this.targetVel = targetVelocity;
    }

    public boolean isAtTargetVelocity(double tolerance)
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= tolerance;}

    public boolean isAtTargetVelocity()
    {return Math.abs(flywheelMotor.getVelocity() - SPIN_UP_VEL) <= VEL_TOLERANCE;}

    public void stopperDown(){
        stopperState = STOPPER_STATE.STOP;
    }
    public void stopperFree(){
        stopperState = STOPPER_STATE.FREE;
    }
    public STOPPER_STATE getStopperState() {return stopperState;}


    public void initialize()
    {
        flywheelMotor.setRunMode(Motor.RunMode.VelocityControl);

        flywheelMotor.setVeloCoefficients(0.05, 0.01, 0.31); //TODO
        double[] coeffs = flywheelMotor.getVeloCoefficients();
        double kP = coeffs[0];
        double kI = coeffs[1];
        double kD = coeffs[2];

        flywheelMotor.setFeedforwardCoefficients(0.92, 0.47); //TODO
        double[] ffCoeffs = flywheelMotor.getFeedforwardCoefficients();
        double kS = ffCoeffs[0];
        double kV = ffCoeffs[1];

        flywheelMotor.setFeedforwardCoefficients(0.92, 0.47, 0.3); //TODO
        ffCoeffs = flywheelMotor.getFeedforwardCoefficients();

        this.stopperFree();
    }

    public void normal(){
        flywheelMotor.set(targetVel);
    }
}
