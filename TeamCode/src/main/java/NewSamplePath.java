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

@Autonomous(name = "SamplePath")
public class NewSamplePath extends OpMode {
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
    public Servo ascentMotor;
    public CRServo intakeRight;
    //public CRServo brushMove;
    public CRServo intakeLeft;
    public DcMotorEx frontExtend;
    private int pathState;
    //start point
    private final Pose startPose = new Pose(8.85, 106.22, Math.toRadians(270));
    //line 1
    private final Pose preloadscorePose = new Pose(16.27, 131.83, Math.toRadians(315));
    private final Pose preloadscorecontrolPose = new Pose(21.9, 122.94, Math.toRadians(315));
    //line 2
    private final Pose sample1pickupPose = new Pose(26.68, 136, Math.toRadians(0));
    //private final Pose curve1controlPose = new Pose(9.65, 53, Math.toRadians(0));
    //line 3
    private final Pose sample1scorePose = new Pose(16.27, 131.83, Math.toRadians(315));
    //private final Pose forward1controlPose = new Pose(77.32, 37.35, Math.toRadians(0));
    //line 4
    private final Pose sample2pickupPose = new Pose(25.3, 128, Math.toRadians(357));
    //line 5
    private final Pose sample2scorePose = new Pose(16.27, 131.83, Math.toRadians(315));
    //private final Pose forward2controlPose = new Pose(81.54, 37.6, Math.toRadians(0));
    //line 6
    private final Pose sample3pickupPose = new Pose(29, 133, Math.toRadians(38));
    //line 7
    private final Pose sample3scorePose = new Pose(16.27, 131.83, Math.toRadians(315));
    //line 8
    private final Pose goingforward = new Pose(23.91,123.69,Math.toRadians(315));
    //line 9
    private final Pose parkPose = new Pose(72.49, 89.87, Math.toRadians(270));
    private final Pose parkcontrolPose = new Pose(70.71, 129.98, Math.toRadians(270));




