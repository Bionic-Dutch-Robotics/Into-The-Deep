/* Copyright (c) 2017 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package pedroPathing.constants;

//import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.roadrunner.geometry.Pose2d;
import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;

import org.firstinspires.ftc.robotcore.external.matrices.OpenGLMatrix;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
/*import org.firstinspires.ftc.robotcore.external.navigation.VuforiaLocalizer;
import org.firstinspires.ftc.robotcore.external.navigation.VuforiaTrackables;
import org.firstinspires.ftc.teamcode.drive.SampleMecanumDrive;*/
import org.openftc.easyopencv.OpenCvWebcam;

import java.util.Locale;

@Config
public class RobotConstants
{
    enum RykMotors
    {

        SL,
        FE,
        ALL
    }

    enum RykServos
    {
        LLS,// Bucket lift up | Left
        RLS,// Bucket lift up | Right
        LD,// Lift Door
        LG,// Intake lift up | Left
        RG,// Intake lift up | Right
        SM,// Specimen Arm
        SG,// Specimen Claw
        LR,// Intake Rotation
        IL,// Intake Bootleg motor | Left
        IR,// Intake Bootleg motor | Right

    }


    /* Public OpMode members. */
    public DcMotorEx frontLeft; //= 0;
    public DcMotorEx frontRight; //= 3;
    public DcMotorEx backLeft; //= 2;
    public DcMotorEx backRight; //= 1;
    public RevBlinkinLedDriver  blinkinLedDriver;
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
    public CRServo intakeLeft;
    public DcMotorEx frontExtend;

    /*public DcMotor upper_right = null;
    public DcMotor upper_left = null;
    public DcMotor lower_left = null;
    public DcMotor lower_right = null;

    public DcMotor Jerry = null;
    public DcMotor Tom = null;

    //    public DcMotor duck_wheel = null;
    public Servo FlameThrower = null;
    public Servo Handsel = null;
    public Servo Grabbel = null;
    public CRServo Sweeper_Left = null;
    public CRServo Sweeper_Right = null;
    public Servo LeftMonkey = null;
    public Servo RightFunky = null;
    public WebcamName eyeOfSauron = null;
    OpenCvWebcam Sauron = null;
    public static BNO055IMU imu = null;*/



//    public DigitalChannel Touche_Linac = null;
//    public DigitalChannel Touche_Winch = null;

    //Orientation angles;

    public static int stallDetectionThreshold = 500;
    public static ElapsedTime HandselClawTimer = new ElapsedTime(ElapsedTime.Resolution.MILLISECONDS);
    public static ElapsedTime GrabbelClawTimer = new ElapsedTime(ElapsedTime.Resolution.MILLISECONDS);
    public static double HandselClawLastPos = 0.0f;
    public static double GrabbelClawLastPos = 0.0f;

    public static double UpAdjust = 10;
    public static int HighJunction = 1110;
    public static int HighJunction_Manual = 1120;
    public static int MidJunction = 830;
    public static int LowJunction = 530;
    public static int GroundJunction = 130;
    public static int FloorPosition = 40;
    public static int DropoffPos = 960; //950
    public static int BottomCone = 80;
    public static int BottomMidCone = 150;
    public static int MiddleCone = 175;
    public static int TopMidCone = 210;
    public static int TopCone = 250;
    public static double SlidePower_Up= 1;
    public static double SlidePower_Down = 0.5;
    public static int ticks_stepSize = 13;
    public static int BUTTON_TRIGGER_TIMER_MS = 500;

    public static int Red_cyclesToRun = 4; // Before 5 and 4
    public static int Blue_cyclesToRun = 3;

    double dSlidePower = 1;

    public static double Claw_Open_Pos = 0.5;
    public static double Claw_Close_Pos = 0.35;

    public static double IntakeInsidePos = 1;
    public static double RightFunkyOutsidePos = 0.5;
    public static double LeftMonkeyOutsidePos = 0.4;

    public static double xSlideOutPos = 0.75;
    public static double xSlideDropPos = 0.5;
    public static double xSlideInPos = 0.43;





