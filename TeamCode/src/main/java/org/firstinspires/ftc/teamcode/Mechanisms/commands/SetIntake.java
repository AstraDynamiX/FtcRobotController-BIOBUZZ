package org.firstinspires.ftc.teamcode.Mechanisms.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.test.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.test.Robot;

public class SetIntake extends CommandBase {
    private final Robot robot;
    public enum INTAKING_STATE{
        FLOWER,
        POLEN_ONLY,
        OUTTAKE,
        REST,
        INTAKE_ALL
    }
    private final INTAKING_STATE intakingState;
    public SetIntake(INTAKING_STATE intakingState){
        robot = Robot.getInstance();
        this.intakingState = intakingState;
        addRequirements(robot.intake, robot.flowerMechanism);
    }

    @Override
    public void initialize(){
        switch (intakingState){
            case INTAKE_ALL:{
                robot.flowerMechanism.up();
                robot.intake.down();
                break;
            }
            case POLEN_ONLY:{
                robot.flowerMechanism.up();
                robot.intake.polenOnly();
                break;
            }
            case OUTTAKE:{
                robot.flowerMechanism.up();
                robot.intake.outtake();
                break;
            }
            case FLOWER:{
                robot.flowerMechanism.down();
                robot.intake.rest();
                break;
            }
            case REST:{
                robot.flowerMechanism.up();
                robot.intake.rest();
                break;
            }
        }
    }

    @Override
    public void execute(){
        robot.flowerMechanism.normal();
        robot.intake.normal();
    }

    @Override
    public void end(boolean interrupted){
        robot.flowerMechanism.up();
        robot.intake.rest();
    }

    @Override
    public boolean isFinished(){
        return robot.slides.isFull();
    }
}
