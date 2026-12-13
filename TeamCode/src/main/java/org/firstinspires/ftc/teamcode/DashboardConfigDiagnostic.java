package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.config.reflection.ReflectionConfig;
import com.acmerobotics.dashboard.config.variable.CustomVariable;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.RobotLog;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

@Config
@TeleOp(name = "Dashboard Config Diagnostic")
public class DashboardConfigDiagnostic extends LinearOpMode {

    public static volatile double TEST_VALUE = 123.456;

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

        // TEST 2: Can Java reflection discover the field?
        boolean fieldValid = false;

        try {
            Field field = clazz.getField("TEST_VALUE");

            int modifiers = field.getModifiers();

            fieldValid =
                    Modifier.isPublic(modifiers)
                            && Modifier.isStatic(modifiers)
                            && !Modifier.isFinal(modifiers);

            RobotLog.ii(
                    TAG,
                    "Field valid: %s",
                    fieldValid
            );

            RobotLog.ii(
                    TAG,
                    "Field value: %f",
                    field.getDouble(null)
            );

        } catch (Exception e) {
            RobotLog.ee(TAG, e, "Reflection failed");
        }

        // TEST 3: Can Dashboard create a config representation?
        boolean reflectionConfigWorks = false;
        CustomVariable variable = null;

        try {
            variable =
                    ReflectionConfig.createVariableFromClass(clazz);

            reflectionConfigWorks = variable != null;

            RobotLog.ii(
                    TAG,
                    "ReflectionConfig works: %s",
                    reflectionConfigWorks
            );

        } catch (Exception e) {
            RobotLog.ee(TAG, e, "ReflectionConfig failed");
        }

        // TEST 4: Manually register the class with Dashboard.
        boolean manualRegistrationWorks = false;

        try {
            if (variable != null) {

                final CustomVariable configVariable = variable;

                FtcDashboard.getInstance().withConfigRoot(
                        root -> root.putVariable(
                                "MANUAL_CONFIG_TEST",
                                configVariable
                        )
                );

                manualRegistrationWorks = true;
            }

        } catch (Exception e) {
            RobotLog.ee(TAG, e, "Manual registration failed");
        }

        RobotLog.ii(
                TAG,
                "Manual registration completed: %s",
                manualRegistrationWorks
        );

        telemetry.addData(
                "Annotation",
                annotationPresent ? "PASS" : "FAIL"
        );

        telemetry.addData(
                "Field reflection",
                fieldValid ? "PASS" : "FAIL"
        );

        telemetry.addData(
                "ReflectionConfig",
                reflectionConfigWorks ? "PASS" : "FAIL"
        );

        telemetry.addData(
                "Manual registration",
                manualRegistrationWorks ? "PASS" : "FAIL"
        );

        telemetry.addLine(
                "Check Dashboard for MANUAL_CONFIG_TEST"
        );

        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            telemetry.addData(
                    "TEST_VALUE",
                    TEST_VALUE
            );

            telemetry.update();

            sleep(100);
        }
    }
}