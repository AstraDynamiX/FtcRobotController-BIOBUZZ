package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;


public class SlotReading extends SubsystemBase
{
    public enum SlotStatus
    {
        POLLEN,
        NECTAR,
        EMPTY
    }

    private final RevColorSensorV3[] slotSensors = new RevColorSensorV3[4];

    private SlotStatus[] slotStatuses = new SlotStatus[] {
            SlotStatus.NECTAR,
            SlotStatus.NECTAR,
            SlotStatus.NECTAR,
            SlotStatus.NECTAR
    };


    public SlotReading(HardwareMap hardwareMap)
    {
        for (int i = 0; i < 4; i++)
        {slotSensors[i] = hardwareMap.get(RevColorSensorV3.class, "slotSensor" + i);}
    }

    public void initialize()
    {

    }

    public void readSlots()
    {
        //TODO: color sensor logic for determining type of ball in each slot
        // (can be combined with function below)
    }

    public SlotStatus[] getSlotStatuses()
    {return slotStatuses;}

}
