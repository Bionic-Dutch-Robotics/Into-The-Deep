

import static android.os.SystemClock.sleep;

import android.os.SystemClock;

import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Pose;
import com.pedropathing.pathgen.BezierCurve;
import com.pedropathing.pathgen.BezierLine;
import com.pedropathing.pathgen.Path;
import com.pedropathing.pathgen.PathChain;
import com.pedropathing.pathgen.Point;
import com.pedropathing.util.Constants;
import com.pedropathing.util.Timer;
import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import pedroPathing.constants.RobotConstants;

import pedroPathing.constants.FConstants;
import pedroPathing.constants.LConstants;

//@Autonomous(name = "NewSpecimenPath")
public class NewSpecimenPath extends OpMode {
    private Follower follower;
    private Timer pathTimer, actionTimer, opmodeTimer;
    public DcMotorEx liftArm; //= ?
    public Servo leftLift;
    public Servo rightLift;
    public Servo liftDoor;
    public Servo leftGrab;
    public Servo rightGrab;
    public Servo leftRight;
    public Servo specimenMotor;
    public Servo specimenGrab;
    public CRServo intakeRight;
    //public CRServo brushMove;
    public CRServo intakeLeft;
    public DcMotorEx frontExtend;
    private int pathState;
    //start point
    private final Pose startPose = new Pose(9, 59.28, Math.toRadians(0));
    //line 1
    private final Pose scorePose = new Pose(41.5, 76.82, Math.toRadians(0));
    //line 2
    private final Pose curve1Pose = new Pose(11.22, 39.71, Math.toRadians(0));
    //line 3
    private final Pose forward1Pose = new Pose(61.13, 28.92, Math.toRadians(0));
    private final Pose forward1controlPose = new Pose(76.14, 43.51, Math.toRadians(0));
    //line 4
    private final Pose backward1Pose = new Pose(15, 28.92, Math.toRadians(0));
    //line 5
    private final Pose forward2Pose = new Pose(58.56, 19.5, Math.toRadians(0));
    private final Pose forward2controlPose = new Pose(71.4, 41.6, Math.toRadians(0));
    //line 6
    private final Pose backward2Pose = new Pose(15, 19.5, Math.toRadians(0));
    //line 7
    private final Pose spec2pickupPose = new Pose(9, 36, Math.toRadians(0));
    private final Pose spec2pickupcontrolPose = new Pose(25.9, 37.355, Math.toRadians(0));
    //line 8
    private final Pose spec2hangPose = new Pose(40,78.21, Math.toRadians(0));
    //line 9
    private final Pose spec3pickupPose = new Pose(9,37, Math.toRadians(0));
    //line 10
    private final Pose spec3hangPose = new Pose(40,76.21, Math.toRadians(0));
    //line 11
    private final Pose spec4pickupPose = new Pose(40,78.21, Math.toRadians(0));
    //line 12
    private final Pose spec4hangPose = new Pose(40,77.21, Math.toRadians(0));




    private Path scorePreload;
    private PathChain setup1,forward1,backward1,forward2,backward2,spec2pickup,spec2hang,spec3pickup,spec3hang,spec4pickup,spec4hang;








