package org.firstinspires.ftc.teamcode.Functions;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

import com.seattlesolvers.solverslib.geometry.Vector2d;

/*
 *   This is a class for 3d vector math.
 *   The methods used in thic class are not necessarely
 *   the most efficent compute-wise. However, they work.
 * */
public class Vector3d {
    private double x;
    private double y;
    private double z;

    public static Vector3d infiniteVector = new Vector3d(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
    public static Vector3d originVector = new Vector3d(0.0, 0.0, 0.0);

    public Vector3d (Vector2d v, double h){
        this.x=v.getX();
        this.y=v.getY();
        this.z=h;
    }

    public Vector3d (double x, double y, double z){
        this.x=x;
        this.y=y;
        this.z=z;
    }

    public double getX() {return x;}
    public double getY() {return y;}
    public double getZ() {return z;}

    @CheckResult
    public Vector3d add(@NonNull Vector3d v){
        return new Vector3d(this.getX() + v.getX(),
                this.getY() + v.getY(),
                this.getZ() + v.getZ());
    }

    @CheckResult
    public Vector3d substract(@NonNull Vector3d v){
        return new Vector3d(
                this.getX() - v.getX(),
                this.getY() - v.getY(),
                this.getZ() - v.getZ()
        );
    }

    @CheckResult
    public double dotProduct(@NonNull Vector3d v){
        return (this.getX() * v.getX()) + (this.getY() * v.getY()) + (this.getZ() * v.getZ());
    }

    public double modulus(){
        return Math.sqrt(this.dotProduct(this));
    }

    @CheckResult
    public Vector3d scalarMultiplication(double multiplier){
        return new Vector3d(this.getX() * multiplier, this.getY() * multiplier, this.getZ() * multiplier);
    }

    @CheckResult
    public Vector3d crossProduct(@NonNull Vector3d v){
        return new Vector3d(
                (this.getY() * v.getZ()) - (this.getZ() * v.getY()),
                (this.getZ() * v.getX()) - (this.getX() * v.getZ()),
                (this.getX() * v.getY()) - (this.getY() * v.getX())
        );
    }

    @CheckResult
    public Vector3d projectedOn(@NonNull Vector3d v){
        return v.scalarMultiplication(this.dotProduct(v)/v.dotProduct(v));
    }

    public double distanceTo(Vector3d v){
        return this.substract(v).modulus();
    }

    @CheckResult
    public Vector3d hadamardProduct(@NonNull Vector3d v){ //element-wise product
        return new Vector3d(
                this.getX() * v.getX(),
                this.getY() * v.getY(),
                this.getY() * v.getZ()
        );
    }

    public Vector2d toVector2d(){
        return new Vector2d(this.getX(), this.getY());
    }

    public Vector3d normalized(){
        return this.scalarMultiplication(1/this.modulus());
    }
}