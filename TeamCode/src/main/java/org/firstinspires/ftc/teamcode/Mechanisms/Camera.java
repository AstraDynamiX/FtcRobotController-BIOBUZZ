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
import org.firstinspires.ftc.teamcode.Functions.BallPositionCalculator;
import org.firstinspires.ftc.teamcode.Functions.Vector3d;
import org.firstinspires.ftc.teamcode.Mechanisms.Robot.AllianceColor;

import java.util.ArrayList;

public class Camera extends SubsystemBase
{
    public class Pixel{
        public int x;
        public int y;
        public Pixel(int x, int y){
            this.x = x;
            this.y = y;
        }
    }
    private static final double POLLEN_RADIUS = 1; //in meters ///TODO: this
    private static final double NECTAR_RADIUS = 1; //in meters ///TODO: this
    private Limelight3A limelight;
    private LLResult result;
    private AllianceColor allianceColor;
    private boolean isHiveTipped = false;
    private BallPositionCalculator calculator;

    public enum PIPELINE
    {
        POLEN(0), BLUE(1), RED(2), APRIL_TAGS_RED(3), APRIL_TAGS_BLUE(4);

        private final int number;

        PIPELINE(int number) {
            this.number = number;
        }

        public int getNumber() {
            return number;
        }
    }
    public PIPELINE pipeline;


    public Camera(HardwareMap hardwareMap)
    {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
    }

    public void initialize(AllianceColor allianceColor)
    {
        limelight.start();
        limelight.setPollRateHz(30);
        limelight.start();
        this.allianceColor = allianceColor;
        if (allianceColor == AllianceColor.RED){
            this.setPipeline(PIPELINE.APRIL_TAGS_RED);
        }
        if (allianceColor == AllianceColor.BLUE){
            this.setPipeline(PIPELINE.APRIL_TAGS_BLUE);
        }
        //calculator = new BallPositionCalculator() ///TODO: this
    }

    public void setPipeline(PIPELINE pipeline)
    {
        limelight.pipelineSwitch(pipeline.getNumber());
        this.pipeline = pipeline;
    }
    public int getPipeline()
    {return result.getPipelineIndex();}
    public boolean resultMatchesPipeline()
    {return result.getPipelineIndex() == getPipeline();}
    public boolean isHiveTipped()
    {return isHiveTipped;}
    public double getLatestStaleness()
    {return result.getStaleness();}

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

    public ArrayList<Pixel> getRawBallCenters(LLResult result){
        ArrayList<Pixel> array = new ArrayList<>();
        if (pipeline != PIPELINE.POLEN && pipeline != PIPELINE.RED && pipeline != PIPELINE.BLUE){
            throw new IllegalStateException("The current limelight pipeline does not support the method getRawBallCenters()");
        }
        for(int i = 0; i<result.getPythonOutput().length; i+=2){
            array.add(new Pixel((int)result.getPythonOutput()[i], (int)result.getPythonOutput()[i+1]));
        }
        return array;
    }

    public ArrayList<Vector3d> getPollenLocations(LLResult result){
        ArrayList<Pixel> centers = this.getRawBallCenters(result);
        ArrayList<Vector3d> positions = new ArrayList<>();
        for(Pixel p : centers){
            positions.add(calculator.calculate(p,POLLEN_RADIUS));
        }
        return positions;
    }
    public ArrayList<Vector3d> getNectarLocations(LLResult result){
        ArrayList<Pixel> centers = this.getRawBallCenters(result);
        ArrayList<Vector3d> positions = new ArrayList<Vector3d>();
        for(Pixel p : centers){
            positions.add(calculator.calculate(p,NECTAR_RADIUS));
        }
        return positions;
    }

    public void normal(){
        result = limelight.getLatestResult();
        if (!resultMatchesPipeline()){return;}
        if(pipeline == PIPELINE.APRIL_TAGS_BLUE || pipeline == PIPELINE.APRIL_TAGS_RED){
            if(result.isValid() && result!=null){
                //daca vede vreun april tag de culoarea noastra
                //inseamna ca vede de jos hive-ul
                isHiveTipped = true;
            }
        }
    }

    public void periodic(){
        this.normal();
    }


}
