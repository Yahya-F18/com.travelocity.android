package com.expedia.risk.trustwidget.collector;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.risk.trustwidget.model.deviceinfo.Battery;
import com.expedia.risk.trustwidget.model.deviceinfo.DeviceInfo;
import com.google.android.libraries.places.api.model.PlaceTypes;

/* loaded from: classes6.dex */
public class BatteryInfoCollector implements Collector<DeviceInfo> {
    @Override // com.expedia.risk.trustwidget.collector.Collector
    public void collectAndSet(Context context, DeviceInfo deviceInfo) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Battery battery = new Battery();
        battery.setPresent(intentRegisterReceiver.getBooleanExtra("present", false));
        battery.setTechnology(intentRegisterReceiver.getStringExtra("technology"));
        battery.setStatus(intentRegisterReceiver.getIntExtra("status", -1));
        battery.setPlugged(intentRegisterReceiver.getIntExtra("plugged", -1));
        battery.setHealth(intentRegisterReceiver.getIntExtra(PlaceTypes.HEALTH, -1));
        battery.setLevel(String.format("%d of %d", Integer.valueOf(intentRegisterReceiver.getIntExtra(BranchConstants.BRANCH_EVENT_LEVEL, -1)), Integer.valueOf(intentRegisterReceiver.getIntExtra("scale", -1))));
        battery.setTemperature(intentRegisterReceiver.getIntExtra("temperature", -1));
        battery.setVoltage(intentRegisterReceiver.getIntExtra("voltage", -1));
        deviceInfo.setBattery(battery);
    }
}
