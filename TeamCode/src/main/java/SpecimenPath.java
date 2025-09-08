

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

@Autonomous(name = "SpecimenPath")
public class SpecimenPath extends OpMode {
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
    private final Pose startPose = new Pose(9.54, 59.28, Math.toRadians(0));
    //line 1
    private final Pose scorePose = new Pose(41.5, 76.82, Math.toRadians(0));
    //line 2
    private final Pose curve1Pose = new Pose(24.3, 34.74, Math.toRadians(0));
    private final Pose curve1controlPose = new Pose(9.65, 53, Math.toRadians(0));
    //line 3
    private final Pose forward1Pose = new Pose(61.13, 28.92, Math.toRadians(0));
    private final Pose forward1controlPose = new Pose(70.77, 46.77, Math.toRadians(0));
    //line 4
    private final Pose backward1Pose = new Pose(15, 28.92, Math.toRadians(0));
    //line 5
    private final Pose forward2Pose = new Pose(58.56, 19.5, Math.toRadians(0));
    private final Pose forward2controlPose = new Pose(81.54, 37.6, Math.toRadians(0));
    //private final Pose forward2controlPose = new Pose(72.69,40.494, Math.toRadians(0));
    //line 6
    private final Pose backward2Pose = new Pose(15, 19.5, Math.toRadians(0));
    //line 7
    private final Pose forward3Pose = new Pose(58.04, 9.84, Math.toRadians(0));
    private final Pose forward3controlPose = new Pose(79.73, 32.94, Math.toRadians(0));
    //line 8
    private final Pose backward3Pose = new Pose(10.25, 16.5, Math.toRadians(0));
    //line 9
    private final Pose slowbackPose = new Pose(9.5, 40, Math.toRadians(0));
    private final Pose slowbackcontrolPose = new Pose(34.173, 42.27, Math.toRadians(0));
    //line 10
    private final Pose curve2Pose = new Pose(41.25,72.82,Math.toRadians(0));
    private final Pose curve2controlPose = new Pose(22.7,76.12,Math.toRadians(0));
    //line 11
    private final Pose curve3Pose = new Pose(9.5,40,Math.toRadians(0));
    private final Pose curve3controlPose = new Pose(22.7,76.12,Math.toRadians(0));
    private final Pose curve4Pose = new Pose(41.25,74.82,Math.toRadians(0));
    private final Pose curve4controlPose = new Pose(22.7,80.12,Math.toRadians(0));





    private Path scorePreload;
    private PathChain grabPickup1, grabPickup2, grabPickup3, grabPickup4,grabPickup5, scorePickup1, scorePickup2, scorePickup3, scorePickup4;








