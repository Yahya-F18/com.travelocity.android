package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareTargetBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH$¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/ShareTargetBroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "onShareTargetReceived", "tripType", "", "shareTarget", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class ShareTargetBroadcastReceiver extends BaseReceiver {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onReceive(context, intent);
        Bundle extras = intent.getExtras();
        if (extras == null || (str = SettingUtils.get(context, "TripType", (String) null)) == null) {
            return;
        }
        Iterator<String> it = extras.keySet().iterator();
        while (it.hasNext()) {
            String string = extras.getString(it.next());
            if (string != null) {
                onShareTargetReceived(str, StringsKt.m130338m1(StringsKt.m130322e1(string, "{", null, 2, null), AgentHeaderCreator.AGENT_DIVIDER, null, 2, null));
            }
        }
    }

    public abstract void onShareTargetReceived(@NotNull String tripType, @NotNull String shareTarget);
}
