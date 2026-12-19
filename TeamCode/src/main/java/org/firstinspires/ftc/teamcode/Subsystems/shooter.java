package org.firstinspires.ftc.teamcode.Subsystems;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Util.PIDController;

public class shooter {
    public static final double shootkp = 0.1;
    public final double disShootRpm = 1550;
    private static final PIDController outtakePID = new PIDController(shootkp);
    private static DcMotorEx ShooterMotor;
    private static Servo BlockerServo;
    private final double power = 1;
    private final double ticksPer = 28;


    public shooter(HardwareMap hardwareMap) {
        ShooterMotor = hardwareMap.get(DcMotorEx.class,"shooterMotor");
        BlockerServo = hardwareMap.get(Servo.class,"blockerServo");
        ShooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void runMotor(double pow){
        ShooterMotor.setPower(pow);
    }


    public void stopMotor() {
        runMotor(0);
        BlockerServo.setPosition(0.5);
    }

    public void outtake(){
        runMotor(outtakePID.calculate(disShootRpm, getRPM()));
        openBlocker();
    }

    public void openBlocker(){
        BlockerServo.setPosition(1);
    }

    public void closeBlocker(){
        BlockerServo.setPosition(0.5);
    }

    public double getRPM(){
        return Math.abs((ShooterMotor.getVelocity()/ticksPer) * 60);
    }

    public static Command outtakeAuto(double target){
        return Command.build()
                .setStart(() -> BlockerServo.setPosition(1))
                .setExecute(() -> ShooterMotor.setPower(outtakePID.calculate(target, ShooterMotor.getVelocity()/28) * 60))
                .setDone(() -> target - (ShooterMotor.getVelocity()/28) * 60 < 10)
                .setEnd(endCondition -> ShooterMotor.setPower(0))
                .setEnd(endCondition -> BlockerServo.setPosition(0.5))
                .requiring(ShooterMotor, BlockerServo);
    }
}
