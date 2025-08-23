package com.expedia.bookings.utils;

import android.app.Activity;
import androidx.annotation.NonNull;

/* loaded from: classes5.dex */
public class DebugMenuFactory {
    public static DebugMenu newInstance(@NonNull Activity activity) {
        return new NoOpDebugMenuImpl();
    }
}
