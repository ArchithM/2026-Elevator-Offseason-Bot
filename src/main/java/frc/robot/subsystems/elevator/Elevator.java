package frc.robot.subsystems.elevator;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase{
    private final ElevatorIO io;

    public Elevator(ElevatorIO io){
        this.io = io;
    }

    public Command setPosition(double position){
        return this.run(()->io.setPosition(position));
    }
}
