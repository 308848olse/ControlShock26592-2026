package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.ftccommon.internal.manualcontrol.commands.MotorCommands;

@TeleOp(name = "TeleOp: Mecanum Drive", group = "Robot")
public class Teleop extends OpMode {
    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor intake;
    DcMotor outake;
    Servo servo0;
    Servo servo1;


    // This declares the IMU needed to get the current direction the robot is facing
    IMU imu;

    @Override
    public void init() {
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

    }

    @Override
    public void loop() {
        //This part of the code sends sentences to the driver hub
        telemetry.addLine("Press A to reset Yaw");
        telemetry.addLine("Hold left bumper to drive in robot relative");
        telemetry.addLine("The left joystick sets the robot direction");
        telemetry.addLine("Moving the right joystick left and right turns the robot");

        float control_y = gamepad1.left_stick_y;
        float control_x = gamepad1.left_stick_x;
        float rotation = gamepad1.right_stick_x;
        float control_speed = gamepad1.left_trigger;
        float intake_speed = gamepad2.right_trigger;
        //float outake_speed = gamepad2.left_trigger;

        backLeftDrive.setPower(control_speed * (-control_y - control_x + rotation));
        backRightDrive.setPower(control_speed * (-control_y + control_x - rotation));
        frontLeftDrive.setPower(control_speed * (control_y - control_x - rotation));
        frontRightDrive.setPower(control_speed * (control_y + control_x + rotation));

        intake.setPower(-intake_speed);

        if (gamepad2.right_bumper) {

            intake.setPower(0.4);
        }

        if (gamepad2.left_bumper) {

            outake.setPower(-0.6);
        }

        else {

            outake.setPower(0);
        }

        if (gamepad2.a) {

<<<<<<< HEAD
            servo0.setPosition(0.775);
            servo1.setPosition(0.775);
=======
            servo0.setPosition(0.8);
            servo1.setPosition(0.8);
>>>>>>> af29c37b23b852ec0082f0f09f7e1f0c8659c7cd
        }

        if (gamepad2.b) {
            servo0.setPosition(0);
            servo1.setPosition(0);
        }
    }
}
