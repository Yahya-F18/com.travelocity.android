package com.expedia.bookings.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationIntentUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationIntentUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "generateSchedulePendingIntent", "Landroid/app/PendingIntent;", "notification", "Lcom/expedia/bookings/notification/Notification;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationIntentUtils {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public NotificationIntentUtils(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final PendingIntent generateSchedulePendingIntent(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intent intent = new Intent(this.context, (Class<?>) NotificationReceiver.class);
        intent.setData(Uri.parse("expedia://notification/schedule/" + notification.getUniqueId()));
        intent.putExtra("EXTRA_ACTION", 0);
        intent.putExtra("EXTRA_NOTIFICATION", notification.toJson().toString());
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, 0, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }
}
