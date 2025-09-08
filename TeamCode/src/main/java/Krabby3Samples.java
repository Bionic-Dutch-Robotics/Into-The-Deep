package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous (name = "Krabby3Samples")
public class Krabby3Samples extends LinearOpMode {

    protected DcMotorEx frontLeft;
    protected DcMotorEx frontRight;
    protected DcMotorEx backLeft;
    protected DcMotorEx backRight;
    protected DcMotorEx liftArm;
    protected DcMotorEx frontExtend;
    public Servo liftDoor;
    public Servo leftLift;
    public Servo rightLift;
    public Servo leftGrab;
    public Servo rightGrab;
    //public CRServo brushMove;
    public CRServo intakeLeft;
    public CRServo intakeRight;
    public Servo leftRight;
    public Servo specimenMotor;
    public Servo specimenGrab;



    public void resetMotor() {
        frontLeft.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        frontRight.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        backLeft.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        backRight.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        telemetry.addData("Motor value: ", frontLeft.getCurrentPosition());
        telemetry.update();
    }

    @Override
    public void runOpMode() throws InterruptedException {
        frontLeft = hardwareMap.get(DcMotorEx.class, "FL");
        frontRight = hardwareMap.get(DcMotorEx.class, "FR");
        backLeft = hardwareMap.get(DcMotorEx.class, "BL");
        backRight = hardwareMap.get(DcMotorEx.class, "BR");
        liftArm = hardwareMap.get(DcMotorEx.class, "SL");
        frontExtend = hardwareMap.get(DcMotorEx.class, "FE");
        liftDoor = hardwareMap.get(Servo.class, "LD");
        leftLift = hardwareMap.get(Servo.class, "LLS");
        rightLift = hardwareMap.get(Servo.class, "RLS");
        leftGrab = hardwareMap.get(Servo.class, "LG");
        rightGrab = hardwareMap.get(Servo.class, "RG");
        //brushMove = hardwareMap.get(CRServo.class, "BM");
        intakeLeft = hardwareMap.get(CRServo.class,"IL");
        intakeRight = hardwareMap.get(CRServo.class,"IR");
        leftRight = hardwareMap.get(Servo.class,"LR");
        specimenMotor = hardwareMap.get(Servo.class, "SM");
        specimenGrab = hardwareMap.get(Servo.class,"SG");


        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);
        rightLift.setDirection(Servo.Direction.REVERSE);
        rightGrab.setDirection(Servo.Direction.REVERSE);
        frontExtend.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        frontRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        backLeft.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        backRight.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        waitForStart();

        //



        //sets the base power for all the drive motors
        frontLeft.setPower(.4);
        frontRight.setPower(.4);
        backLeft.setPower(.4);
        backRight.setPower(.4);
        leftGrab.setPosition(.88);
        rightGrab.setPosition(.88);
        leftRight.setPosition(0.49);

        //strafes to get into position
        frontLeft.setTargetPosition(-180);
        frontRight.setTargetPosition(180);
        backLeft.setTargetPosition(180);
        backRight.setTargetPosition(-180);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(.005);
        rightLift.setPosition(.005);
        sleep(750);

        //reverses back to start arm raise
        resetMotor();
        frontLeft.setPower(.7);
        frontRight.setPower(.7);
        backLeft.setPower(.7);
        backRight.setPower(.7);
        frontLeft.setTargetPosition(-450);
        frontRight.setTargetPosition(-450);
        backLeft.setTargetPosition(-450);
        backRight.setTargetPosition(-450);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(725);

        //turns to line up with the basket
        resetMotor();
        frontLeft.setPower(.31);
        frontRight.setPower(.31);
        backLeft.setPower(.31);
        backRight.setPower(.31);
        frontLeft.setTargetPosition(-700);
        frontRight.setTargetPosition(0);
        backLeft.setTargetPosition(-700);
        backRight.setTargetPosition(0);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(1200);

        //strafes to the side so it doesn't hit back wall
        resetMotor();
        frontLeft.setPower(.25);
        frontRight.setPower(.25);
        backLeft.setPower(.25);
        backRight.setPower(.25);
        frontLeft.setTargetPosition(-125);
        frontRight.setTargetPosition(125);
        backLeft.setTargetPosition(125);
        backRight.setTargetPosition(-125);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(850);

        //lifts arm and raises the bucket
        resetMotor();
        liftArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        liftArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        liftArm.setPower(1);
        liftArm.setTargetPosition(710);
        liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(0.66);
        rightLift.setPosition(0.66);



        //moves back slowly into position
        resetMotor();
        frontLeft.setPower(.25);
        frontRight.setPower(.25);
        backLeft.setPower(.25);
        backRight.setPower(.25);
        frontLeft.setTargetPosition(-375);
        frontRight.setTargetPosition(-375);
        backLeft.setTargetPosition(-375);
        backRight.setTargetPosition(-375);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        liftDoor.setPosition(0.75);
        sleep(850);

