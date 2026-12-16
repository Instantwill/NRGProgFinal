package frc.robot.commands;
    
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.IntakeArm;
import frc.robot.subsystems.IntakeRollers;

public class IntakeCommands {
    
    public static Command extend(IntakeArm arm) {
        return Commands.runEnd(
            () -> arm.movething(90),
            () -> arm.stop(),
            arm
        ).until(() -> arm.atAngle(90));
    }

    public static Command stow(IntakeArm arm) {
        return Commands.runEnd(
            () -> arm.movething(0),
            () -> arm.stop(),
            arm
        ).until(() -> arm.atAngle(0));
    }

    public static Command rollIn(IntakeRollers rollers) {
        return Commands.runEnd(
            () -> rollers.intake(),
            () -> rollers.stop(),
            rollers
        );
    }
    public static Command outtake(IntakeRollers rollers) {
        return Commands.runEnd(
            () -> rollers.outtake(),
            () -> rollers.stop(),
            rollers
        );
    }

}