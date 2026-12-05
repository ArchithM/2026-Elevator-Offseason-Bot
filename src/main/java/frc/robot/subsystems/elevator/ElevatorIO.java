package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {
  @AutoLog
  class ElevatorIOInputs {
    public boolean connected;
    public double position = 0.0;
    public double velocity = 0.0;
    public double appliedVolts = 0.0;
    public double currentAmps = 0.0;
    public double temp = 0.0;
  }

  default void updateInputs(ElevatorIOInputs inputs) {}

  default void setPosition(double position) {}

  default void resetEncoder() {}
}
