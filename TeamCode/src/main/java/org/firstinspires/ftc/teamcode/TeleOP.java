package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@Config
@TeleOp(name = "NORMAL TELEOP")
public class TeleOP extends OpMode {
    public Servo servo;
    public static boolean grab = false;
    public void init(){
        servo = hardwareMap.get(Servo.class, "servo");
    }
    public void start(){

    }
    public void loop(){
        if (grab==true) {
            servo.setPosition(0.53);
        }
        else {
            servo.setPosition(0.63);
        }
    }
}
