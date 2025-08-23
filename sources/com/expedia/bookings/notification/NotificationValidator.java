package com.expedia.bookings.notification;

import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinProduct;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.itin.utils.navigation.ItinProductFinder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationValidator.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationValidator;", "", "inMemoryItins", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "itinProductFinder", "Lcom/expedia/bookings/itin/utils/navigation/ItinProductFinder;", "notificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;Lcom/expedia/bookings/itin/utils/navigation/ItinProductFinder;Lcom/expedia/bookings/notification/INotificationManager;Lcom/expedia/bookings/features/FeatureSource;)V", "validate", "Lcom/expedia/bookings/notification/Notification;", "notification", "suppressNotifications", "", "getLatest", "isValidTripForScheduledNotification", "id", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NotificationValidator {
    public static final int $stable = 8;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final InMemoryItins inMemoryItins;

    @NotNull
    private final ItinProductFinder itinProductFinder;

    @NotNull
    private final INotificationManager notificationManager;

    public NotificationValidator(@NotNull InMemoryItins inMemoryItins, @NotNull ItinProductFinder itinProductFinder, @NotNull INotificationManager notificationManager, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(itinProductFinder, "itinProductFinder");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.inMemoryItins = inMemoryItins;
        this.itinProductFinder = itinProductFinder;
        this.notificationManager = notificationManager;
        this.featureSource = featureSource;
    }

    private final Notification getLatest(Notification notification) {
        return this.notificationManager.findExisting(notification);
    }

    private final boolean isValidTripForScheduledNotification(String id4) {
        if (id4 != null) {
            List<Itin> upcomingOrCurrentItins = this.inMemoryItins.getUpcomingOrCurrentItins();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = upcomingOrCurrentItins.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, SequencesKt___SequencesKt.m130133m(this.itinProductFinder.getProducts((Itin) it.next())));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                String uniqueID = ((ItinProduct) it4.next()).getUniqueID();
                if (uniqueID != null) {
                    arrayList2.add(uniqueID);
                }
            }
            if (arrayList2.isEmpty()) {
                return false;
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (StringsKt.m130301U(id4, (String) it5.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean suppressNotifications() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getSuppressAllLocalNotificationsAndroid());
    }

    public final Notification validate(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (!suppressNotifications() && isValidTripForScheduledNotification(notification.getUniqueId())) {
            return getLatest(notification);
        }
        this.notificationManager.cancelNotificationIntent(notification);
        this.notificationManager.dismissNotification(notification);
        return null;
    }
}
