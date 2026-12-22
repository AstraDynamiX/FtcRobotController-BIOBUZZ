package org.firstinspires.ftc.teamcode.pedro;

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

public class Constants
{
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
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
                Controller primaryTranslationalForward = Controller.proportional(0.6656686174122426);
                Controller secondaryTranslationalForward = Controller.proportional(0.2459467671407786);
                Controller primaryTranslationalLateral = Controller.proportional(2.3240757974985002);
                Controller secondaryTranslationalLateral = Controller.proportional(0.8586839067266664);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.018635383383654537));
                c.brake.set(Controller.proportionalFeedforward(0.015840075876106356));

                c.headingFeedback.set(Controller.proportional(10.410344413954324));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06840884859961083, 0.007787069026418644));

                c.linearBrakeCoefficients.set(Matrix.diag(0.016115339166646217, 0.017055032385379927));
                c.quadraticBrakeCoefficients.set(Matrix.diag(1.1705534653275714E-4, 4.902575569729571E-4));

                c.maxAchievableForwardVelocity.set(63.12906635799885);
                c.maxAchievableStrafeVelocity.set(41.78120004572618);
                c.naturalForwardDeceleration.set(66.1416287863841);
                c.naturalStrafeDeceleration.set(69.13547451576218);
            }
    );

}