package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class turret {
    private final DcMotor turretMotor;
    private final double power = 0.1;

    public turret(HardwareMap hardwareMap){
        turretMotor = hardwareMap.get(DcMotor.class, "turretMotor");
        turretMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void runMotor(double pow){
        turretMotor.setPower(pow);
    }

    public void stopMotor(){
        turretMotor.setPower(0);
    }

    public void spinCounter(){
        runMotor(power);
    }

    public void spinClock(){
        runMotor(-power);
    }
}