    private Path scorePreload;
    private PathChain gofoward,grabSample1,grabSample2,grabSample3,scoreSample1,scoreSample2,scoreSample3,park;
    public void buildPaths() {
        //line 1
        /*scorePreload = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(startPose),new Point(preloadscorecontrolPose), new Point(preloadscorePose)))
                .setLinearHeadingInterpolation(startPose.getHeading(), preloadscorePose.getHeading())
                .build();*/
        scorePreload = new Path(new BezierCurve(new Point(startPose), new Point(preloadscorecontrolPose),new Point(preloadscorePose)));
        scorePreload.setLinearHeadingInterpolation(startPose.getHeading(), preloadscorePose.getHeading());
        //line 2
        grabSample1 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(preloadscorePose), new Point(sample1pickupPose)))
                .setLinearHeadingInterpolation(preloadscorePose.getHeading(), sample1pickupPose.getHeading())
                .build();
        //grabSample1 = new Path(new BezierLine(new Point(preloadscorePose),new Point(sample1pickupPose)));
        //grabSample1.setLinearHeadingInterpolation(preloadscorePose.getHeading(), sample1pickupPose.getHeading());
        //line 3
        scoreSample1 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample1pickupPose), new Point(sample1scorePose)))
                .setLinearHeadingInterpolation(sample1pickupPose.getHeading(), sample1scorePose.getHeading())
                .build();
        //scoreSample1 = new Path(new BezierLine(new Point(sample1pickupPose),new Point(sample1scorePose)));
        //scoreSample1.setLinearHeadingInterpolation(sample1pickupPose.getHeading(), sample1scorePose.getHeading());
        //line 4
        grabSample2 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample1scorePose), new Point(sample2pickupPose)))
                .setLinearHeadingInterpolation(sample1scorePose.getHeading(), sample2pickupPose.getHeading())
                .build();
        //grabSample2 = new Path(new BezierLine(new Point(sample1scorePose),new Point(sample2pickupPose)));
        //grabSample2.setLinearHeadingInterpolation(sample1scorePose.getHeading(), sample2pickupPose.getHeading());
        //line 5
        scoreSample2 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample2pickupPose), new Point(sample2scorePose)))
                .setLinearHeadingInterpolation(sample2pickupPose.getHeading(), sample2scorePose.getHeading())
                .build();
        //scoreSample2 = new Path(new BezierLine(new Point(sample2pickupPose),new Point(sample2scorePose)));
        //scoreSample2.setLinearHeadingInterpolation(sample2pickupPose.getHeading(), sample2scorePose.getHeading());
        //line 6
        grabSample3 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample2scorePose), new Point(sample3pickupPose)))
                .setLinearHeadingInterpolation(sample2scorePose.getHeading(), sample3pickupPose.getHeading())
                .build();
        //grabSample3 = new Path(new BezierLine(new Point(sample2scorePose),new Point(sample3pickupPose)));
        //grabSample3.setLinearHeadingInterpolation(sample2scorePose.getHeading(), sample3pickupPose.getHeading());
        //line 7
        scoreSample3 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample3pickupPose),new Point(sample3scorePose)))
                .setLinearHeadingInterpolation(sample3pickupPose.getHeading(), sample3scorePose.getHeading())
                .build();
        //scoreSample3 = new Path(new BezierLine(new Point(sample3pickupPose),new Point(sample3scorePose)));
        //scoreSample3.setLinearHeadingInterpolation(sample3pickupPose.getHeading(), sample3scorePose.getHeading());
        //line 8
        gofoward = follower.pathBuilder()
                .addPath(new BezierLine(new Point(sample3scorePose),new Point(goingforward)))
                .setLinearHeadingInterpolation(sample3scorePose.getHeading(), goingforward.getHeading())
                .build();
        //gofoward = new Path(new BezierLine(new Point(sample3scorePose),new Point(goingforward)));
        //gofoward.setLinearHeadingInterpolation(sample3scorePose.getHeading(), goingforward.getHeading());
        //line 9
        //park = new Path(new BezierCurve(new Point(goingforward),new Point(parkcontrolPose),new Point(parkPose)));
        //park.setLinearHeadingInterpolation(goingforward.getHeading(), parkPose.getHeading());
        park = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(goingforward),new Point(parkcontrolPose),new Point(parkPose)))
                .setLinearHeadingInterpolation(goingforward.getHeading(), parkPose.getHeading())
                .build();

    }

    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                follower.followPath(scorePreload);
                leftGrab.setPosition(.87);
                rightGrab.setPosition(.87);
                leftRight.setPosition(.49);
                leftLift.setPosition(.65);
                rightLift.setPosition(.65);
                liftArm.setPower(1);
                liftArm.setTargetPosition(700);
                liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                liftDoor.setPosition(.75);
                setPathState(1);
                break;

                case 1:
                if (!follower.isBusy()){
                    liftDoor.setPosition(.53);
                    SystemClock.sleep(1000);
                    liftDoor.setPosition(.75);
                    SystemClock.sleep(1000);
                    setPathState(2);
                }
                break;
            case 2:
                if(!follower.isBusy()) {
                    follower.followPath(grabSample1,true);
                    setPathState(3);
                }
                break;
            /*case 1:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    liftDoor.setPosition(.54);
                    setPathState(2);
                }
                break;
            case 2:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    follower.followPath(grabSample1,.625,true);
                    setPathState(3);
                }
                break;*/
            case 3:
                if(!follower.isBusy()){
                    intakeLeft.setPower(.3);
                    intakeRight.setPower(-.3);
                    leftLift.setPosition(.01);
                    rightLift.setPosition(.01);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    liftDoor.setPosition(.5);
                    setPathState(4);
                }
                break;
            case 4:
                if(!follower.isBusy()) {
                    frontExtend.setPower(.335);
                    frontExtend.setTargetPosition(310);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(5);
                }
                break;
            case 5:
                if(!frontExtend.isBusy()){
                    frontExtend.setPower(1);
                    frontExtend.setTargetPosition(60);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    leftGrab.setPosition(.07);
                    rightGrab.setPosition(.07);
                    setPathState(6);
                }
                break;
            case 6:
                if(!frontExtend.isBusy()) {
                    intakeLeft.setPower(-.3);
                    intakeRight.setPower(.3);
                    setPathState(7);
                }
                break;
            case 7:
                if(!frontExtend.isBusy()) {
                    follower.followPath(scoreSample1,true);
                    setPathState(8);
                }
                break;
            case 8:
                if(!follower.isBusy()) {
                    liftDoor.setPosition(.75);
                    setPathState(9);
                }
                break;
            case 9:
                if(!follower.isBusy()) {
                    intakeLeft.setPower(0);
                    intakeRight.setPower(0);
                    leftGrab.setPosition(.87);
                    rightGrab.setPosition(.87);
                    leftLift.setPosition(.65);
                    rightLift.setPosition(.65);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(700);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(10);
                }
                break;
            case 10:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    liftDoor.setPosition(.54);
                    setPathState(11);
                }
                break;
            case 11:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    follower.followPath(grabSample2,true);
                    setPathState(12);
                }
                break;
            case 12:
                if(!follower.isBusy()) {
                    intakeLeft.setPower(.3);
                    intakeRight.setPower(-.3);
                    leftLift.setPosition(.01);
                    rightLift.setPosition(.01);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    liftDoor.setPosition(.5);
                    setPathState(13);
                }
                break;
            case 13:
                if(!follower.isBusy()) {
                    frontExtend.setPower(.335);
                    frontExtend.setTargetPosition(310);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(14);
                }
                break;
            case 14:
                if(!frontExtend.isBusy()) {
                    frontExtend.setPower(1);
                    frontExtend.setTargetPosition(60);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    leftGrab.setPosition(.07);
                    rightGrab.setPosition(.07);
                    setPathState(15);
                }
                break;
            case 15:
                if(!frontExtend.isBusy()) {
                    intakeLeft.setPower(-.3);
                    intakeRight.setPower(.3);
                    setPathState(16);
                }
                break;

            case 16:
                if (!follower.isBusy()){
                    follower.followPath(scoreSample2,true);
                    setPathState(17);
                }
                break;
            case 17:
                if(!follower.isBusy()) {
                    liftDoor.setPosition(.75);
                    setPathState(18);
                }
                break;
            case 18:
                if(!follower.isBusy()) {
                    intakeLeft.setPower(0);
                    intakeRight.setPower(0);
                    leftGrab.setPosition(.87);
                    rightGrab.setPosition(.87);
                    leftLift.setPosition(.65);
                    rightLift.setPosition(.65);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(700);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(19);
                }
                break;
            case 19:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    liftDoor.setPosition(.54);
                    setPathState(20);
                }
                break;
            case 20:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    follower.followPath(grabSample3,true);
                    setPathState(21);
                }
                break;
            case 21:
                if(!follower.isBusy()) {
                    intakeLeft.setPower(.275);
                    intakeRight.setPower(-.275);
                    leftLift.setPosition(.01);
                    rightLift.setPosition(.01);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    liftDoor.setPosition(.5);
                    setPathState(22);
                }
                break;
            case 22:
                if(!follower.isBusy()) {
                    frontExtend.setPower(.335);
                    frontExtend.setTargetPosition(330);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(23);
                }
                break;
            case 23:
                if(!frontExtend.isBusy()) {
                    frontExtend.setPower(1);
                    frontExtend.setTargetPosition(60);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    leftGrab.setPosition(.07);
                    rightGrab.setPosition(.07);
                    setPathState(24);
                }
                break;
            case 24:
                if(!frontExtend.isBusy()) {
                    intakeLeft.setPower(-.3);
                    intakeRight.setPower(.3);
                    setPathState(25);
                }
                break;
            case 25:
                if(!follower.isBusy()){
                    follower.followPath(scoreSample3,true);
                    setPathState(26);
                }
                break;
            case 26:
                if(!follower.isBusy()) {
                    liftDoor.setPosition(.75);
                    setPathState(27);
                }
                break;
            case 27:
                if(!follower.isBusy()) {
                    intakeLeft.setPower(0);
                    intakeRight.setPower(0);
                    leftGrab.setPosition(.87);
                    rightGrab.setPosition(.87);
                    leftLift.setPosition(.65);
                    rightLift.setPosition(.65);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(700);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(28);
                }
                break;
            case 28:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    liftDoor.setPosition(.54);
                    setPathState(29);
                }
                break;
            case 29:
                if (pathTimer.getElapsedTimeSeconds() > 1 && pathTimer.getElapsedTimeSeconds() < 2) {
                    follower.followPath(gofoward,true);
                    setPathState(30);
                }
                break;

            case 30:
                if(!follower.isBusy()) {
                    intakeLeft.setPower(0);
                    intakeRight.setPower(0);
                    leftGrab.setPosition(.07);
                    rightGrab.setPosition(.07);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    ascentMotor.setPosition(.18);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frontExtend.setPower(1);
                    frontExtend.setTargetPosition(0);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(31);
                }
                break;
            case 31:
                if (!follower.isBusy()){
                    follower.followPath(park,true);
                    setPathState(32);
                }
                break;
            case 32:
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
        telemetry.addData("position",frontExtend.getCurrentPosition());
        telemetry.addData("time",actionTimer.getElapsedTimeSeconds());
        telemetry.update();
    }

    @Override
    public void init() {
        pathTimer = new Timer();
        opmodeTimer = new Timer();
        opmodeTimer.resetTimer();
        actionTimer = new Timer();

        Constants.setConstants(FConstants.class, LConstants.class);
        follower = new Follower(hardwareMap);

        follower.setMaxPower(.625);
        //SAMPLE MOTORS
        liftArm = hardwareMap.get(DcMotorEx.class, "SL");
        //SAMPLE MOTORS | SERVOS
        leftLift = hardwareMap.get(Servo.class, "LLS");
        rightLift = hardwareMap.get(Servo.class, "RLS");
        liftDoor = hardwareMap.get(Servo.class, "LD");
        specimenMotor = hardwareMap.get(Servo.class,"SM");
        specimenGrab = hardwareMap.get(Servo.class,"SG");
        ascentMotor = hardwareMap.get(Servo.class,"AS");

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


