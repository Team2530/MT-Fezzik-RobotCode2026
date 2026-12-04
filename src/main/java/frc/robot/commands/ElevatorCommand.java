package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Elevator;
import edu.wpi.first.units.measure.Distance;

public class ElevatorCommand extends Command{
  /** Creates a new AutonomousDrive Command. */
  private final Elevator elevator;
  private final Distance elevatorHeight;


  public ElevatorCommand(Elevator elevator, Distance elevatorHeight)  {
    this.elevator = elevator;
    this.elevatorHeight = elevatorHeight;

    addRequirements(this.elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    elevator.setTargetHeight(elevatorHeight);
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {

  }


  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return elevator.isAtTargetHeight();
  }
  
}
