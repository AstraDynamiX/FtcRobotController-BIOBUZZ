package org.firstinspires.ftc.teamcode.pedro;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.pedro.custom.CompensatedMecanum;
import org.firstinspires.ftc.teamcode.pedro.custom.CompensatedMecanumConfig;

@Config
public class Constants
{
    public static double COAST = 0.018635383383654537;
    public static double BREAK = 0.015840075876106356;
    public static double HEADING_BREAK_X = 0.06840884859961083;
    public static double HEADING_BREAK_Y = 0.007787069026418644;
    public static double HEADING_FEEDBACK_P = 9;
    public static double HEADING_FEEDBACK_I = 0;
    public static double HEADING_FEEDBACK_D = 0.5;

    public static double P_T_F = 0.6656686174122426;
    public static double S_T_F = 0.2459467671407786;
    public static double P_T_L = 2.3240757974985002;
    public static double S_T_L = 0.8586839067266664;

    public static double STRAFE_YAW_COMPENSATION = 0.02;


    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new CompensatedMecanum(h, compensatedMecanumConfig),
                new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("lfWheel");
        c.frontRightName.set("rfWheel");
        c.backLeftName.set("lbWheel");
        c.backRightName.set("rbWheel");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static CompensatedMecanumConfig compensatedMecanumConfig = new CompensatedMecanumConfig(c ->{
        c.mecanumConfig.set(drivetrainConfig);
        c.USE_ASYMMETRIC_COMPENSATION.set(false);
        c.STRAFE_YAW_COMPENSATION.set(STRAFE_YAW_COMPENSATION);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(3.587096807524914);
        c.yPodOffset.set(-0.360117521811658);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                //Controller primaryTranslationalForward = Controller.proportional(0.6656686174122426);
                //Controller secondaryTranslationalForward = Controller.proportional(0.2459467671407786);
                //Controller primaryTranslationalLateral = Controller.proportional(2.3240757974985002);
                //Controller secondaryTranslationalLateral = Controller.proportional(0.8586839067266664);

                Controller primaryTranslationalForward = Controller.proportional(P_T_F);
                Controller secondaryTranslationalForward = Controller.proportional(S_T_F);
                Controller primaryTranslationalLateral = Controller.proportional(P_T_L);
                Controller secondaryTranslationalLateral = Controller.proportional(S_T_L);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                //c.coast.set(Controller.proportionalFeedforward(0.018635383383654537));
                //c.brake.set(Controller.proportionalFeedforward(0.015840075876106356));
                c.coast.set(Controller.proportionalFeedforward(COAST));
                c.brake.set(Controller.proportionalFeedforward(BREAK));

                //c.headingFeedback.set(Controller.proportional(11.410344413954324));
                c.headingFeedback.set(Controller.pid(HEADING_FEEDBACK_P, HEADING_FEEDBACK_I, HEADING_FEEDBACK_D));
                //c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06840884859961083, 0.007787069026418644));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(HEADING_BREAK_X, HEADING_BREAK_Y));

                //c.linearBrakeCoefficients.set(Matrix.diag(0.016115339166646217, 0.017055032385379927));
                c.linearBrakeCoefficients.set(Matrix.diag(0, 0));
                //c.quadraticBrakeCoefficients.set(Matrix.diag(1.1705534653275714E-4, 4.902575569729571E-4));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0, 0));

                c.maxAchievableForwardVelocity.set(63.12906635799885);
                c.maxAchievableStrafeVelocity.set(41.78120004572618);
                c.naturalForwardDeceleration.set(66.1416287863841);
                c.naturalStrafeDeceleration.set(69.13547451576218);


                //NEW\\
                c.headingDeviationTolerance.set(Math.toRadians(11.25)); //standard
                //c.headingDriveRatio.set(0.1);
                c.cosineScale.set(true);
            }
    );

}