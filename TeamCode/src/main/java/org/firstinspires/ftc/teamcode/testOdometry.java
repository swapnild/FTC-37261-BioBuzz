package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.autonomous.AutonomousFunctions;
@TeleOp
public class testOdometry extends AutonomousFunctions {
    @Override
    public void runOpMode() {
        driveToByOdometry(24, 24, 90);
        driveToByOdometry(-24, -24, -90);
        initialize_hardware();
        while (opModeIsActive()) {
            mecanumDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
            updateOdometry();
        }
    }
}
