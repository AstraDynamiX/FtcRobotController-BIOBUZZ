package org.firstinspires.ftc.teamcode.Commands;

import com.pedropathing.math.Pose;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandGroupBase;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.elementary.Fire;
import org.firstinspires.ftc.teamcode.Commands.elementary.PrepareToShoot;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot;

//UNFINISHED
public class FullShoot extends CommandGroupBase {
    private Robot robot;



    public FullShoot(Pose pose){
        throw new UnsupportedOperationException("This instantioation is not currently supported!");
    }

    public FullShoot(double targetVel){
        new SequentialCommandGroup(
                new PrepareToShoot(),
                new WaitCommand(1000),
                new Fire(3000)
        );
    }

    @Override
    public void addCommands(Command... commands) {

    }
}
