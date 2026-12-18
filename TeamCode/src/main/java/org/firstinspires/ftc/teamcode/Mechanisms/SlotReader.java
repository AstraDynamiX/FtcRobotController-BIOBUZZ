package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.SubsystemBase;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


public class SlotReader extends SubsystemBase
{
    ElapsedTime[] timer = new ElapsedTime[]
    {new ElapsedTime(), new ElapsedTime(), new ElapsedTime(), new ElapsedTime()};

    private final RevColorSensorV3[] slotSensors = new RevColorSensorV3[4];

    private float[][] slotColors = new float[4][4];
    private double[] slotDistances = new double[4];

    public enum SlotStatus
    {
        POLLEN,
        NECTAR,
        EMPTY
    }

    private SlotStatus[] prevSlotStatuses = new SlotStatus[]
    {SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY};

    private SlotStatus[] lockedSlotStatuses = new SlotStatus[]
    {SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY};


    public SlotReader(HardwareMap hardwareMap)
    {
        for (int i = 0; i < 4; i++)
        {slotSensors[i] = hardwareMap.get(RevColorSensorV3.class, "slot" + i);}
    }

    public void initialize()
    {
        slotSensors[0].setGain(6);
        slotSensors[1].setGain(7);
        slotSensors[2].setGain(7);
        slotSensors[3].setGain(12);

        for (int i = 0; i < 4; i++)
        {timer[i].startTime();}
    }


    public void ResetSlotStatuses()
    {
        prevSlotStatuses = new SlotStatus[]
        {SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY};
        lockedSlotStatuses = new SlotStatus[]
        {SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY, SlotStatus.EMPTY};
    }

    public float[][] getRawColors()
    {return slotColors;}

    public double[] getDistances()
    {return slotDistances;}

    public SlotStatus[] getCurrentSlotStatuses()
    {return prevSlotStatuses;}

    public SlotStatus[] getLockedSlotStatuses()
    {
        for (int i = 0; i < 4; i++)
        {
            // Ignore stabilization timer in case of quick Shoot command
            if (lockedSlotStatuses[i] == SlotStatus.EMPTY)
            {lockedSlotStatuses[i] = prevSlotStatuses[i];}
        }
        return lockedSlotStatuses;
    }


    public void normal()
    {
        for (int i = 0; i < 4; i++)
        {
            SlotStatus[] curSlotStatuses = new SlotStatus[4];

            NormalizedRGBA colors = slotSensors[i].getNormalizedColors();
            slotDistances[i] = slotSensors[i].getDistance(DistanceUnit.MM);

            slotColors[i][0] = colors.red;
            slotColors[i][1] = colors.green;
            slotColors[i][2] = colors.blue;
            slotColors[i][3] = colors.alpha;

            if (slotDistances[i] >= 45)
            {curSlotStatuses[i] = SlotStatus.EMPTY;}
            else
            {
                if (slotColors[i][0] > 0.3 && slotColors[i][1] > 0.4)
                {curSlotStatuses[i] = SlotStatus.POLLEN;}
                else {curSlotStatuses[i] = SlotStatus.NECTAR;}
            }

            // Wait and check if reading changes. If stable, lock it in for shooting use
            if (curSlotStatuses[i] == SlotStatus.EMPTY || prevSlotStatuses[i] != curSlotStatuses[i])
            {timer[i].reset();}
            if (timer[i].milliseconds() >= 1000 && lockedSlotStatuses[i] == SlotStatus.EMPTY)
            {lockedSlotStatuses[i] = curSlotStatuses[i];}

            prevSlotStatuses[i] = curSlotStatuses[i];
        }
    }

    public void periodic() {this.normal();}

}
