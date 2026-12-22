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
        c.xPodOffset.set(2.7150654229592153);
        c.yPodOffset.set(3.7270853838582676);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.6126287912316188);
                Controller secondaryTranslationalForward = Controller.proportional(0.22634996861729553);
                Controller primaryTranslationalLateral = Controller.proportional(1.3979899086586083);
                Controller secondaryTranslationalLateral = Controller.proportional(0.51651991627102);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.0167837966690543));
                c.brake.set(Controller.proportionalFeedforward(0.014266227168696155));

//                c.headingFeedback.set(Controller.proportional(14.04710982857881));
                c.headingFeedback.set(Controller.proportional(10.04710982857881));
                //c.headingFeedback.set(Controller.pid(10.04710982857881, 0, 0.05));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.08380275896114266, 0.007312922427248088));

                c.linearBrakeCoefficients.set(Matrix.diag(0.09160007823695969, 0.06098887688184105));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0020522168744235825, 0.0021668730738301444));

                c.maxAchievableForwardVelocity.set(73.75585957723125);
                c.maxAchievableStrafeVelocity.set(51.21119884168585);
                c.naturalForwardDeceleration.set(52.26477000482508);
                c.naturalStrafeDeceleration.set(85.58812105495154);
            }
    );

}