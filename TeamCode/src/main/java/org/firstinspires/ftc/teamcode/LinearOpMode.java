package org.firstinspires.ftc.teamcode;

import android.util.Range;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name = "plswork")
public class LinearOpMode extends com.qualcomm.robotcore.eventloop.opmode.LinearOpMode {
    public Servo servo;
    public static double pos;

    @Override
    public void runOpMode() throws InterruptedException {
        servo = hardwareMap.get(Servo.class, "servo");
       // servo.setDirection(Servo.Direction.REVERSE);

        pos = .6;
        servo.setPosition(pos);

        waitForStart();

        while (opModeIsActive()) {
            if (pos<=0.63 && pos>=0.53) {
                servo.setPosition(pos);//0.53 0 0.63
            }
        }
    }
}