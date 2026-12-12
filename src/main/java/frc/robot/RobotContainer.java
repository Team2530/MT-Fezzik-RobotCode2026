// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.*;
import frc.robot.Constants.ManipulatorConstants.ElevatorConstants;
import frc.robot.commands.DriveCommand;
import frc.robot.commands.SetIntakeSpeedCommand;
import frc.robot.commands.ElevatorCommand;
import frc.robot.commands.AutonomousDrive;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Elevator;
import frc.robot.subsystems.Intake;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import static edu.wpi.first.units.Units.Meters;
import edu.wpi.first.units.measure.Distance;

/**
 * This class is where the bulk of the robot should be declared. Since
 * Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in
 * the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of
 * the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // Driver/Operator Controllers
  public static final CommandXboxController driverXboxController = new CommandXboxController(XboxControllers.driverPort);
  public static final CommandXboxController operatorXboxController = new CommandXboxController(XboxControllers.operatorPort);

  public static final Elevator elevator = new Elevator();

  public static final DriveTrain driveTrain = new DriveTrain(elevator);

  public static final Intake intake = new Intake();

  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {

    // Configure the trigger bindings
    configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be
   * created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with
   * an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for
   * {@link
   * CommandXboxController
   * Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or
   * {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  
  private void configureBindings() {
    // Set the default command for the drive train to a new instance of DriveCommand
    driveTrain.setDefaultCommand(new DriveCommand(driveTrain, driverXboxController));
    


    //elevator controls
    operatorXboxController.y() // high 
      .onTrue(
        new InstantCommand(() -> {
          elevator.setTargetHeight(ElevatorConstants.MAX_HEIGHT);
          
        })
      );
      
    operatorXboxController.x() // loow
      .onTrue(
        new InstantCommand(() -> {
          elevator.setTargetHeight(ElevatorConstants.MAX_HEIGHT.div(2));
        })
      );

    operatorXboxController.a() // intkae
      .onTrue(
        new InstantCommand(() -> {
          elevator.setTargetHeight(Meters.of(0));
        })
      );


    //intake controls
    operatorXboxController.rightTrigger() // do intaking 
    .whileTrue(
      new SetIntakeSpeedCommand(intake, .25)
    );

    operatorXboxController.leftTrigger() // unintake (outtake)
      .whileTrue(
        new SetIntakeSpeedCommand(intake, -.25)
      );
  }
  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // Example Leave Auto Command: Drive forward for 1 second, then turn right for 0.5 seconds
    return new SequentialCommandGroup(
      new ElevatorCommand(elevator, Meters.of(0.0067)), // Set elevator to intake position
      new AutonomousDrive(driveTrain, 0.5, 0.0, 1.50), // Drive forward for 1.5 seconds
      

      new ParallelCommandGroup( // Run intake and drive forward in parallel
        new SetIntakeSpeedCommand(intake, 0.67),
        new AutonomousDrive(driveTrain, 0.5, 0.0, 1.0)
      ),
      
      new ElevatorCommand(elevator, Meters.of(0.67)), // Set elevator to high position 
      new AutonomousDrive(driveTrain, 0.0, 0.5, 0.5), // Turn right for 0.5 seconds
      new AutonomousDrive(driveTrain, 0.5, 0.0, 0.5), // Drive forward for 0.5 seconds
      new AutonomousDrive(driveTrain, 0.0, 0.5, 0.5), // Turn right for 0.5 seconds
      new SetIntakeSpeedCommand(intake, -0.5) // Outtake to release the game piece

    );
  }
}