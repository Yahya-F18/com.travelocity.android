package com.expedia.bookings.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BroadCastReceiverUtil.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "", "<init>", "()V", "registerReceiver", "", "context", "Landroid/content/Context;", "receiver", "Landroid/content/BroadcastReceiver;", "filters", "Landroid/content/IntentFilter;", "flags", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BroadCastReceiverUtil {
    public static final int $stable = 0;

    public final void registerReceiver(@NotNull Context context, @NotNull BroadcastReceiver receiver, @NotNull IntentFilter filters, int flags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(filters, "filters");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, filters, flags);
        } else {
            context.registerReceiver(receiver, filters);
        }
    }
}
