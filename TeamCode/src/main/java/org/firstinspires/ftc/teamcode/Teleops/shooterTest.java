package org.firstinspires.ftc.teamcode.Teleops;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.shooter;
import org.firstinspires.ftc.teamcode.Util.PIDController;

@Configurable @TeleOp(name = "Shooter Test")
public class shooterTest extends OpMode {

    shooter shooter;
    PIDController outtakePID;
    static double shootkp = 0.1;
    static double disShootRpm = 1600;
    double shooterSpeed;


    @Override
    public void init() {
        shooter = new shooter(hardwareMap);
        outtakePID = new PIDController(shootkp);

    }

    @Override
    public void loop() {
        if(gamepad1.right_trigger_pressed){
            shooter.runMotor(outtakePID.calculate(disShootRpm, shooter.getRPM()));
        }
        else if(gamepad1.dpad_up){
            shooter.openBlocker();
        }
        else if(gamepad1.dpad_down){
            shooter.closeBlocker();
        }
        else
        {
            shooter.stopMotor();
        }
        shooterSpeed = shooter.getRPM();
        telemetry.addData("Shooter Speed", shooterSpeed);
        telemetry.update();
    }
}

