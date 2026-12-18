package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.AutoEndPose;
import org.firstinspires.ftc.teamcode.Subsystems.feeder;
import org.firstinspires.ftc.teamcode.Subsystems.shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Blue Shoot Park", group = "Autonomous")
public class BlueShootParkAuto extends OpMode {
    private Follower follower;
    private shooter shooter;
    private feeder feeder;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(80, 133, 90);
    private final Pose path1 = poseFactory.of(127.8032, 49.0052, 180);
    private final Pose path1Control1 = poseFactory.of(114.8279, 122.9474, 0);
    private final Pose path1Control2 = poseFactory.of(108.745, 69.2698, 0);
    private final Pose path1Segment1Heading = poseFactory.of(127.8032, 49.0052, 270);
    private final Pose path1Segment2Start = poseFactory.of(127.8032, 49.0052, 270);
    private final Pose path1Segment2End = poseFactory.of(127.8032, 49.0052, 180);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1Control2, path1).heading(Interpolator.piecewise().until(0.5, Interpolator.constant(path1Segment1Heading)).until(1, Interpolator.linear(path1Segment2Start, path1Segment2End)));
    }

    private Command autoRoutine() {
        return sequential(
                feeder.feedForwardAuto(),
                waitMs(100),
                shooter.stopMotorAuto(),
                feeder.stopMotorAuto(),
                follow(follower, path1())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        shooter = new shooter(hardwareMap);
        feeder = new feeder(hardwareMap);
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start() {
        schedule(
                shooter.outtakeAuto,
                autoRoutine());
    }

    @Override
    public void stop() {
        AutoEndPose.autonomousEndPose = follower.pose();
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
        // add your other methods needed in the loop here

        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
}
