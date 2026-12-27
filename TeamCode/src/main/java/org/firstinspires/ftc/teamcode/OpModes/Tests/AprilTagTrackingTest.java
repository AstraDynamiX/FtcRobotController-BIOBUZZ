package org.firstinspires.ftc.teamcode.OpModes.Tests;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.Mechanisms.LocalizationBoard;
import org.firstinspires.ftc.teamcode.pedro.Constants;


@TeleOp(group = "tests")
public class AprilTagTrackingTest extends OpMode
{
    private final double MOTOR_MULTIPLIER = 0.75;
    private final double STRAFE_MULTIPLIER = 1.1;

    private final LocalizationBoard LocalizationBoard = new LocalizationBoard();
    private Follower follower;

    public static Pose startingPose;


    @Override
    public void init()
    {
        /*follower = Constants.createFollower(hardwareMap);
        follower.setStartingPose(startingPose == null ? new Pose(0, 0, 0) : startingPose);*/
        //TODO Update with new PedroPathing terms
        //follower.update();

        LocalizationBoard.init(hardwareMap/*, follower*/);
        LocalizationBoard.SetLimelightPipelineId(3);
    }

    @Override
    public void start()
    {
        LocalizationBoard.start();
        //follower.startTeleopDrive(true);
    }

    @Override
    public void loop()
    {
        /*follower.setTeleOpDrive(
                -gamepad1.left_stick_y * MOTOR_MULTIPLIER / (gamepad1.left_trigger+1),
                -gamepad1.left_stick_x * MOTOR_MULTIPLIER * STRAFE_MULTIPLIER / (gamepad1.left_trigger+1),
                -gamepad1.right_stick_x * MOTOR_MULTIPLIER / (gamepad1.left_trigger+1),
                true
        );
        follower.update();*/
        double[] tagDimensions = LocalizationBoard.GetAprilTagPosition();

        telemetry.addData("USING CAMERA", LocalizationBoard.IsUsingCamera());
        telemetry.addData("RANGE", tagDimensions[0]);
        telemetry.addData("BEARING", Math.toDegrees(tagDimensions[1]));
        telemetry.addData("IMU HEADING", LocalizationBoard.GetIMUHeading());
        YawPitchRollAngles ypra = LocalizationBoard.GetCameraOrientation();
        telemetry.addData("YAW", ypra.getYaw());
        telemetry.addData("PITCH", ypra.getPitch());
        telemetry.addData("ROLL", ypra.getRoll());
    }

    @Override
    public void stop()
    {
        LocalizationBoard.stop();
    }

}