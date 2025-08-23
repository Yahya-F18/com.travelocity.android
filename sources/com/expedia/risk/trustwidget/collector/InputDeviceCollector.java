package com.expedia.risk.trustwidget.collector;

import android.content.Context;
import android.view.InputDevice;
import com.expedia.risk.trustwidget.model.deviceinfo.DeviceInfo;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class InputDeviceCollector implements Collector<DeviceInfo> {
    @Override // com.expedia.risk.trustwidget.collector.Collector
    public void collectAndSet(Context context, DeviceInfo deviceInfo) {
        int[] deviceIds = InputDevice.getDeviceIds();
        com.expedia.risk.trustwidget.model.deviceinfo.InputDevice inputDevice = new com.expedia.risk.trustwidget.model.deviceinfo.InputDevice();
        if (deviceIds.length > 0) {
            inputDevice.setDeviceCount(deviceIds.length);
            ArrayList arrayList = new ArrayList(deviceIds.length);
            for (int i14 = 0; i14 < deviceIds.length; i14++) {
                int i15 = deviceIds[i14];
                arrayList.add(String.format("#%d: id = 0x%x  %s", Integer.valueOf(i14), Integer.valueOf(i15), InputDevice.getDevice(i15)));
            }
            inputDevice.setDevices(arrayList);
        }
        deviceInfo.setInputDevice(inputDevice);
    }
}
