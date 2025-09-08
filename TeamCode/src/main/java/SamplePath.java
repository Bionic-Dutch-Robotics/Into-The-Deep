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
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import pedroPathing.constants.FConstants;
import pedroPathing.constants.LConstants;

//@Autonomous(name = "SamplePath", group = "Examples")
public class SamplePath extends OpMode {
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
    private final Pose startPose = new Pose(8.85, 106.22, Math.toRadians(270));
    //line 1
    private final Pose preloadscorePose = new Pose(17.27, 130.83, Math.toRadians(315));
    //line 2
    private final Pose sample1pickupPose = new Pose(26.68, 135, Math.toRadians(0));
    //private final Pose curve1controlPose = new Pose(9.65, 53, Math.toRadians(0));
    //line 3
    private final Pose sample1scorePose = new Pose(19, 131.1, Math.toRadians(315));
    //private final Pose forward1controlPose = new Pose(77.32, 37.35, Math.toRadians(0));
    //line 4
    private final Pose sample2pickupPose = new Pose(21.29, 125.92, Math.toRadians(352));
    //line 5
    private final Pose sample2scorePose = new Pose(19, 131.1, Math.toRadians(315));
    //private final Pose forward2controlPose = new Pose(81.54, 37.6, Math.toRadians(0));
    //line 6
    private final Pose sample3pickupPose = new Pose(17.07, 130.76, Math.toRadians(28));
    //line 7
    private final Pose sample3scorePose = new Pose(19, 131.1, Math.toRadians(315));
    //private final Pose forward3controlPose = new Pose(79.73, 32.94, Math.toRadians(0));
    //line 8
    //private final Pose backward3Pose = new Pose(14.46, 9.64, Math.toRadians(0));
    //line 9
    //private final Pose slowbackPose = new Pose(9.7, 9.64, Math.toRadians(0));
    //line 10
    //private final Pose curve2Pose = new Pose(40.6,72,Math.toRadians(0));
    //private final Pose curve2controlPose = new Pose(22.7,76.12,Math.toRadians(0));



    private Path scorePreload, park;
    private PathChain grabPickup1, grabPickup2, grabPickup3, grabPickup4,grabPickup5, scorePickup1, scorePickup2, scorePickup3, scorePickup4;

    public void buildPaths() {
        //line 1
        scorePreload = new Path(new BezierLine(new Point(startPose), new Point(preloadscorePose)));
        scorePreload.setLinearHeadingInterpolation(startPose.getHeading(), preloadscorePose.getHeading());
        //line 2
        grabPickup1 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(preloadscorePose), new Point(sample1pickupPose)))
                .setLinearHeadingInterpolation(preloadscorePose.getHeading(), sample1pickupPose.getHeading())
                .build();
        //line 3
        scorePickup1 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample1pickupPose), new Point(sample1scorePose)))
                .setLinearHeadingInterpolation(sample1pickupPose.getHeading(), sample1scorePose.getHeading())
                .build();
        //line 4
        grabPickup2 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample1scorePose), new Point(sample2pickupPose)))
                .setLinearHeadingInterpolation(sample1scorePose.getHeading(), sample2pickupPose.getHeading())
                .build();
        //line 5
        scorePickup2 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample2pickupPose), new Point(sample2scorePose)))
                .setLinearHeadingInterpolation(sample2pickupPose.getHeading(), sample2scorePose.getHeading())
                .build();
        //line 6
        grabPickup3 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample2scorePose), new Point(sample3pickupPose)))
                .setLinearHeadingInterpolation(sample2scorePose.getHeading(), sample3pickupPose.getHeading())
                .build();
        //line 7
        scorePickup3 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample3pickupPose),new Point(sample3scorePose)))
                .setLinearHeadingInterpolation(sample3pickupPose.getHeading(), sample3scorePose.getHeading())
                .build();

    }

    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                liftDoor.setPosition(.75);
                follower.followPath(scorePreload);
                setPathState(1);
                break;
            case 1:
                if(!follower.isBusy()){
                    leftRight.setPosition(.49);
                    leftGrab.setPosition(.88);
                    rightGrab.setPosition(.88);
                    leftLift.setPosition(.65);
                    rightLift.setPosition(.65);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(690);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(500);
                setPathState(2);
                }
                break;
            case 2:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup1,true);
                    setPathState(3);
                }
                break;
            case 3:
                if(follower.getPose().getX()>25) {
                    leftLift.setPosition(.05);
                    rightLift.setPosition(.05);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(1000);
                    setPathState(4);
                }
                break;
            case 4:
                if (follower.getPose().getY()>134) {
                    liftDoor.setPosition(.5);
                    intakeLeft.setPower(.5);
                    intakeRight.setPower(-.5);
                    frontExtend.setPower(.65);
                    frontExtend.setTargetPosition(287);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(1500);
                    setPathState(5);
                }
                break;
            case 5:
                if (!follower.isBusy()) {
                    rightGrab.setPosition(.13);
                    leftGrab.setPosition(.13);
                    frontExtend.setPower(.65);
                    frontExtend.setTargetPosition(0);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(1500);
                    intakeLeft.setPower(-.35);
                    intakeRight.setPower(.35);
                    setPathState(6);
                }
                break;
            case 6:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup1,true);
                    intakeLeft.setPower(0);
                    intakeRight.setPower(0);
                    setPathState(7);
                }
                break;
            case 7:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup2,true);
                    setPathState(8);
                }
                break;
            case 8:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup2,true);
                    setPathState(9);
                }
                break;
            case 9:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup3,true);
                    setPathState(10);
                }
                break;
            case 10:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup3, true);
                    setPathState(11);
                }
            case 11:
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

        follower.setMaxPower(.55);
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