    /* local OpMode members. */
    HardwareMap hwMap =  null;
    private ElapsedTime period  = new ElapsedTime();
    //SampleMecanumDrive mecanumDrive;

    /* Constructor */
    public RobotConstants(){

    }

    /* Initialize standard Hardware interfaces */
    public void init(HardwareMap ahwMap) {
        // Save reference to Hardware map
        hwMap = ahwMap;

        //SAMPLE MOTORS
        liftArm = hwMap.get(DcMotorEx.class, "SL");
        //SAMPLE MOTORS | SERVOS
        leftLift = hwMap.get(Servo.class, "LLS");
        rightLift = hwMap.get(Servo.class, "RLS");
        liftDoor = hwMap.get(Servo.class, "LD");
        specimenMotor = hwMap.get(Servo.class,"SM");
        specimenGrab = hwMap.get(Servo.class,"SG");

        //INTAKE MOTORS
        frontExtend = hwMap.get(DcMotorEx.class, "FE");
        //INTAKE MOTORS | SERVOS
        leftGrab = hwMap.get(Servo.class, "LG");
        rightGrab = hwMap.get(Servo.class, "RG");
        leftRight = hwMap.get(Servo.class,"LR");
        intakeLeft = hwMap.get(CRServo.class,"IL");
        intakeRight = hwMap.get(CRServo.class,"IR");

        blinkinLedDriver = hwMap.get(RevBlinkinLedDriver.class, "UG");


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




        //imu = hwMap.get(BNO055IMU.class, "pinpoint");

    }


    String formatAngle( AngleUnit angleUnit, double angle) {
        return formatDegrees(angleUnit.DEGREES.fromUnit(angleUnit, angle));
    }

    String formatDegrees(double degrees) {
        return String.format(Locale.getDefault(), "%.1f", AngleUnit.DEGREES.normalize(degrees));
    }

    public double getBatteryVoltage() {
        double result = Double.POSITIVE_INFINITY;
        for (VoltageSensor sensor : hwMap.voltageSensor) {
            double voltage = sensor.getVoltage();
            if (voltage > 0) {

                result = Math.min(result, voltage);
            }
        }
        return result;
    }

