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

public class Constants {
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
        c.xPodOffset.set(2.221400643896869);//new
        c.yPodOffset.set(2.592529236801027);//new
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.5699347165302252);
                Controller secondaryTranslationalForward = Controller.proportional(0.21057564882181717);
                Controller primaryTranslationalLateral = Controller.proportional(1.4906895557683373);
                Controller secondaryTranslationalLateral = Controller.proportional(0.5507699588978748);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.015003571678738052));
                c.brake.set(Controller.proportionalFeedforward(0.012753035926927343));

                c.headingFeedback.set(Controller.proportional(11.239544737908984));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.0709814373551336, 0.009137991661554651));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11733710683312068, 0.05633058615592601));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0013286238911555204, 0.0022030973513159375));

                c.maxAchievableForwardVelocity.set(68.71869475529516);
                c.maxAchievableStrafeVelocity.set(34.639794313366664);
                c.naturalForwardDeceleration.set(45.28471590454001);
                c.naturalStrafeDeceleration.set(70.94415104896048);
            }
    );
}