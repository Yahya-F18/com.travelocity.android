package com.expedia.risk.trustwidget.collector;

import android.content.Context;
import android.text.TextUtils;
import com.expedia.risk.trustwidget.model.payload.ExecutionContext;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;

/* loaded from: classes6.dex */
public class MACAddressCollector implements Collector<ExecutionContext> {
    private String getMACAddress(String str) throws SocketException {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb4 = new StringBuilder();
                    for (byte b14 : hardwareAddress) {
                        sb4.append(String.format("%02X:", Byte.valueOf(b14)));
                    }
                    if (sb4.length() > 0) {
                        sb4.deleteCharAt(sb4.length() - 1);
                    }
                    return sb4.toString();
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.expedia.risk.trustwidget.collector.Collector
    public void collectAndSet(Context context, ExecutionContext executionContext) throws SocketException {
        String mACAddress = getMACAddress("wlan0");
        if (TextUtils.isEmpty(mACAddress)) {
            mACAddress = getMACAddress("eth0");
        }
        if (TextUtils.isEmpty(mACAddress)) {
            mACAddress = "unknown";
        }
        executionContext.setMacAddress(mACAddress);
    }
}
