package org.firstinspires.ftc.teamcode.hardware.advanced;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.controller.Controller;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class MotorAdv extends MotorEx {
    protected Controller pidfController;


    public MotorAdv(HardwareMap hardwareMap, String name){
        super(hardwareMap, name);
    }
    public MotorAdv(HardwareMap hardwareMap, String name, GoBILDA motorType){
        super(hardwareMap, name, motorType);
    }
    public MotorAdv(HardwareMap hardwareMap, String name, double cpr, double theoreticalRpm){
        super(hardwareMap, name, cpr, theoreticalRpm);
    }

    /**
     * Sets the PIDF Coefficents for velocity control
     * @param coefs are the coefficients; instead of setting them to 0, use methods for P, PD, PID, PI controllers
     * */
    public MotorAdv setPidfCoefficents(PIDFCoefficients coefs){
        this.pidfController = new PIDFController(coefs);
        return this;
    }

    /**
     * This sets the coefficients for a PIDF controller on velocity,
     * these are used solely for velocity control.
     * The read and target values of this controller are in the closed range [0, 1], being normalized velocities
     * @param p is kP
     * @param i is kI
     * @param d is kD
     * @param f is the feedforward coefficient
     * */
    public MotorAdv setPidfCoefficents(double p, double i, double d, double f){
        this.setPidfCoefficents(new PIDFCoefficients(p,i,d,f));
        return this;
    }
    public MotorAdv setPidfCoefficents(double p, double i, double d){
        this.setPidfCoefficents(new PIDFCoefficients(p,i,d,0));
        return this;
    }
    public MotorAdv setPidCoefficents(double p, double i, double d){
        this.setPidfCoefficents(new PIDFCoefficients(p,i,d,0));
        return this;
    }
    public MotorAdv setPiCoefficents(double p, double i){
        this.setPidfCoefficents(new PIDFCoefficients(p,i,0,0));
        return this;
    }
    public MotorAdv setPdCoefficents(double p, double d){
        this.setPidfCoefficents(new PIDFCoefficients(p,0,d,0));
        return this;
    }
    public MotorAdv setPCoefficents(double p){
        this.setPidfCoefficents(new PIDFCoefficients(p,0,0,0));
        return this;
    }

    /**
     * This method is unrecommended for use!
     * Experimental! Use with caution!
     * @param c is a any Controller object which can calculate the power to the motor
     * */
    public MotorAdv setController(Controller c){
        this.pidfController = c;
        return this;
    }

    /**
     * This method computes and gives power to the motor
     * @param output is a number between 0 and 1 being RawPower, normalized velocity or position, depending on the motor Runmode
     * */
    @Override
    public void set(double output) {
        if (this.runmode == RunMode.VelocityControl) {
            //THE COMMENTED LINES ARE FROM SolversLib
            //double speed = bufferFraction * output * ACHIEVABLE_MAX_TICKS_PER_SECOND;
            //double velocity = veloController.calculate(getVelocity(VelocityUnit.NORMALIZED), speed) + feedforward.calculate(speed);
            //super.motorEx.setPower(velocity / ACHIEVABLE_MAX_TICKS_PER_SECOND); //this line was adapted by me

            double targetSpeed = bufferFraction * output;
            double power = pidfController.calculate(getVelocity(VelocityUnit.NORMALIZED), targetSpeed);
            super.motorEx.setPower(power);
        } else {
            super.set(output);
        }
    }

    @Override
    public double getVelocity(){
        return super.getVelocity();
    }

    /**
     * Return the velocity of the motor in the given unit,
     * If no unit is specified, the unit is ticks per second
     * @param unit is the unit in which velocity will be returned
     * */
    public double getVelocity(VelocityUnit unit){
        switch (unit){
            case TICKS_PER_SECOND:{
                return this.getVelocity();
            }
            case TICKS_PER_MINUTE:{
                return this.getVelocity()*60;
            }
            case ROTATIONS_PER_SECOND:{
                return this.getVelocity()/this.getCPR();
            }
            case ROTATIONS_PER_MINUTE:{
                return this.getVelocity(VelocityUnit.ROTATIONS_PER_SECOND)*60;
            }
            case RPM:{
                return this.getVelocity(VelocityUnit.ROTATIONS_PER_MINUTE);
            }
            case NORMALIZED:{
                return this.getVelocity()/this.getMaxRPM();
            }
            case DEGREES_PER_SECOND:{
                return this.getVelocity(VelocityUnit.ROTATIONS_PER_SECOND)*360;
            }
            case DEGREES_PER_MINUTE:{
                return this.getVelocity(VelocityUnit.DEGREES_PER_SECOND)*60;
            }
            case RADIANS_PER_SECOND:{
                return this.getVelocity(VelocityUnit.ROTATIONS_PER_SECOND)*Math.PI*2;
            }
            case RADIANS_PER_MINUTE:{
                return this.getVelocity(VelocityUnit.RADIANS_PER_SECOND)*60;
            }
            default:{
                throw  new IllegalStateException("This unit is not currently supported by the getVelocity(VelocityUnit unit) method!");
            }
        }
    }

    ///Returns the normalized velocity between 0 and 1.
    public double getNormalizeVelocity(){
        return this.getVelocity(VelocityUnit.NORMALIZED);
    }
}
