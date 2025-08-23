package com.expedia.bookings.androidcommon.share;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareDialogUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0007"}, m122960d2 = {"shareDialog", "", "Landroid/app/Activity;", "shareText", "", "getShareIntent", "Landroid/content/Intent;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShareDialogUtilKt {
    private static final Intent getShareIntent(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        return intent;
    }

    public static final void shareDialog(@NotNull Activity activity, @NotNull String shareText) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        Intent shareIntent = getShareIntent(shareText);
        activity.startActivity(Intent.createChooser(shareIntent, shareIntent.getStringExtra("android.intent.extra.TEXT"), PendingIntent.getBroadcast(activity, 0, new Intent(activity, activity.getClass()), 67108864).getIntentSender()));
    }
}
