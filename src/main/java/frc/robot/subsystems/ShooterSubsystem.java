package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import au.grapplerobotics.LaserCan;
import au.grapplerobotics.interfaces.LaserCanInterface;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ShooterSubsystem extends SubsystemBase {
    private final SparkMax shooter = new SparkMax(21, MotorType.kBrushless);
    private final LaserCan laserIn = new LaserCan(20);
    private final LaserCan laserOut = new LaserCan(21);
    private boolean manualOverride = false;

    public void lasershooter() {
        if (manualOverride) return;
        LaserCanInterface.Measurement in = laserIn.getMeasurement();
        LaserCanInterface.Measurement out = laserOut.getMeasurement();

        if (in.distance_mm < 50 && in.distance_mm != 0 && out.distance_mm > 60) {
            shooter.set(0.3);
        } else {
            shooter.set(0);
        }
    }

    public void runShooter() {
        manualOverride = true;
        shooter.set(0.3); 
    }

    public void stopShooter() {
        manualOverride = false;
        shooter.set(0); 

        
    }

} 
