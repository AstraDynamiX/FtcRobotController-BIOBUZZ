package org.firstinspires.ftc.teamcode.Commands.elementary;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Mechanisms.Robot;
import org.firstinspires.ftc.teamcode.Mechanisms.OldShooter;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

@Deprecated
public class SetShooterServo extends CommandBase {
    private Robot robot;
    private int n;
    private SlotReader.SlotStatus status;

    public SetShooterServo(int n, SlotReader.SlotStatus status){
        this.n = n;
        this.status = status;
    }

    @Override
    public void initialize(){
        /*switch (status){
            case POLLEN:{
                robot.shooter.rampServos[n].set(OldShooter.RAMP_POLLEN_POS);
                break;
            }
            case NECTAR:{
                robot.shooter.rampServos[n].set(OldShooter.RAMP_NECTAR_POS);
                break;
            }
            default:{
                robot.shooter.rampServos[n].set(OldShooter.RAMP_POLLEN_POS);
                break;
            }
        }*/
    }

    @Override
    public void execute(){
        this.initialize();
    }

    @Override
    public boolean isFinished(){return true;}
}
