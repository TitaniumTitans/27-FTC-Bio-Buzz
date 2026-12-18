package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class feeder {
    private final DcMotor FeederMotor;

    private final double power = 1;
    private final double openPose = 0;
    private final double closePose = 1;

    public feeder(HardwareMap hardwareMap) {
        FeederMotor = hardwareMap.get(DcMotor.class, "feederMotor");
        FeederMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void runMotor(double pow) {
        FeederMotor.setPower(pow);
    }

    public Command stopMotorAuto() {
        runMotor(0);
        return null;
    }

    public void stopMotor() {
        runMotor(0);
    }

    public Command feedForwardAuto() {
        runMotor(power);
        return null;
    }

    public void feedForward() {
        runMotor(power);
    }

    public Command feedBackwardAuto() {
        runMotor(-power);
        return null;
    }


    public void feedBackward() {
        runMotor(-power);
    }
}
