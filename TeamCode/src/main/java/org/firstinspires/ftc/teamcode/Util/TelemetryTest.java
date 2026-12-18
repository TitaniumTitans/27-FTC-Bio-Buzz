package org.firstinspires.ftc.teamcode.Util;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Test Telemetry Panels Style", group = "Dev")
public class TelemetryTest extends OpMode {
    TelemetryManager.TelemetryWrapper panelsTelemetry = PanelsTelemetry.INSTANCE.getFtcTelemetry();

    @Override
    public void init() {
        panelsTelemetry.addData("Key", "Value");

        panelsTelemetry.update();
    }

    @Override
    public void loop() {

    }
}