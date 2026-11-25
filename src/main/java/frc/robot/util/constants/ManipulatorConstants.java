package frc.robot.util.constants;

import edu.wpi.first.units.measure.AngularAcceleration;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Distance;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.Inches; 


public class ManipulatorConstants {
    public static final class ElevatorConstants { 

        public static final class StarboardMotor {
            public static final int CAN_ID = 0000;
            public static final boolean INVERTED = false;
        }

        public static final class PortMotor {
            public static final int CAN_ID = 21;
            public static final boolean INVERTED = true; //switch to true? 
        }

        public static final double kP = 0.038;
        public static final double kI = 0;
        public static final double kD = 0;

        public static final double kS = 0.1;
        public static final double kV = 0.106;
        public static final double kA = 0.001;
        public static final double kG = 0.15;

        public static final int CASCADE_FACTOR = 2; 
        public static final Distance PITCH_DIAMETER = Inches.of(1.202433586); 
        public static final int GEARBOX_REDUCTION = 9;

        public static final double MOTOR_ROTATIONS_PER_METER = (
            GEARBOX_REDUCTION / (CASCADE_FACTOR * Math.PI * PITCH_DIAMETER.in(Meters)) 
        ); // MATH IS  QUESTIONABLE POSSIbly

    }
}
