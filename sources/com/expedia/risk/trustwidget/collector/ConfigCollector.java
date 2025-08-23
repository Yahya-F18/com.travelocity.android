package com.expedia.risk.trustwidget.collector;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Pair;
import com.expedia.risk.trustwidget.model.deviceinfo.Config;
import com.expedia.risk.trustwidget.model.deviceinfo.DeviceInfo;
import java.util.Arrays;
import java.util.Formatter;
import java.util.List;

/* loaded from: classes6.dex */
public class ConfigCollector implements Collector<DeviceInfo> {
    private String formatBitmask(int i14, List<Pair<Integer, String>> list, boolean z14) {
        StringBuilder sb4 = new StringBuilder();
        Formatter formatter = new Formatter(sb4);
        String str = "";
        for (Pair<Integer, String> pair : list) {
            int iIntValue = ((Integer) pair.first).intValue();
            if (iIntValue != 0 && iIntValue == (iIntValue & i14)) {
                formatter.format("%s%s", str, pair.second);
                if (!z14) {
                    i14 &= ~iIntValue;
                }
                str = "|";
            }
        }
        if (i14 != 0) {
            formatter.format("%s0x%x", str, Integer.valueOf(i14));
        }
        return sb4.toString();
    }

    @Override // com.expedia.risk.trustwidget.collector.Collector
    public void collectAndSet(Context context, DeviceInfo deviceInfo) {
        Configuration configuration = context.getResources().getConfiguration();
        Config config = new Config();
        config.setFontScale(configuration.fontScale);
        config.setHardKeyboardHidden(configuration.hardKeyboardHidden);
        config.setKeyboard(configuration.keyboard);
        config.setKeyboardHidden(configuration.keyboardHidden);
        config.setLocale(configuration.getLocales().get(0).toString());
        config.setMcc(configuration.mcc);
        config.setMnc(configuration.mnc);
        config.setNavigation(configuration.navigation);
        config.setNavigationHidden(configuration.navigationHidden);
        config.setOrientation(configuration.orientation);
        config.setScreenHeightDp(configuration.screenHeightDp);
        config.setScreenLayout(configuration.screenLayout);
        config.setScreenWidthDp(configuration.screenWidthDp);
        config.setSmallestScreenWidthDp(configuration.smallestScreenWidthDp);
        config.setTouchscreen(configuration.touchscreen);
        config.setUiMode(formatBitmask(configuration.uiMode, Arrays.asList(new Pair(0, "UI_MODE_TYPE_UNDEFINED"), new Pair(1, "UI_MODE_TYPE_NORMAL"), new Pair(2, "UI_MODE_TYPE_DESK"), new Pair(3, "UI_MODE_TYPE_CAR"), new Pair(4, "UI_MODE_TYPE_TELEVISION"), new Pair(5, "UI_MODE_TYPE_APPLIANCE"), new Pair(16, "UI_MODE_NIGHT_NO"), new Pair(32, "UI_MODE_NIGHT_YES")), false));
        deviceInfo.setConfig(config);
    }
}
