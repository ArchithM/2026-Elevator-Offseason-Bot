package frc.robot.subsystems.elevator;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class ElevatorIOTalonFX implements ElevatorIO {
  private final TalonFX motor = new TalonFX(22, CANBus.roboRIO());
  private final MotionMagicVoltage request = new MotionMagicVoltage(0);

  public ElevatorIOTalonFX() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Slot0.kG = ElevatorConstants.kG;
    config.Slot0.kP = ElevatorConstants.kP;
    config.MotionMagic.MotionMagicAcceleration = ElevatorConstants.ACCELERATION;
    config.MotionMagic.MotionMagicCruiseVelocity = ElevatorConstants.VELOCITY;
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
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

  public void setPosition(double position){
    motor.setControl(request.withPosition(position));
  }
}
