package org.firstinspires.ftc.teamcode.pedro.custom;

import com.pedropathing.config.Configuration;
import com.pedropathing.config.ConfigVar;
import com.pedropathing.revhub.drivetrains.MecanumConfig;

public class CompensatedMecanumConfig {
    public final ConfigVar<MecanumConfig> mecanumConfig = ConfigVar.required();
    public final ConfigVar<Double> STRAFE_YAW_COMPENSATION = ConfigVar.required();
    public final ConfigVar<Double> STRAFE_RIGHT_COMPENSATION = ConfigVar.of(0.0);
    public final ConfigVar<Double> STRAFE_LEFT_COMPENSATION = ConfigVar.of(0.0);
    public final ConfigVar<Boolean> USE_ASYMMETRIC_COMPENSATION = ConfigVar.of(false);


    public CompensatedMecanumConfig(Configuration<CompensatedMecanumConfig> config){
        config.configure(this);
    }

    public MecanumConfig getMecanumConfig() {
        return mecanumConfig.get();
    }
}
