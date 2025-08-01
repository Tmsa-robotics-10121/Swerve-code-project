package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ElevatorSubsystem extends SubsystemBase {
    private final SparkMax elevator = new SparkMax(22, MotorType.kBrushless);
    private final RelativeEncoder encoder = elevator.getEncoder();
    private final PIDController pid = new PIDController(0.2, 0, 0);
    private final Debouncer zeroing = new Debouncer(0.2);

    public static final double GRAVITY_COMP = 0.02;
    public static final double LEVEL2 = 16.7;
    public static final double LEVEL3 = 37.9;

    public ElevatorSubsystem() {
        encoder.setPosition(0);
    }

    public void moveTo(double targetPos) {
        double speed = pid.calculate(encoder.getPosition(), targetPos);
        elevator.set(Math.max(-0.5, Math.min(0.5, speed)));
    }

    public void zeroElevator() {
        elevator.set(-0.2);
        if (zeroing.calculate(Math.abs(elevator.getOutputCurrent()) > 20)) {
            encoder.setPosition(0);
            elevator.set(0);
        }
    }

    public void holdPosition() {
        elevator.set(GRAVITY_COMP);
    }
}
