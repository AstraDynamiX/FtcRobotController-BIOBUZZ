package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.teamcode.Functions.Vector3d;

public class Camera extends SubsystemBase
{
    private Limelight3A limelight;
    private LLResult result;

    public enum PIPELINE
    {
        POLEN(0), BLUE(1), RED(2), APRIL_TAGS(3);

        private final int number;

        PIPELINE(int number) {
            this.number = number;
        }

        public int getNumber() {
            return number;
        }
    }


    public Camera(HardwareMap hardwareMap)
    {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
    }

    public void initialize()
    {
        limelight.start();
        limelight.setPollRateHz(30);
        limelight.start();
        this.setPipeline(PIPELINE.APRIL_TAGS);
    }

    public void setPipeline(PIPELINE pipeline)
    {limelight.pipelineSwitch(pipeline.getNumber());}
    public int getPipeline()
    {return result.getPipelineIndex();}

    public org.firstinspires.ftc.robotcore.external.navigation.Pose3D getLimelightPos(){
        Pose3D limelightPose = null;
        if (result != null && result.isValid()) {
            Pose3D botpose = result.getBotpose();
            if (botpose != null) {
                limelightPose = botpose;
            }
        }
        return limelightPose;
    }


}
