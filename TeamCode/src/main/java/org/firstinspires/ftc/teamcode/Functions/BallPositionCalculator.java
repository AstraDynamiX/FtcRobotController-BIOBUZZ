package org.firstinspires.ftc.teamcode.Functions;

import org.firstinspires.ftc.teamcode.Functions.Vector3d;
import org.firstinspires.ftc.teamcode.Mechanisms.Camera;

public class BallPositionCalculator {

    //80% AI made, not 100% sure it works


    // Camera intrinsics
    private final double fx, fy, cx, cy;

    // Camera position relative to robot (meters)
    private final Vector3d cameraPosition;

    // Camera orientation (radians)
    private final double yaw, pitch, roll;

    // Physical ball radius (meters)
    private double ballRadius;

    public BallPositionCalculator(
            double fx, double fy,
            double cx, double cy,
            Vector3d cameraPosition,
            double yawDegrees,
            double pitchDegrees,
            double rollDegrees
    ) {
        this.fx = fx;
        this.fy = fy;
        this.cx = cx;
        this.cy = cy;

        this.cameraPosition = cameraPosition;

        this.yaw = Math.toRadians(yawDegrees);
        this.pitch = Math.toRadians(pitchDegrees);
        this.roll = Math.toRadians(rollDegrees);
    }

    /**
     * Converts pixel coordinates to robot-relative coordinates.
     *
     * Coordinate system:
     * X = right
     * Y = forward
     * Z = up
     *
     * Assumes the ball is resting on a flat floor.
     *
     * @return {x, y, z} in meters, or null if no valid
     *         forward ray-plane intersection exists.
     */
    public Vector3d calculate(Camera.Pixel pixel, double ballRadius) {
        //ballRadius is in meters

        // 1. Pixel -> normalized camera ray
        double x = (pixel.x - cx) / fx;
        double y = (pixel.y - cy) / fy;

        // 2. OpenCV camera axes -> robot axes
        double dx = x;
        double dy = 1.0;
        double dz = -y;

        // 3. Apply roll (rotation around forward/Y axis)
        double cr = Math.cos(roll);
        double sr = Math.sin(roll);

        double rx = dx * cr + dz * sr;
        double ry = dy;
        double rz = -dx * sr + dz * cr;

        dx = rx;
        dy = ry;
        dz = rz;

        // 4. Apply pitch (rotation around right/X axis)
        double cp = Math.cos(pitch);
        double sp = Math.sin(pitch);

        rx = dx;
        ry = dy * cp - dz * sp;
        rz = dy * sp + dz * cp;

        dx = rx;
        dy = ry;
        dz = rz;

        // 5. Apply yaw (rotation around up/Z axis)
        double cyaw = Math.cos(yaw);
        double syaw = Math.sin(yaw);

        rx = dx * cyaw - dy * syaw;
        ry = dx * syaw + dy * cyaw;
        rz = dz;

        dx = rx;
        dy = ry;
        dz = rz;

        // 6. Intersect ray with ball-center height
        if (Math.abs(dz) < 1e-6) {
            return null;
        }

        double t = (ballRadius - cameraPosition.getZ()) / dz;

        // Intersection must be in front of camera
        if (t <= 0) {
            return null;
        }

        // 7. Calculate robot-relative position
        double ballX = cameraPosition.getX() + t * dx;
        double ballY = cameraPosition.getY() + t * dy;
        double ballZ = ballRadius;

        return  new Vector3d(ballX, ballY, ballZ);
    }
}