package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name = "Autonomous Red Mode", group = "Robot")
public abstract class RedAutoMode extends LinearOpMode {

    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor intake;
    DcMotor outake;
    Servo servo0;
    Servo servo1;

    @Override
    public void runOpMode() {
        init();

        backLeftDrive = hardwareMap.get(DcMotor.class, "BLmotor");
        backRightDrive = hardwareMap.get(DcMotor.class, "BRmotor");
        frontLeftDrive = hardwareMap.get(DcMotor.class, "FLmotor");
        frontRightDrive = hardwareMap.get(DcMotor.class, "FRmotor");
        intake = hardwareMap.get(DcMotor.class, "Intake");
        outake = hardwareMap.get(DcMotor.class, "Outake");
        servo0 = hardwareMap.get(Servo.class, "Servo0");
        servo1 = hardwareMap.get(Servo.class, "Servo1");


        backLeftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        frontLeftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        outake.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        outake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        waitForStart();

        backLeftDrive.setPower(-1);
        backRightDrive.setPower(0.12);
        frontLeftDrive.setPower(0.12);
        frontRightDrive.setPower(-1);
        sleep(1600);
        backLeftDrive.setPower(-1);
        backRightDrive.setPower(-1);
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(1);
        sleep(250);
        backLeftDrive.setPower(0);
        backRightDrive.setPower(0);
        frontLeftDrive.setPower(0);
        frontRightDrive.setPower(0);
        outake.setPower(1);
        sleep(2000);
        backLeftDrive.setPower(-1);
        backRightDrive.setPower(1);
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(-1);
        outake.setPower(0);
    }
}