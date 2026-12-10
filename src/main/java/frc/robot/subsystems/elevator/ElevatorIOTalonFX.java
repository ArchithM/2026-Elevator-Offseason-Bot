package frc.robot.subsystems.elevator;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class ElevatorIOTalonFX implements ElevatorIO {
  private final TalonFX motor = new TalonFX(22, CANBus.roboRIO());

  public ElevatorIOTalonFX() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Slot0.kG = 0;
    config.Slot0.kP = 0;
    config.MotionMagic.MotionMagicAcceleration = 0;
    config.MotionMagic.MotionMagicCruiseVelocity = 0;
    config.MotorOutput.NeutralMode = null;
    motor.getConfigurator().apply(config); 
  }

  public void updateInputs(ElevatorIOInputs inputs) {
    inputs.connected =
        BaseStatusSignal.refreshAll(
                motor.getPosition(),
                motor.getVelocity(),
                motor.getStatorCurrent(),
                motor.getMotorVoltage())
            .isOK();
    inputs.position = motor.getPosition().getValueAsDouble();
    inputs.velocity = motor.getVelocity().getValueAsDouble();
    inputs.appliedVolts = motor.getMotorVoltage().getValueAsDouble();
    inputs.currentAmps = motor.getStatorCurrent().getValueAsDouble();
    inputs.temp = motor.getDeviceTemp().getValueAsDouble();
  }


}
