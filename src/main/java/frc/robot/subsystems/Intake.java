package frc.robot.subsystems;


import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.math.filter.Debouncer.DebounceType;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Dimensionless;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;

import frc.robot.RobotContainer;
import frc.robot.Constants.ManipulatorConstants.VortexConstants;


public class Intake extends SubsystemBase {
    //hello world
    private final SparkMax m_Vortex;
    private final SparkClosedLoopController vortexController;

    private AngularVelocity targetVelocity;

    public Intake() {
        m_Vortex = new SparkMax(
            VortexConstants.CAN_ID,
            MotorType.kBrushless
        );

        vortexController = m_Vortex.getClosedLoopController();

        SparkMaxConfig config = new SparkMaxConfig();

        config.smartCurrentLimit(40);  
        m_Vortex.configure(
            config,
            ResetMode.kResetSafeParameters,
            PersistMode.kPersistParameters
        );

    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber(
            "Intake/velocity",
            m_Vortex.getEncoder().getVelocity()
        );        
        
        SmartDashboard.putNumber(
            "Intake/current",
            m_Vortex.getOutputCurrent()
        );
    }

    public void setSpeed(Double speed) {
        m_Vortex.set(speed);
    }
}
