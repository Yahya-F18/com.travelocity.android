package com.expedia.bookings.engagement.google;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "delegate", "Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiverDelegate;", "getDelegate", "()Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiverDelegate;", "setDelegate", "(Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiverDelegate;)V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageBroadcastReceiver extends Hilt_GoogleEngageBroadcastReceiver {
    public static final int $stable = 8;
    public GoogleEngageBroadcastReceiverDelegate delegate;

    @NotNull
    public final GoogleEngageBroadcastReceiverDelegate getDelegate() {
        GoogleEngageBroadcastReceiverDelegate googleEngageBroadcastReceiverDelegate = this.delegate;
        if (googleEngageBroadcastReceiverDelegate != null) {
            return googleEngageBroadcastReceiverDelegate;
        }
        Intrinsics.m123828w("delegate");
        return null;
    }

    @Override // com.expedia.bookings.engagement.google.Hilt_GoogleEngageBroadcastReceiver, com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (this.delegate != null) {
            getDelegate().onReceive(context, intent);
        }
    }

    public final void setDelegate(@NotNull GoogleEngageBroadcastReceiverDelegate googleEngageBroadcastReceiverDelegate) {
        Intrinsics.checkNotNullParameter(googleEngageBroadcastReceiverDelegate, "<set-?>");
        this.delegate = googleEngageBroadcastReceiverDelegate;
    }
}
