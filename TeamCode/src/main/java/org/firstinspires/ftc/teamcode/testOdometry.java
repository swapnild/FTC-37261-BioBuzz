package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.autonomous.AutonomousFunctions;
@TeleOp
public class testOdometry extends AutonomousFunctions {
    @Override
    public void runOpMode() {
        initialize_hardware();
        mecanumDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        updateOdometry();
    }
}
