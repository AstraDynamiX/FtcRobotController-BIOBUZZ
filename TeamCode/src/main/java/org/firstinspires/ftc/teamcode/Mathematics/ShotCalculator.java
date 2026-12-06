package org.firstinspires.ftc.teamcode.Mathematics;

public class ShotCalculator {

    public static final Vector3d gravitationalAcceleration = new Vector3d(0,0, -9.81);

    @Deprecated

    public static Vector3d computeInitialShotTargetVelocityObsolete(Vector3d start, Vector3d apex){
        if(start.getZ() >= apex.getZ()){
            return new Vector3d(Double.NaN, Double.NaN, Double.NaN);
        }
        Vector3d velocity;
        double apexTime = Math.sqrt(apex.substract(start).dotProduct(gravitationalAcceleration) * (-2.0) / gravitationalAcceleration.dotProduct(gravitationalAcceleration));
        velocity = apex.substract(start).scalarMultiplication(1/apexTime).substract(gravitationalAcceleration.scalarMultiplication(0.5).scalarMultiplication(apexTime));
        return velocity;
    }

    public static Vector3d computeInitialShotTargetVelocity(Vector3d start, Vector3d target, Vector3d launchDirection) {

        Vector3d displacement = target.substract(start);
        Vector3d direction = launchDirection.normalized();

        double a = 0.5 * gravitationalAcceleration.dotProduct(gravitationalAcceleration);
        double b = -displacement.dotProduct(gravitationalAcceleration);
        double c = -0.5 * displacement.dotProduct(displacement);

        double discriminant = b * b - 4 * a * c;

        if (discriminant < 0) {
            return new Vector3d(Double.NaN, Double.NaN, Double.NaN);
        }

        double tSquared = (-b + Math.sqrt(discriminant)) / (2 * a);

        if (tSquared <= 0) {
            return new Vector3d(Double.NaN, Double.NaN, Double.NaN);
        }

        double t = Math.sqrt(tSquared);

        Vector3d velocity = displacement
                .substract(gravitationalAcceleration.scalarMultiplication(0.5 * t * t))
                .scalarMultiplication(1.0 / t);

        // Check whether the calculated velocity matches
        // the required fixed launch direction.
        double speed = velocity.dotProduct(direction);

        Vector3d expectedVelocity = direction.scalarMultiplication(speed);

        Vector3d error = velocity.substract(expectedVelocity);

        if (error.dotProduct(error) > 1e-8 || speed <= 0) {
            return new Vector3d(Double.NaN, Double.NaN, Double.NaN);
        }

        return expectedVelocity;
    }




    public static double rpmForTargetBallSpeed(double targetBallSpeed){
        if(targetBallSpeed < 0){return Double.NaN;}
        return Double.NaN;

    }
    
}
