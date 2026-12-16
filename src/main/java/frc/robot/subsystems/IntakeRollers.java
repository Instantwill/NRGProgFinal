package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeRollers extends SubsystemBase {

    private final TalonFX RollerMotor = new TalonFX(2);
    private static final double MotorSpeed = 0.75;

    public IntakeRollers() {

    }

    public void intake(){
        RollerMotor.set(MotorSpeed);
    }

    public void outtake(){
        RollerMotor.set(-MotorSpeed);
    }

    public void stop(){
        RollerMotor.stopMotor();
    }

    @Override
    public void periodic() {

    }
}