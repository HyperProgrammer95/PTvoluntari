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
    public DcMotor motorfix;
    public static double pos;
    public static double power;
    public static boolean turn = false;

    @Override
    public void runOpMode() throws InterruptedException {
        servo = hardwareMap.get(Servo.class, "servo");
        motor = hardwareMap.get(DcMotor.class, "motor");
        motorfix = hardwareMap.get(DcMotor.class, "motorfix");
        pos = 0.0;
        power = 0.0;
        servo.setPosition(pos);
        motor.setPower(power);
        motorfix.setPower(0);
        waitForStart();


        while (opModeIsActive()) {
            servo.setPosition(pos);
            motor.setPower(power);
            if(turn) {
                motorfix.setPower(1);
                sleep(35);
                motorfix.setPower(0);
                turn = false;
            }
        }
    }
}