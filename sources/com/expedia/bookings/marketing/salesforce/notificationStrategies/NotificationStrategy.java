package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import android.content.Context;
import androidx.core.app.C3743m;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationStrategy.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationStrategy;", "", "Lcom/salesforce/marketingcloud/notifications/NotificationMessage;", "notificationMessage", "", "canHandle", "(Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Z", "Landroid/content/Context;", "context", "Landroidx/core/app/m$e;", "getNotificationBuilder", "(Landroid/content/Context;Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Landroidx/core/app/m$e;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface NotificationStrategy {
    boolean canHandle(@NotNull NotificationMessage notificationMessage);

    @NotNull
    C3743m.e getNotificationBuilder(@NotNull Context context, @NotNull NotificationMessage notificationMessage);
}
