package com.expedia.bookings.utils;

import android.content.Intent;
import java.util.List;

/* loaded from: classes5.dex */
public interface DebugMenu {

    public static class DebugActivityInfo {
        public String className;
        public String displayName;
    }

    void addShortcutsForAllLaunchers();

    List<DebugActivityInfo> getDebugActivityInfoList();

    Intent getSettingActivityIntent();

    void startTestActivity(String str);
}
