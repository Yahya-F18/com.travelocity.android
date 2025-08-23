package com.expedia.bookings.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.activity.DeepLinkRouterActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: IntentLauncher.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/utils/IntentLauncher;", "", "<init>", "()V", "openExternalUrl", "", "context", "Landroid/content/Context;", "url", "", "openInternalUrl", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class IntentLauncher {
    public static final int $stable = 0;

    @NotNull
    public static final IntentLauncher INSTANCE = new IntentLauncher();

    private IntentLauncher() {
    }

    public final void openExternalUrl(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C0149a.startActivity(context, new Intent("android.intent.action.VIEW", Uri.parse(url)), null);
    }

    public final void openInternalUrl(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intentPutExtra = new Intent(context, (Class<?>) DeepLinkRouterActivity.class).putExtra("shouldPlayAnimation", false).putExtra("isInternalDeepLink", true).putExtra("buildNewTask", true);
        intentPutExtra.setData(Uri.parse(url));
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "apply(...)");
        C0149a.startActivity(context, intentPutExtra, null);
    }
}
