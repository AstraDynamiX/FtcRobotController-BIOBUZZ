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
public class FullShoot extends SequentialCommandGroup {

    private Robot robot;

    public FullShoot(Pose pose) throws UnsupportedOperationException{
        robot = Robot.getInstance();

        addCommands(
                new PrepareToShoot(),
                new WaitCommand(1000),
                new Fire(pose)
        );
        addRequirements(robot.lift, robot.shooter);
    }

    public FullShoot(double targetVel){
        robot = Robot.getInstance();

        addCommands(
                new PrepareToShoot(),
                new WaitCommand(1000),
                new Fire(3000)
        );
        addRequirements(robot.lift, robot.shooter);
    }

}