        //opens the bucket door
        liftDoor.setPosition(0.52);
        sleep(750);

        //closes the bucket door
        liftDoor.setPosition(.75);
        sleep(100);

        //goes forward so the lift arm doesn't hit the basket
        resetMotor();
        frontLeft.setPower(.5);
        frontRight.setPower(.5);
        backLeft.setPower(.5);
        backRight.setPower(.5);
        frontLeft.setTargetPosition(300);
        frontRight.setTargetPosition(300);
        backLeft.setTargetPosition(300);
        backRight.setTargetPosition(300);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(500);

        //arm goes down
        liftDoor.setPosition(0.5);
        liftArm.setTargetPosition(0);
        liftArm.setPower(0.7);
        liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(0.05);
        rightLift.setPosition(0.05);

        //while (liftArm.isBusy()) {

        //}
        sleep(500);



        //--------------------------------------------------------------ALL NEW CODE FROM HERE TO BOTTOM----------------------------------------------------------

        //rotates so robot will be aligned with wall
        resetMotor();
        frontLeft.setPower(.5);
        frontRight.setPower(.5);
        backLeft.setPower(.5);
        backRight.setPower(.5);
        frontLeft.setTargetPosition(-650);
        frontRight.setTargetPosition(650);
        backLeft.setTargetPosition(-650);
        backRight.setTargetPosition(650 );
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(1000);


        //strafes to the wall so it's the same everytime
        resetMotor();
        frontLeft.setPower(.375);
        frontRight.setPower(.375);
        backLeft.setPower(.375);
        backRight.setPower(.375);
        frontLeft.setTargetPosition(-700);
        frontRight.setTargetPosition(700);
        backLeft.setTargetPosition(700);
        backRight.setTargetPosition(-700);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(1850);

        sleep(350);

        //strafes right to pick up middle sample
        resetMotor();
        frontLeft.setPower(.275);
        frontRight.setPower(.275);
        backLeft.setPower(.275);
        backRight.setPower(.275);
        frontLeft.setTargetPosition(200);
        frontRight.setTargetPosition(-200);
        backLeft.setTargetPosition(-200);
        backRight.setTargetPosition(200);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(1000);

        //starts intake motors
        intakeLeft.setPower(.35);
        intakeRight.setPower(-.35);


        //extends front arm
        resetMotor();
        frontLeft.setPower(.3);
        frontRight.setPower(.3);
        backLeft.setPower(.3);
        backRight.setPower(.3);
        frontLeft.setTargetPosition(75);
        frontRight.setTargetPosition(75);
        backLeft.setTargetPosition(75);
        backRight.setTargetPosition(75);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontExtend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontExtend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontExtend.setPower(.35);
        frontExtend.setTargetPosition(375);
        frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        sleep(1250);

        //retracts front arm
        frontExtend.setTargetPosition(50);
        frontExtend.setPower(1);
        intakeLeft.setPower(0);
        intakeRight.setPower(0);
        frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        sleep(750);

        //lifts intake up
        leftGrab.setPosition(.13); //0.27
        rightGrab.setPosition(0.155);

        //goes forward so lift arm doesn't hit the basket
        resetMotor();
        frontLeft.setPower(.6);
        frontRight.setPower(.6);
        backLeft.setPower(.6);
        backRight.setPower(.6);
        frontLeft.setTargetPosition(65);
        frontRight.setTargetPosition(65);
        backLeft.setTargetPosition(65);
        backRight.setTargetPosition(65);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(800);

        //outtakes the sample into the bucket
        intakeLeft.setPower(-.35);
        intakeRight.setPower(.35);
        sleep(500);

        //intake goes back to start position and stops the rotation
        leftGrab.setPosition(0.88);
        rightGrab.setPosition(0.88);
        intakeLeft.setPower(0);
        intakeRight.setPower(0);



        //strafes right even more to set position up for basket drop
        resetMotor();
        frontLeft.setPower(.3);
        frontRight.setPower(.3);
        backLeft.setPower(.3);
        backRight.setPower(.3);
        frontLeft.setTargetPosition(75);
        frontRight.setTargetPosition(-75);
        backLeft.setTargetPosition(-75);
        backRight.setTargetPosition(75);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(750);

        //rotates to align with basket
        resetMotor();
        frontLeft.setPower(.25);
        frontRight.setPower(.25);
        backLeft.setPower(.25);
        backRight.setPower(.25);
        frontLeft.setTargetPosition(750);
        frontRight.setTargetPosition(-750);
        backLeft.setTargetPosition(750);
        backRight.setTargetPosition(-750);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(1000);

