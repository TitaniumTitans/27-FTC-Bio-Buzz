package org.firstinspires.ftc.teamcode.Teleops;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.AutoEndPose;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.Subsystems.intake;
import org.firstinspires.ftc.teamcode.Subsystems.feeder;
import org.firstinspires.ftc.teamcode.Subsystems.shooter;
import org.firstinspires.ftc.teamcode.Subsystems.powerSwitch;
import org.firstinspires.ftc.teamcode.Subsystems.turret;
import org.firstinspires.ftc.teamcode.Util.PIDController;

// This code will include drivetrain code, shooter code, and intermediary code
@Configurable @TeleOp(name = "Full Teleop 1")
public class fullTeleopTest extends OpMode {

    PIDController outtakePID;
    static double shootkp = 0.1;
    static double disShootRpm = 1550;
    static double startPose;

    powerSwitch powerSwitch;
    intake intake;
    feeder feeder;
    shooter shooter;
    turret turret;
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    double batteryVoltage;
    Pose cornerPose = poseFactory.of(8,8,90);

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        outtakePID = new PIDController(shootkp);
        powerSwitch = new powerSwitch();
        intake = new intake(hardwareMap);
        feeder = new feeder(hardwareMap);
        shooter = new shooter(hardwareMap);
        turret = new turret(hardwareMap);
        follower.setPose(AutoEndPose.autonomousEndPose);
        follower.update();
    }

    @Override
    public void start() {
//        follower.setPose(AutoEndPose.autonomousEndPose);
//        follower.update();
    }

    @Override
    public void loop() {
        // Pedro Pathing's
        DrivePowers powers = ManualDrive.fieldCentric(
                gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                follower.pose().heading()
        );

        follower.manual(powers);
        follower.update();
        Pose robotPose = follower.pose(); // returns a Pose object

        telemetry.addData("Shooter Speed", shooter.getRPM());
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));

        if(gamepad1.guide){
            robotPose = cornerPose;
        }

        if(gamepad1.a){
            intake.flowerIntake();
        }
        else if(gamepad1.b) {
            intake.outtake();
        }
        else if(gamepad1.left_trigger_pressed){
            intake.intake();
        }
        else if(gamepad1.y){
            feeder.feedForward();
            intake.intake();
        }
        else if(gamepad1.x){
            feeder.feedBackward();
            intake.outtake();
        }
        else{
            feeder.stopMotor();
            intake.stopMotor();
        }

        if(gamepad1.right_trigger_pressed){
            shooter.outtake();
        }
        else{
            shooter.stopMotor();
        }

        if(gamepad1.left_bumper){
            turret.spinClock();
        }
        else if(gamepad1.right_bumper){
            turret.spinCounter();
        }
        else{
            turret.stopMotor();
        }
    }
}
