package org.firstinspires.ftc.teamcode.Functions;

import com.seattlesolvers.solverslib.util.InterpLUT;

public class ShootingCalculator {

    private static InterpLUT lut = new InterpLUT()
            .add(0,0) ///TODO: add values
            .createLUT();


    public static double getRequiredVelocity(double distance){
        return lut.get(distance);
    }
}
