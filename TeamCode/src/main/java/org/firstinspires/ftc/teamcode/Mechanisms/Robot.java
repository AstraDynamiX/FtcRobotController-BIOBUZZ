package org.firstinspires.ftc.teamcode.Mechanisms;

import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.Subsystem;

import org.firstinspires.ftc.teamcode.Mechanisms.simple.SimpleShooter;

// Singleton Robot class
public class Robot extends com.seattlesolvers.solverslib.command.Robot
{
    private static final Robot instance = new Robot();
    public static Robot getInstance() {
        return instance;
    }

    public enum OP_MODE_TYPE
    {
        AUTO,
        TELEOP
    }

    public enum AllianceColor
    {
        BLUE(1), RED(-1);

        private final int multiplier;

        AllianceColor(int multiplier) {
            this.multiplier = multiplier;
        }

        public int getMultiplier() {
            return multiplier;
        }
    }

    public static double VOLTAGE_SENSOR_POLLING_RATE = 5; // Hertz

    public Drive drive;
    public Shooter shooter;
    public Lift lift;
    public Intake intake;
    public SlotReader slotReader;
    public FlowerRamp flowerRamp;
    public Camera camera;

    public VoltageSensor voltageSensor;
    public ElapsedTime voltageTimer;
    private double cachedVoltage;

    public void init(HardwareMap hardwareMap, OP_MODE_TYPE opModeType)
    {
        drive = new Drive(hardwareMap);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap);
        lift = new Lift(hardwareMap);
        flowerRamp = new FlowerRamp(hardwareMap);
        //camera = new Camera(hardwareMap);
        slotReader = new SlotReader(hardwareMap);

        voltageSensor = hardwareMap.voltageSensor.iterator().next();
    }

    public void start(Pose startPose)
    {
        drive.initialize(startPose);
        intake.initialize();
        shooter.initialize();
        lift.initialize();
        flowerRamp.initialize();
        //camera.initialize(AllianceColor.BLUE);
        slotReader.initialize();
    }

    public void start()
    {this.start(new Pose(0,0,0));}

    public double getVoltage()
    {
        // this is chopped for loop times
        if (voltageTimer == null)
        {
            cachedVoltage = voltageSensor.getVoltage();
            voltageTimer = new ElapsedTime();
            voltageTimer.reset();
        }
        else if (voltageTimer.milliseconds() > (1.0 / VOLTAGE_SENSOR_POLLING_RATE) * 1000)
        {cachedVoltage = voltageSensor.getVoltage();}

        if (Double.isNaN(cachedVoltage) || cachedVoltage <= 0)
        {cachedVoltage = 999;}
        return cachedVoltage;
    }


    public static boolean isDisabled = false;

    /**
     * Following code is copy-pasted from the example provided by Seattle Solvers
     */
    public void reset() {CommandScheduler.getInstance().reset();}
    public void run() {CommandScheduler.getInstance().run();}
    public void schedule(Command... commands) {CommandScheduler.getInstance().schedule(commands);}
    public void register(Subsystem... subsystems) {CommandScheduler.getInstance().registerSubsystem(subsystems);}

    public static void disable() {isDisabled = true;}
    public static void enable() {isDisabled = false;}

    /**
     * Method to automatically set all hubs to bulk read, greatly reducing loop times.
     * @param hwMap hardwareMap to access hub objects
     * @param cachingMode the mode in which the hubs operate during bulk reading/caching.
     *                    MANUAL mode is highly recommended and comes to the user with no
     *                    extra work and doesn't read any hardware more than once per loop,
     *                    while AUTO enables bulk reads but will conduct a bulk read any time
     *                    a specific hardware is read the second time, even in a loop,
     *                    potentially leading to worse loop times.
     */
    public void setBulkReading(HardwareMap hwMap, LynxModule.BulkCachingMode cachingMode)
    {CommandScheduler.getInstance().setBulkReading(hwMap, cachingMode);}


}
