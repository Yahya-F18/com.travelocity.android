package com.expedia.bookings.marketing.salesforce;

import android.content.Context;
import androidx.core.app.C3743m;
import com.expedia.bookings.marketing.salesforce.notificationStrategies.DefaultNotificationStrategy;
import com.expedia.bookings.marketing.salesforce.notificationStrategies.NotificationStrategy;
import com.expedia.bookings.marketing.salesforce.notificationStrategies.PriceAlertsNotificationStrategy;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationBuilderProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/NotificationBuilderProvider;", "", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/DefaultNotificationStrategy;", "defaultNotificationStrategy", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy;", "priceAlertsNotificationStrategy", "<init>", "(Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/DefaultNotificationStrategy;Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy;)V", "Landroid/content/Context;", "context", "Lcom/salesforce/marketingcloud/notifications/NotificationMessage;", "notificationMessage", "Landroidx/core/app/m$e;", "getNotificationBuilder", "(Landroid/content/Context;Lcom/salesforce/marketingcloud/notifications/NotificationMessage;)Landroidx/core/app/m$e;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/DefaultNotificationStrategy;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/PriceAlertsNotificationStrategy;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationBuilderProvider {
    public static final int $stable = 8;

    @NotNull
    private final DefaultNotificationStrategy defaultNotificationStrategy;

    @NotNull
    private final PriceAlertsNotificationStrategy priceAlertsNotificationStrategy;

    public NotificationBuilderProvider(@NotNull DefaultNotificationStrategy defaultNotificationStrategy, @NotNull PriceAlertsNotificationStrategy priceAlertsNotificationStrategy) {
        Intrinsics.checkNotNullParameter(defaultNotificationStrategy, "defaultNotificationStrategy");
        Intrinsics.checkNotNullParameter(priceAlertsNotificationStrategy, "priceAlertsNotificationStrategy");
        this.defaultNotificationStrategy = defaultNotificationStrategy;
        this.priceAlertsNotificationStrategy = priceAlertsNotificationStrategy;
    }

    @NotNull
    public final C3743m.e getNotificationBuilder(@NotNull Context context, @NotNull NotificationMessage notificationMessage) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        Iterator it = C41062e.m123518e(this.priceAlertsNotificationStrategy).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((PriceAlertsNotificationStrategy) next).canHandle(notificationMessage)) {
                break;
            }
        }
        NotificationStrategy notificationStrategy = (PriceAlertsNotificationStrategy) next;
        if (notificationStrategy == null) {
            notificationStrategy = this.defaultNotificationStrategy;
        }
        return notificationStrategy.getNotificationBuilder(context, notificationMessage);
    }
}
