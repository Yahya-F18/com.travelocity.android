package com.expedia.bookings.androidcommon.connectivity;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemServiceProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/connectivity/SystemServiceProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getTelephonyManager", "Landroid/telephony/TelephonyManager;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SystemServiceProvider {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public SystemServiceProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final TelephonyManager getTelephonyManager() {
        Object systemService = this.context.getSystemService(ULScreensKt.PHONE);
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }
}
