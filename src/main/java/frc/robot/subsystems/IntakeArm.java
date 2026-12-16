package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeArm extends SubsystemBase {

    private final TalonFX IntakeMotor = new TalonFX(1);
    private static final double StowAngle = 0;
    private static final double ExtendedAngle = 90;
    private static final double MotorOutput = 0.25;
    private static final double AngleTolerance = 2;

    public IntakeArm() {
        IntakeMotor.setPosition(0);
    }

    public double getAngle(){
        double rotations = IntakeMotor.getPosition().getValueAsDouble();
        return rotations * 360;
    }     

    public void movething(double targetAngle){
        if (getAngle() < targetAngle){
            IntakeMotor.set(MotorOutput);
        }
        if (getAngle() > targetAngle){
            IntakeMotor.set(-MotorOutput);
        }
        else{
            IntakeMotor.stopMotor();
        }
    }

    public void stop(){
        IntakeMotor.stopMotor();
    }

    public boolean atAngle(double targetAngle){
        return Math.abs(targetAngle - getAngle()) <= AngleTolerance;    
    }
    
    @Override
    public void periodic() {

    }
}