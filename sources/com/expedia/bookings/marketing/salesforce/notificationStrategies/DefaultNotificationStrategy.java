package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import android.content.Context;
import androidx.core.app.C3743m;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultNotificationStrategy.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/DefaultNotificationStrategy;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationStrategy;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;", "baseNotificationBuilderProvider", "<init>", "(Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;)V", "Lcom/salesforce/marketingcloud/notifications/NotificationMessage;", "notificationMessage", "", "canHandle", "(Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Z", "Landroid/content/Context;", "context", "Landroidx/core/app/m$e;", "getNotificationBuilder", "(Landroid/content/Context;Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Landroidx/core/app/m$e;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DefaultNotificationStrategy implements NotificationStrategy {
    public static final int $stable = 8;

    @NotNull
    private final BaseNotificationBuilderProvider baseNotificationBuilderProvider;

    public DefaultNotificationStrategy(@NotNull BaseNotificationBuilderProvider baseNotificationBuilderProvider) {
        Intrinsics.checkNotNullParameter(baseNotificationBuilderProvider, "baseNotificationBuilderProvider");
        this.baseNotificationBuilderProvider = baseNotificationBuilderProvider;
    }

    @Override // com.expedia.bookings.marketing.salesforce.notificationStrategies.NotificationStrategy
    public boolean canHandle(@NotNull NotificationMessage notificationMessage) {
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        return true;
    }

    @Override // com.expedia.bookings.marketing.salesforce.notificationStrategies.NotificationStrategy
    @NotNull
    public C3743m.e getNotificationBuilder(@NotNull Context context, @NotNull NotificationMessage notificationMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        return BaseNotificationBuilderProvider.getNotificationBuilder$default(this.baseNotificationBuilderProvider, context, notificationMessage, false, 4, null);
    }
}
