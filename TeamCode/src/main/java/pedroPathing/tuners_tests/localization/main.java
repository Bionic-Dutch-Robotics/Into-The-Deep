package pedroPathing.tuners_tests.localization;

import static java.lang.Thread.sleep;

import android.os.SystemClock;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="KrabbyTeleOp")
public class main extends OpMode {

    //Drive Motors
    public DcMotorEx frontLeft; //= 0;
    public DcMotorEx frontRight; //= 3;
    public DcMotorEx backLeft; //= 2;
    public DcMotorEx backRight; //= 1;
    public boolean play = false;
    public int start_time = 0;
    //Arm Motors
    public DcMotorEx liftArm; //= ?
    public Servo ascentMotor;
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
    /*public ColorSensor color_REV_ColorRangeSensor;
    public double prox(){
        return ((DistanceSensor) color_REV_ColorRangeSensor).getDistance(DistanceUnit.CM);
    }*/
    double multiplier = 1;
    double loopTime = 0;


    public void init() {
        //Drive Motors
        frontLeft = hardwareMap.get(DcMotorEx.class, "FL");
        frontRight = hardwareMap.get(DcMotorEx.class, "FR");
        backLeft = hardwareMap.get(DcMotorEx.class, "BL");
        backRight = hardwareMap.get(DcMotorEx.class, "BR");
        //color_REV_ColorRangeSensor = hardwareMap.get(ColorSensor.class, "sensor");



        //Arm Motors
        liftArm = hardwareMap.get(DcMotorEx.class, "SL");
        leftLift = hardwareMap.get(Servo.class, "LLS");
        rightLift = hardwareMap.get(Servo.class, "RLS");
        liftDoor = hardwareMap.get(Servo.class, "LD");
        leftGrab = hardwareMap.get(Servo.class, "LG");
        rightGrab = hardwareMap.get(Servo.class, "RG");
        specimenMotor = hardwareMap.get(Servo.class,"SM");
        specimenGrab = hardwareMap.get(Servo.class,"SG");
        leftRight = hardwareMap.get(Servo.class,"LR");
        intakeLeft = hardwareMap.get(CRServo.class,"IL");
        intakeRight = hardwareMap.get(CRServo.class,"IR");
        frontExtend = hardwareMap.get(DcMotorEx.class, "FE");
        ascentMotor = hardwareMap.get(Servo.class,"AS");



        //Reverse direction of drive motors
        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);
        rightLift.setDirection(Servo.Direction.REVERSE);
        rightGrab.setDirection(Servo.Direction.REVERSE);
        frontExtend.setDirection(DcMotorSimple.Direction.REVERSE);

        //Adaptive Braking - all normal motors
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        liftArm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontExtend.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //Encoder Defining
        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        liftArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        frontExtend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