    public void buildPaths() {
        //line 1
        scorePreload = new Path(new BezierLine(new Point(startPose), new Point(scorePose)));
        scorePreload.setLinearHeadingInterpolation(startPose.getHeading(), scorePose.getHeading());
        //line 2
        setup1 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(scorePose),new Point(curve1Pose)))
                .setLinearHeadingInterpolation(scorePose.getHeading(), curve1Pose.getHeading())
                .build();
        //line 3
        forward1 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(curve1Pose), new Point(forward1controlPose), new Point(forward1Pose)))
                .setLinearHeadingInterpolation(curve1Pose.getHeading(), forward1Pose.getHeading())
                .build();
        //line 4
        backward1 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(forward1Pose), new Point(backward1Pose)))
                .setLinearHeadingInterpolation(forward1Pose.getHeading(), backward1Pose.getHeading())
                .build();
        //line 5
        forward2 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(backward1Pose), new Point(forward2controlPose), new Point(forward2Pose)))
                .setLinearHeadingInterpolation(backward1Pose.getHeading(), forward2Pose.getHeading())
                .build();
        //line 6
        backward2 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(forward2Pose), new Point(backward2Pose)))
                .setLinearHeadingInterpolation(forward2Pose.getHeading(), backward2Pose.getHeading())
                .build();

        //line 9
        spec2pickup = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(backward2Pose),new Point(spec2pickupcontrolPose), new Point(spec2pickupPose)))
                .setLinearHeadingInterpolation(backward2Pose.getHeading(), spec2pickupPose.getHeading())
                .build();
        //line 10
        spec2hang = follower.pathBuilder()
                .addPath(new BezierLine(new Point(spec2pickupPose),new Point(spec2hangPose)))
                .setLinearHeadingInterpolation(spec2pickupPose.getHeading(), spec2hangPose.getHeading())
                .build();
        //line 11
        spec3pickup = follower.pathBuilder()
                .addPath(new BezierLine(new Point(spec2hangPose),new Point(spec3pickupPose)))
                .setLinearHeadingInterpolation(spec2hangPose.getHeading(), spec3pickupPose.getHeading())
                .build();
        //line 12
        spec3hang = follower.pathBuilder()
                .addPath(new BezierLine(new Point(spec3pickupPose),new Point(spec3hangPose)))
                .setLinearHeadingInterpolation(spec3pickupPose.getHeading(), spec3hangPose.getHeading())
                .build();
        spec4pickup = follower.pathBuilder()
                .addPath(new BezierLine(new Point(spec3hangPose),new Point(spec4pickupPose)))
                .setLinearHeadingInterpolation(spec3hangPose.getHeading(), spec4pickupPose.getHeading())
                .build();
        spec4hang = follower.pathBuilder()
                .addPath(new BezierLine(new Point(spec4pickupPose),new Point(spec4hangPose)))
                .setLinearHeadingInterpolation(spec4pickupPose.getHeading(), spec4hangPose.getHeading())
                .build();

    }

    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                frontExtend.setPower(1);
                frontExtend.setTargetPosition(0);
                frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                leftRight.setPosition(.49);
                leftGrab.setPosition(.55);
                rightGrab.setPosition(.55);
                SystemClock.sleep(500);
                follower.followPath(scorePreload);
                liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                setPathState(1);
                break;
            case 1:
                if(!follower.isBusy()) {
                    follower.followPath(setup1,true);
                    setPathState(2);
                }
                break;
            case 2:
                if(!follower.isBusy()) {
                    follower.followPath(forward1,true);
                    setPathState(3);
                }
                break;
            case 3:
                if(!follower.isBusy()) {
                    follower.followPath(backward1,true);
                    setPathState(4);
                }
                break;
            case 4:
                if(!follower.isBusy()) {
                    follower.followPath(forward2,true);

                    setPathState(5);
                }
                break;
            case 5:
                if(!follower.isBusy()) {
                    follower.followPath(backward2,true);
                    setPathState(6);
                }
                break;
            case 6:
                if(!follower.isBusy()) {
                    follower.followPath(spec2pickup, true);
                    setPathState(7);
                }
                break;
            case 7:
                if(!follower.isBusy()) {
                    follower.followPath(spec2hang, true);
                    setPathState(8);
                }
                break;

            case 8:
                if (!follower.isBusy()){
                    follower.followPath(spec3pickup,true);
                    setPathState(9);
                }
                break;
            case 9:
                if (!follower.isBusy()) {
                    follower.followPath(spec3hang,true);
                    setPathState(10);
                }
                break;
            case 10:
                if (!follower.isBusy()) {
                    follower.followPath(spec4pickup,true);
                    setPathState(11);
                }
                break;
            case 11:
                if (!follower.isBusy()) {
                    follower.followPath(spec4hang,true);
                    setPathState(12);
                }
                break;
            case 12:
                if(!follower.isBusy()) {
                    setPathState(-1);
                }
                break;
        }
    }

    public void setPathState(int pState) {
        pathState = pState;
        pathTimer.resetTimer();
    }

    @Override
    public void loop() {
        follower.update();
        autonomousPathUpdate();

        telemetry.addData("path state", pathState);
        telemetry.addData("x", follower.getPose().getX());
        telemetry.addData("y", follower.getPose().getY());
        telemetry.addData("heading", follower.getPose().getHeading());
        telemetry.update();
    }

    @Override
    public void init() {
        pathTimer = new Timer();
        opmodeTimer = new Timer();
        opmodeTimer.resetTimer();

        Constants.setConstants(FConstants.class, LConstants.class);
        follower = new Follower(hardwareMap);

        //SAMPLE MOTORS
        liftArm = hardwareMap.get(DcMotorEx.class, "SL");
        //SAMPLE MOTORS | SERVOS
        leftLift = hardwareMap.get(Servo.class, "LLS");
        rightLift = hardwareMap.get(Servo.class, "RLS");
        liftDoor = hardwareMap.get(Servo.class, "LD");
        specimenMotor = hardwareMap.get(Servo.class,"SM");
        specimenGrab = hardwareMap.get(Servo.class,"SG");

        //INTAKE MOTORS
        frontExtend = hardwareMap.get(DcMotorEx.class, "FE");
        //INTAKE MOTORS | SERVOS
        leftGrab = hardwareMap.get(Servo.class, "LG");
        rightGrab = hardwareMap.get(Servo.class, "RG");
        leftRight = hardwareMap.get(Servo.class,"LR");
        intakeLeft = hardwareMap.get(CRServo.class,"IL");
        intakeRight = hardwareMap.get(CRServo.class,"IR");




        //Reverse direction of drive motors

        rightLift.setDirection(Servo.Direction.REVERSE);
        rightGrab.setDirection(Servo.Direction.REVERSE);
        frontExtend.setDirection(DcMotorSimple.Direction.REVERSE);

        //Adaptive Braking - all normal motors
        liftArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontExtend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //Encoder Defining
        liftArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontExtend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);



        follower.setStartingPose(startPose);
        buildPaths();
    }

    @Override
    public void init_loop() {}

    @Override
    public void start() {
        opmodeTimer.resetTimer();
        setPathState(0);
    }

    @Override
    public void stop() {}
}
