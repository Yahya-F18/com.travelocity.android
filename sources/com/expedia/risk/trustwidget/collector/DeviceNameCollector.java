package com.expedia.risk.trustwidget.collector;

import android.content.Context;
import android.os.Build;
import com.expedia.risk.trustwidget.model.payload.ExecutionContext;

/* loaded from: classes6.dex */
public class DeviceNameCollector implements Collector<ExecutionContext> {
    private String capitalize(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        char cCharAt = str.charAt(0);
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        return Character.toUpperCase(cCharAt) + str.substring(1);
    }

    @Override // com.expedia.risk.trustwidget.collector.Collector
    public void collectAndSet(Context context, ExecutionContext executionContext) {
        String strCapitalize;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            strCapitalize = capitalize(str2);
        } else {
            strCapitalize = capitalize(str) + " " + str2;
        }
        executionContext.setDeviceName(strCapitalize);
    }
}
