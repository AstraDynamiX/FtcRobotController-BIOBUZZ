package org.firstinspires.ftc.teamcode.Commands.elementary;

import com.seattlesolvers.solverslib.command.CommandBase;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

import org.firstinspires.ftc.teamcode.Mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.Mechanisms.SlotReader;

public class SwitchShooterServo extends CommandBase {
    private Robot robot;
    private int n;
    private static double TOLERANCE = 5e-4;

    public SwitchShooterServo(int n){
        this.n = n;
    }

    @Override
    public void initialize(){
        if(robot.shooter.rampServos[n]!=null){
            if(Math.abs(robot.shooter.rampServos[n].get() - Shooter.RAMP_NECTAR_POS) > TOLERANCE){
                robot.slotReader.lockedSlotStatuses[n] = SlotReader.SlotStatus.NECTAR;
                robot.shooter.rampServos[n].set(Shooter.RAMP_NECTAR_POS);
            } else {
                robot.slotReader.lockedSlotStatuses[n] = SlotReader.SlotStatus.POLLEN;
                robot.shooter.rampServos[n].set(Shooter.RAMP_POLLEN_POS);
            }
        }
    }

    @Override
    public boolean isFinished(){return true;}
}
