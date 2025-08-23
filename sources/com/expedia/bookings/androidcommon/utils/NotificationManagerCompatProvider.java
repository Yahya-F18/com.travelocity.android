package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import androidx.core.app.C3747q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationManagerCompatProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatProvider;", "Lcom/expedia/bookings/androidcommon/utils/NotificationManagerCompatSource;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "areNotificationsEnabled", "()Z", "Landroidx/core/app/q;", "notificationManagerCompat", "Landroidx/core/app/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NotificationManagerCompatProvider implements NotificationManagerCompatSource {
    public static final int $stable = 8;

    @NotNull
    private final C3747q notificationManagerCompat;

    public NotificationManagerCompatProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C3747q c3747qM16418c = C3747q.m16418c(context);
        Intrinsics.checkNotNullExpressionValue(c3747qM16418c, "from(...)");
        this.notificationManagerCompat = c3747qM16418c;
    }

    @Override // com.expedia.bookings.androidcommon.utils.NotificationManagerCompatSource
    public boolean areNotificationsEnabled() {
        return this.notificationManagerCompat.m16421a();
    }
}
