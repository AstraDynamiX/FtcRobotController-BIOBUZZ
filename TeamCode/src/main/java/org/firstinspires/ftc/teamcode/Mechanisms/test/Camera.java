package org.firstinspires.ftc.teamcode.Mechanisms.test;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;

public class Camera extends SubsystemBase
{
    private Limelight3A limelight;

    public enum PIPELINE {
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
        this.setPipeline(PIPELINE.APRIL_TAGS);
    }

    public void setPipeline(PIPELINE pipeline)
    {limelight.pipelineSwitch(pipeline.getNumber());}


}