        //lift arm goes up
        resetMotor();
        liftArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        liftArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        liftArm.setTargetPosition(710);
        liftArm.setPower(1);
        liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(0.66);
        rightLift.setPosition(0.66);
        liftDoor.setPosition(0.75);

        //goes back to drop sample in basket
        resetMotor();
        frontLeft.setPower(.35);
        frontRight.setPower(.35);
        backLeft.setPower(.35);
        backRight.setPower(.35);
        frontExtend.setPower(1);
        frontLeft.setTargetPosition(-250);
        frontRight.setTargetPosition(-250);
        backLeft.setTargetPosition(-250);
        backRight.setTargetPosition(-250);
        frontExtend.setTargetPosition(0);
        intakeLeft.setPower(0);
        intakeRight.setPower(0);
        sleep(500);
        frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(850);

        //opens the bucket door
        liftDoor.setPosition(0.52);
        sleep(750);

        //closes the bucket door
        liftDoor.setPosition(.75);
        sleep(500);

        //-------------------------------------------------------------3rd sample code--------------------------------------------
        //goes forward so arm doesn't hit basket
        resetMotor();
        frontLeft.setPower(.35);
        frontRight.setPower(.35);
        backLeft.setPower(.35);
        backRight.setPower(.35);
        frontLeft.setTargetPosition(0);
        frontRight.setTargetPosition(515);
        backLeft.setTargetPosition(0);
        backRight.setTargetPosition(515);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        intakeLeft.setPower(.3);
        intakeRight.setPower(-.3);
        sleep(850);

        //arm goes down
        liftDoor.setPosition(.65);
        liftArm.setTargetPosition(0);
        liftArm.setPower(.7);
        liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(0.05);
        rightLift.setPosition(0.05);
        liftDoor.setPosition(0.49);
        leftRight.setPosition(.54);
        sleep(850);

        //extends front arm
        resetMotor();
        frontExtend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontExtend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontExtend.setTargetPosition(450);
        frontExtend.setPower(.35);
        frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        liftDoor.setPosition(.5);
        sleep(1600);

        //retracts front arm
        frontExtend.setTargetPosition(60);
        frontExtend.setPower(1);
        intakeLeft.setPower(0);
        intakeRight.setPower(0);
        frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        sleep(800);

        //lifts intake up
        leftRight.setPosition(.49);
        leftGrab.setPosition(.13); //0.27
        rightGrab.setPosition(.13);
        sleep(800);

        //outtakes
        intakeLeft.setPower(-.35);
        intakeRight.setPower(.35);
        sleep(400);

        leftGrab.setPosition(0.88); //0.27
        rightGrab.setPosition(0.88);
        intakeLeft.setPower(0);
        intakeRight.setPower(0);
        sleep(250);

        //lift arm goes up
        resetMotor();
        liftArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        liftArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        liftArm.setTargetPosition(710);
        liftArm.setPower(1);
        liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(0.66);
        rightLift.setPosition(0.66);
        liftDoor.setPosition(0.75);
        sleep(1000);

        resetMotor();
        frontLeft.setPower(.35);
        frontRight.setPower(.35);
        backLeft.setPower(.35);
        backRight.setPower(.35);
        frontLeft.setTargetPosition(222);
        frontRight.setTargetPosition(-222);
        backLeft.setTargetPosition(222);
        backRight.setTargetPosition(-222);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(750);

        //goes back to drop sample in basket
        resetMotor();
        frontLeft.setPower(.35);
        frontRight.setPower(.35);
        backLeft.setPower(.35);
        backRight.setPower(.35);
        frontExtend.setPower(.9);
        frontLeft.setTargetPosition(-250);
        frontRight.setTargetPosition(-250);
        backLeft.setTargetPosition(-250);
        backRight.setTargetPosition(-250);
        frontExtend.setTargetPosition(0);
        frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        sleep(700);

        //opens the bucket door
        liftDoor.setPosition(0.52);
        sleep(750);

        //closes the bucket door
        liftDoor.setPosition(.75);
        sleep(500);

        //goes forward so arm doesn't hit basket
        resetMotor();
        frontLeft.setPower(.35);
        frontRight.setPower(.35);
        backLeft.setPower(.35);
        backRight.setPower(.35);
        frontLeft.setTargetPosition(350);
        frontRight.setTargetPosition(350);
        backLeft.setTargetPosition(350);
        backRight.setTargetPosition(350);
        frontLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        frontRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backLeft.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        backRight.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        intakeLeft.setPower(.35);
        intakeRight.setPower(-.35);
        sleep(400);

        //arm goes down
        liftDoor.setPosition(.65);
        liftArm.setTargetPosition(0);
        liftArm.setPower(.7);
        liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        leftLift.setPosition(0.03);
        rightLift.setPosition(0.03);
        sleep(5000);























    }
}