        //Starter Positions
        ;
    }

    public void loop() {

        if (!play) {
            liftArm.setPower(0);
            liftArm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            leftLift.setPosition(0.05);
            rightLift.setPosition(0.05);
            liftDoor.setPosition(0.5);
            leftGrab.setPosition(.87);
            rightGrab.setPosition(.87);
            leftRight.setPosition(0.49);
            specimenMotor.setPosition(.51);
            start_time = (int) getRuntime();
            play = true;

//---------------------------------------------------------------------GAMEPAD 2 CODE--------------------------------------------------------------------------------------
        }
        //RAISE BACK ARM UP
        if (gamepad2.right_bumper) {
            leftGrab.setPosition(.87);
            rightGrab.setPosition(.87);
            liftArm.setTargetPosition(710);
            liftArm.setPower(.9);
            liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftLift.setPosition(0.65);
            rightLift.setPosition(0.65);
            liftDoor.setPosition(0.75);
        }

        if (gamepad2.a) {
            frontExtend.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            frontExtend.setPower(0);
            frontExtend.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        }

        //LOWER BACK ARM
        else if (gamepad2.left_bumper) {
            liftDoor.setPosition(0.75);
            liftArm.setTargetPosition(8);
            liftArm.setPower(0.775);
            liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftLift.setPosition(0.05);
            rightLift.setPosition(0.05);
            liftDoor.setPosition(0.5);
            SystemClock.sleep(200);
            leftRight.setPosition(0.49);
            leftGrab.setPosition(.07);
            rightGrab.setPosition(.07);
        }

        //resets slid
        if (gamepad2.x) {
            frontExtend.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            frontExtend.setPower(-.6);

        }



        // Specimen arm at rest
        if (gamepad2.left_trigger > 0.01) {
            specimenMotor.setPosition(0.51);
        }

        // Specimen arm at open
        if (gamepad2.right_trigger > 0.01) {
            specimenMotor.setPosition(0.19);//.22

        }

        // Drop position for specimen
        if (gamepad2.y) {
            liftArm.setTargetPosition(495);
            liftArm.setPower(0.775);
            liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftLift.setPosition(.65);
            rightLift.setPosition(.65);
            leftGrab.setPosition(.55);
            rightGrab.setPosition(.55);
        }
        if (gamepad2.b) {
            liftArm.setTargetPosition(630);
            liftArm.setPower(1);
            liftArm.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        }

        // Door Closed
        if (gamepad2.dpad_down) {
            liftDoor.setPosition(0.75);

        }

        // Door Open
        if (gamepad2.dpad_up) {
            liftDoor.setPosition(0.55);


        }

        //closed claw
        if (gamepad2.dpad_left) {
            specimenGrab.setPosition(.21);
        }
        //open claw
        if (gamepad2.dpad_right) {
            specimenGrab.setPosition(.52);

        }
        if (gamepad2.right_stick_button){
            ascentMotor.setPosition(.18);
        }
        if (gamepad2.left_stick_button){
            ascentMotor.setPosition(.75);
        }


//----------------------------------------------------------GAMEPAD 1 CODE--------------------------------------------------------------------------------------
        //FRONT ARM UP
        /*if (gamepad1.y) {
            leftGrab.setPosition(0.07); //0.27
            rightGrab.setPosition(0.07);
            leftRight.setPosition(0.49);
        }

        //FRONT ARM DOWN
        else if(gamepad1.a){
            leftGrab.setPosition(.87);
            rightGrab.setPosition(.87);
        }*/

        // EXTEND FRONT ARM
        if (gamepad1.dpad_up){
            frontExtend.setPower(1);
            frontExtend.setTargetPosition(287);
            frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        }

        //RETRACT FRONT ARM
        else if (gamepad1.dpad_down){
            frontExtend.setPower(1);
            frontExtend.setTargetPosition(65);
            frontExtend.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftGrab.setPosition(0.07); //0.27
            rightGrab.setPosition(0.07);

        }

        //OUTTAKE
        if (gamepad1.left_trigger > 0.05){
            intakeLeft.setPower(-.35);
            intakeRight.setPower(.35);


        }

        //INTAKE
        else if(gamepad1.right_trigger > 0.05){
            intakeLeft.setPower(.5);
            intakeRight.setPower(-.5);
        }

        //HOLD INTAKE POSITION
        else if (gamepad1.left_bumper){
            leftRight.setPosition(0.49);
        }
        //RESET INTAKE POSITION
        else{
            //brushMove.setPower(0);
            intakeLeft.setPower(0);
            intakeRight.setPower(0);
        }

        if (gamepad1.dpad_right) {
            leftRight.setPosition(.22);
        }

        if (gamepad1.dpad_left){
            leftRight.setPosition(.72);
        }

        if (gamepad1.right_bumper) {
            intakeLeft.setPower(.35);
            intakeRight.setPower(-.35);
        }


        /*if (prox() < 3) {
            intakeLeft.setPower(.5);
            intakeRight.setPower(-.5);
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.fromNumber(94));
        } else if ((getRuntime() - start_time) < 80) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.fromNumber(88));
        } else if ((getRuntime() - start_time)  > 120) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.fromNumber(44));
        } else if ((getRuntime() - start_time)  > 115) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.fromNumber(80));
        } else if ((getRuntime() - start_time)  > 90) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.fromNumber(82));
        } else if ((getRuntime() - start_time)  > 80) {
            blinkinLedDriver.setPattern(RevBlinkinLedDriver.BlinkinPattern.fromNumber(85));
        }*/

        telemetry.addData("time", getRuntime());

        telemetry.addData("Motor value: ", liftArm.getCurrentPosition());
        telemetry.update();


        //DRIVE CODE

        double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
        double x = gamepad1.left_stick_x * 1.1; // Counteract imperfect strafing
        double rx = gamepad1.right_stick_x;
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);

        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        frontLeft.setPower(multiplier * frontLeftPower);
        backLeft.setPower(multiplier * backLeftPower);
        frontRight.setPower(multiplier * frontRightPower);
        backRight.setPower(multiplier * backRightPower);

        if (gamepad1.b){
            multiplier = 1;
        }
        else if (gamepad1.x){
            multiplier = 0.5;
        }

    }
}