    public void setRunMode(RykMotors eWhichMotor, DcMotor.RunMode eMode )
    {

        /*switch (eWhichMotor){
            case UPPER_LEFT:
                upper_left.setMode(eMode);
                break;
            case UPPER_RIGHT:
                upper_right.setMode(eMode);
                break;
            case LOWER_LEFT:
                lower_left.setMode(eMode);
                break;
            case LOWER_RIGHT:
                lower_right.setMode(eMode);
                break;
            case CAT_MOUSE:
                Jerry.setMode(eMode);
                Tom.setMode(eMode);
                break;
            case ALL_DRIVES:
                lower_right.setMode(eMode);
                lower_left.setMode(eMode);
                upper_right.setMode(eMode);
                upper_left.setMode(eMode);
                break;
            case ALL_ATTACHMENTS:
                break;
            case ALL:
                lower_right.setMode(eMode);
                lower_left.setMode(eMode);
                upper_right.setMode(eMode);
                upper_left.setMode(eMode);
                Jerry.setMode(eMode);
                Tom.setMode(eMode);
                break;
        }
    }

    public void setPower(RykMotors eWhichMotor, double dPower )
    {

        switch (eWhichMotor){
            case UPPER_LEFT:
                upper_left.setPower(dPower);
                break;
            case UPPER_RIGHT:
                upper_right.setPower(dPower);
                break;
            case LOWER_LEFT:
                lower_left.setPower(dPower);
                break;
            case LOWER_RIGHT:
                lower_right.setPower(dPower);
                break;
            case CAT_MOUSE:
                Jerry.setPower(dPower);
                Tom.setPower(dPower);
                break;
            case ALL_DRIVES:
                lower_right.setPower(dPower);
                lower_left.setPower(dPower);
                upper_right.setPower(dPower);
                upper_left.setPower(dPower);
                break;
            case ALL:
                lower_right.setPower(dPower);
                lower_left.setPower(dPower);
                upper_right.setPower(dPower);
                upper_left.setPower(dPower);
                Jerry.setPower(dPower);
                Tom.setPower(dPower);
                break;
        }
    }

    public int getCurrentPosition( RykMotors eWhichMotor )
    {
        switch(eWhichMotor)
        {
            case UPPER_LEFT:
                return upper_left.getCurrentPosition();
            case LOWER_LEFT:
                return lower_left.getCurrentPosition();
            case UPPER_RIGHT:
                return upper_right.getCurrentPosition();
            case LOWER_RIGHT:
                return lower_right.getCurrentPosition();
            case CAT_MOUSE:
                return Jerry.getCurrentPosition();
            default:
                return 0;
        }
    }

    public void setPosition(RykServos eWhichServo, double iPos )
    {
        switch( eWhichServo)
        {
            case FLAMETHROWER:
                FlameThrower.setPosition(iPos);
                break;
            case HANDSEL:
                Handsel.setPosition(iPos);
                break;
            case GRABBEL:
                Grabbel.setPosition(iPos);
                break;
            case LEFT_MONKEY:
                LeftMonkey.setPosition(iPos);
            case RIGHT_FUNKY:
                RightFunky.setPosition(iPos);
            case TWIN_TOWERS:
                Handsel.setPosition(iPos);
                Grabbel.setPosition(iPos);
                break;
            case FUNKY_MONKEY:
                LeftMonkey.setPosition(iPos);
                RightFunky.setPosition(iPos);
            default :
                break;
        }
    }

    public void setCRPower(RykServos eWhichServo, double dPower )
    {
        switch( eWhichServo)
        {
            case SWEEPER_LEFT:
                Sweeper_Left.setPower(dPower);
                break;
            case SWEEPER_RIGHT:
                Sweeper_Right.setPower(dPower);
                break;
            case CAR_WASH:
                Sweeper_Left.setPower(dPower);
                Sweeper_Right.setPower(dPower);
            default :
                break;
        }
    }


    public boolean areMotorsBusy(RykMotors eWhichMotor) {

        switch(eWhichMotor)
        {
            case UPPER_LEFT: // upper left
                return upper_left.isBusy();
            case LOWER_LEFT: // lower left
                return lower_left.isBusy();
            case UPPER_RIGHT: // upper right
                return upper_right.isBusy();
            case LOWER_RIGHT: // lower right
                return lower_right.isBusy();
            case CAT_MOUSE:
                return Jerry.isBusy() && Tom.isBusy();
            case ALL_DRIVES: // All Drives
                return lower_left.isBusy() && lower_right.isBusy() && upper_left.isBusy() && upper_right.isBusy();
            case ALL_ATTACHMENTS:
                //return Linac.isBusy() && duck_wheel.isBusy() && Da_Winch.isBusy();
            case ALL:
                return lower_left.isBusy() && lower_right.isBusy() && upper_left.isBusy() && upper_right.isBusy();
            default:
                return false;
        }
    }

    public void setTargetPosition(RykMotors eWhichMotor, int iPos ) {
        switch (eWhichMotor) {
            case UPPER_LEFT:
                upper_left.setTargetPosition(iPos);
                break;
            case LOWER_LEFT:
                lower_left.setTargetPosition(iPos);
                break;
            case UPPER_RIGHT:
                upper_right.setTargetPosition(iPos);
                break;
            case LOWER_RIGHT:
                lower_right.setTargetPosition(iPos);
                break;
            case CAT_MOUSE:
                Jerry.setTargetPosition(iPos);
                Tom.setTargetPosition(iPos);
                break;
            case ALL_DRIVES:
                lower_right.setTargetPosition(iPos);
                lower_left.setTargetPosition(iPos);
                upper_right.setTargetPosition(iPos);
                upper_left.setTargetPosition(iPos);
                break;
            case ALL:
                lower_right.setTargetPosition(iPos);
                lower_left.setTargetPosition(iPos);
                upper_right.setTargetPosition(iPos);
                upper_left.setTargetPosition(iPos);
                Jerry.setTargetPosition(iPos);
                Tom.setTargetPosition(iPos);
            default:
                break;*/
        }
    }
