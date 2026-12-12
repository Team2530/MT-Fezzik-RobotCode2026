// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

//import com.ctre.phoenix.motorcontrol.TalonFXControlMode;
import edu.wpi.first.units.measure.Distance;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Meter; 



public final class Constants {
  public static final class XboxControllers {
    public static final int driverPort = 0;
    public static final int operatorPort = 1;

    /** Controller Deadzones */
    public static final double DEADZONE = 0.05;
    public static final int X_DUMPER_ROTATE = 6;
  }

  /** Drive Constants and Drive related simulation constants */
  public static final class Drive {

    public static final class CAN_IDs {
      public static final int FRONT_RIGHT = 1; //correct 
      public static final int REAR_RIGHT = 3; //correct
      public static final int REAR_LEFT = 4; //set correctly :3
      public static final int FRONT_LEFT = 0; //set correctly hehirtwuih
    }

    public static final double MAX_SPEED = 0.65;
    public static final double MAX_ROTATION = 0.75;

    // Information Below is not Required \\
    //but is useful for simulation and autonomous calculations \\
    
    /** Wheel Diameter in Meters */
    public static final double WHEEL_DIAMETER = .1524;

    /** Robot Mass in kgs (currently at 100lbs) */
    public static final double ROBOT_MASS = 45.3;

    /**
     * Distance between the robot perpendicular to the wheel's axis of rotation in
     * meters
     */
    public static final double ROBOT_TRACK_WIDTH = .3;

    /** Moment of inertia */
    public static final double MOMENT_OF_INERTIA = 2.0;

    /** DriveTrain gear ratio as output / input */
    public static final double GEAR_RATIO = 8;
  }



  public class ManipulatorConstants {

    public static final class VortexConstants {
        public static final int CAN_ID = 24;
    }


    public static final class ElevatorConstants { 
        public static final Distance MAX_HEIGHT = Meters.of(0.775); // 0.0787702
        public static final Distance MED_HEIGHT = Meters.of(0.445);
        public static final Distance MIN_HEIGHT = Meters.of(0);

        public static final class StarboardMotor {
            public static final int CAN_ID = 23;
            public static final boolean INVERTED = true;
        }

        public static final class PortMotor {
            public static final int CAN_ID = 22;
            public static final boolean INVERTED = true; //switch to true? 
        }

        public static final double kP = 0.038;
        public static final double kI = 0;
        public static final double kD = 0;

        public static final double kS = 0.1;
        public static final double kV = 0.04;
        public static final double kA = 0.00006;
        public static final double kG = 0.15;

        public static final int CASCADE_FACTOR = 2; 
        public static final Distance PITCH_DIAMETER = Inches.of(1.202433586); 
        public static final int GEARBOX_REDUCTION = 9;
        public static final double MOTOR_ROTATIONS_PER_METER = (
            GEARBOX_REDUCTION / (CASCADE_FACTOR * Math.PI * PITCH_DIAMETER.in(Meters)) 
        ); // MATH IS  QUESTIONABLE POSSIbly
    }


}

}
