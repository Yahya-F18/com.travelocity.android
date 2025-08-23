package com.expedia.bookings.engagement.activity.receiver;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.androidcommon.share.ShareDialogUtilKt;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareTravelTriviaBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u000bJ\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/engagement/activity/receiver/ShareTravelTriviaBroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "shareDialog", "", "activity", "Landroid/app/Activity;", "deepLink", "", "onComplete", "Lkotlin/Function1;", "onReceive", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ShareTravelTriviaBroadcastReceiver extends BaseReceiver {
    public static final int $stable = 0;
    private static Function1<? super String, Unit> callback;

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onReceive(context, intent);
        String str = "Received intent after selection: " + intent.getExtras();
        Function1<? super String, Unit> function1 = callback;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public final void shareDialog(@NotNull Activity activity, @NotNull String deepLink, @NotNull Function1<? super String, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        callback = onComplete;
        ShareDialogUtilKt.shareDialog(activity, deepLink);
    }
}