    public void buildPaths() {
        //line 1
        scorePreload = new Path(new BezierLine(new Point(startPose), new Point(scorePose)));
        scorePreload.setLinearHeadingInterpolation(startPose.getHeading(), scorePose.getHeading());
        //line 2
        grabPickup1 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(scorePose), new Point(curve1controlPose),new Point(curve1Pose)))
                .setLinearHeadingInterpolation(scorePose.getHeading(), curve1Pose.getHeading())
                .build();
        //line 3
        scorePickup1 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(curve1Pose), new Point(forward1controlPose), new Point(forward1Pose)))
                .setLinearHeadingInterpolation(curve1Pose.getHeading(), forward1Pose.getHeading())
                .build();
        //line 4
        grabPickup2 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(forward1Pose), new Point(backward1Pose)))
                .setLinearHeadingInterpolation(forward1Pose.getHeading(), backward1Pose.getHeading())
                .build();
        //line 5
        scorePickup2 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(backward1Pose), new Point(forward2controlPose), new Point(forward2Pose)))
                .setLinearHeadingInterpolation(backward1Pose.getHeading(), forward2Pose.getHeading())
                .build();
        //line 6
        grabPickup3 = follower.pathBuilder()
                .addPath(new BezierLine(new Point(forward2Pose), new Point(backward2Pose)))
                .setLinearHeadingInterpolation(forward2Pose.getHeading(), backward2Pose.getHeading())
                .build();

        //line 9
        scorePickup4 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(backward2Pose),new Point(slowbackcontrolPose), new Point(slowbackPose)))
                .setLinearHeadingInterpolation(backward2Pose.getHeading(), slowbackPose.getHeading())
                .build();
        //line 10
        grabPickup5 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(slowbackPose), new Point(curve2controlPose),new Point(curve2Pose)))
                .setLinearHeadingInterpolation(slowbackPose.getHeading(), curve2Pose.getHeading())
                .build();
        grabPickup4 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(curve2Pose), new Point(curve3controlPose),new Point(curve3Pose)))
                .setLinearHeadingInterpolation(curve2Pose.getHeading(), curve3Pose.getHeading())
                .build();
        scorePickup3 = follower.pathBuilder()
                .addPath(new BezierCurve(new Point(curve3Pose), new Point(curve4controlPose),new Point(curve4Pose)))
                .setLinearHeadingInterpolation(curve3Pose.getHeading(), curve4Pose.getHeading())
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
                specimenGrab.setPosition(.21);
                leftLift.setPosition(.5);
                rightLift.setPosition(.5);
                liftArm.setPower(1);
                liftArm.setTargetPosition(460);
                liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                SystemClock.sleep(500);
                follower.followPath(scorePreload);
                SystemClock.sleep(500);
                setPathState(1);
                break;
            case 1:
                specimenMotor.setPosition(.19);
                setPathState(2);
                break;
            case 2:
                if(!follower.isBusy()) {
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(640);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(900);
                    specimenGrab.setPosition(.55);
                    specimenMotor.setPosition(.51);
                    SystemClock.sleep(500);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(3);
                }
                break;
            case 3:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup1,true);
                    setPathState(4);
                }
                break;
            case 4:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup1,true);
                    setPathState(5);
                }
                break;
            case 5:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup2,true);
                    setPathState(6);
                }
                break;
            case 6:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup2,true);

                    setPathState(7);
                }
                break;
            case 7:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup3,true);
                    setPathState(8);
                }
                break;
            /*case 6:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup3, true);
                    setPathState(7);
                }
            case 7:
                if(!follower.isBusy()) {
                    follower.followPath(grabPickup4, true);
                    setPathState(8);
                }*/

                case 8:
                if(!follower.isBusy()) {
                    follower.followPath(scorePickup4,.9, true);
                    setPathState(9);
                }

            case 9:
                if(!follower.isBusy()) {
                    SystemClock.sleep(250);
                    specimenGrab.setPosition(.21);
                    SystemClock.sleep(750);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(460);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(500);
                    follower.followPath(grabPickup5, true);
                    setPathState(10);
                }
                break;
            case 10: specimenMotor.setPosition(.19);
                    setPathState(11);

                break;
            case 11:
                if(!follower.isBusy()) {
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(640);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(900);
                    specimenGrab.setPosition(.55);
                    specimenMotor.setPosition(.51);
                    SystemClock.sleep(500);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(12);
                }
                break;
            case 12:
                if (!follower.isBusy()){
                    follower.followPath(grabPickup4,true);
                    setPathState(13);
                }
                break;
            case 13:
                if (!follower.isBusy()) {
                    specimenGrab.setPosition(.21);
                    SystemClock.sleep(250);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(460);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(14);
                }
                break;
            case 14:
                if (!follower.isBusy()) {
                    follower.followPath(scorePickup3,true);
                    SystemClock.sleep(250);
                    specimenMotor.setPosition(.19);
                    setPathState(15);
                }
                break;
            case 15:
                if (!follower.isBusy()) {
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(660);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    SystemClock.sleep(900);
                    specimenGrab.setPosition(.55);
                    specimenMotor.setPosition(.51);
                    SystemClock.sleep(500);
                    liftArm.setPower(1);
                    liftArm.setTargetPosition(0);
                    liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    frontExtend.setPower(1);
                    frontExtend.setTargetPosition(0);
                    frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
                    setPathState(16);
                }
                break;
            case 16:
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

         follower.setMaxPower(1);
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
