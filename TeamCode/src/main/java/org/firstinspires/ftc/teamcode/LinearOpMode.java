package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name = "Test")
public class LinearOpMode extends com.qualcomm.robotcore.eventloop.opmode.LinearOpMode {
    public Servo servo;
    public DcMotor motor;

    public static double pos;
    public static double power;

    @Override
    public void runOpMode() throws InterruptedException {
        servo = hardwareMap.get(Servo.class, "servo");
        motor = hardwareMap.get(DcMotor.class, "motor");

        pos = 0.0;
        power = 0.0;
        servo.setPosition(pos);
        motor.setPower(power);

        waitForStart();

        while (opModeIsActive()) {
            //pos = gamepad1.left_stick_y;
            //power = gamepad1.right_trigger;
            servo.setPosition(pos);
            motor.setPower(power);
        }
    }
}