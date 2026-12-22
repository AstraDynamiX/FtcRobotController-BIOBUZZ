package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.config.ValueProvider;
import com.acmerobotics.dashboard.config.reflection.ReflectionConfig;
import com.acmerobotics.dashboard.config.variable.CustomVariable;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.RobotLog;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

@Config
@TeleOp(name = "Dashboard Config Diagnostic")
@Disabled
public class DashboardConfigDiagnostic extends LinearOpMode {

    public static double TEST = 11;
    private int counter = 0;

    private static final String TAG = "DASH_CONFIG_TEST";

    @Override
    public void runOpMode() {

        Class<?> clazz = DashboardConfigDiagnostic.class;

        // TEST 1: Is the annotation visible at runtime?
        boolean annotationPresent =
                clazz.isAnnotationPresent(Config.class);

        RobotLog.ii(
                TAG,
                "Annotation present: %s",
                annotationPresent
        );


        FtcDashboard.getInstance().addConfigVariable(
                "PROVIDER_TEST",
                "VALUE",
                new ValueProvider<Double>() {

                    @Override
                    public Double get() {
                        return TEST;
                    }

                    @Override
                    public void set(Double value) {
                        RobotLog.ii(
                                TAG,
                                "Provider received: %f",
                                value
                        );


                        counter = counter+1;
                        TEST = value;
                    }
                }
        );

        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            telemetry.addData("TEST_VALUE", TEST);
            telemetry.addData("Counter", counter);
            telemetry.addData("Dash: ", FtcDashboard.getInstance().isEnabled());

            telemetry.update();

            sleep(100);
        }
    }
}