package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.ftccommon.internal.manualcontrol.commands.MotorCommands;

@TeleOp(name = "Robot: Field Relative Mecanum Drive", group = "Robot")
public class Teleop extends OpMode {
    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;
    DcMotor intake;
    DcMotor Outake;
    Servo Servo0;
    Servo Servo1;


    // This declares the IMU needed to get the current direction the robot is facing
    IMU imu;

    @Override
    public void init() {
        backLeftDrive = hardwareMap.get(DcMotor.class, "BLmotor");
        backRightDrive = hardwareMap.get(DcMotor.class, "BRmotor");
        frontLeftDrive = hardwareMap.get(DcMotor.class, "FLmotor");
        frontRightDrive = hardwareMap.get(DcMotor.class, "FRmotor");
        intake = hardwareMap.get(DcMotor.class, "Intake");
        Outake = hardwareMap.get(DcMotor.class, "Outake");
        Servo0 = hardwareMap.get(Servo.class, "Blue Servo");
        Servo1 = hardwareMap.get(Servo.class, "Yellow Servo");


        backLeftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        frontLeftDrive.setDirection(DcMotorSimple.Direction.REVERSE);
        Outake.setDirection(DcMotorSimple.Direction.REVERSE);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        Outake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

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
        float Outake_speed = gamepad2.left_trigger;
        boolean Servo0_position = gamepad2.a;
        boolean Servo1_position = gamepad2.b;

        if (Servo0_position) {
            Servo0.setPosition(1.0); // Move to open/extended position
        } else {
            Servo0.setPosition(0.0); // Return to closed/rest position
        }

        if (Servo1_position) {
            Servo1.setPosition(1.0);
        } else {
            Servo1.setPosition(0.0);


            backLeftDrive.setPower(control_speed * (-control_y - control_x + rotation));
            backRightDrive.setPower(control_speed * (-control_y + control_x - rotation));
            frontLeftDrive.setPower(control_speed * (control_y - control_x - rotation));
            frontRightDrive.setPower(control_speed * (control_y + control_x + rotation));
            intake.setPower(-intake_speed);
            Outake.setPower(-Outake_speed);


        }
    }
}