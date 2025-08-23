package com.expedia.bookings.notification;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.notifications.NotificationType;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierImpl;
import com.expedia.bookings.notification.Notification;
import com.expedia.bookings.utils.DateTimeSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.MutableDateTime;

/* compiled from: LxNotificationGenerator.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/notification/LxNotificationGenerator;", "Lcom/expedia/bookings/notification/LOBNotificationGenerator;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "notificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "deeplinkGenerator", "Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;", "notificationBuilder", "Lcom/expedia/bookings/notification/NotificationBuilder;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/notification/INotificationManager;Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;Lcom/expedia/bookings/notification/NotificationBuilder;Lcom/expedia/bookings/utils/DateTimeSource;)V", "generateNotifications", "", "Lcom/expedia/bookings/notification/Notification;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "createNotification", "Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "deepLink", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LxNotificationGenerator implements LOBNotificationGenerator {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final TripsDeepLinkGenerator deeplinkGenerator;

    @NotNull
    private final NotificationBuilder notificationBuilder;

    @NotNull
    private final INotificationManager notificationManager;

    @NotNull
    private final StringSource stringProvider;

    public LxNotificationGenerator(@NotNull StringSource stringProvider, @NotNull INotificationManager notificationManager, @NotNull TripsDeepLinkGenerator deeplinkGenerator, @NotNull NotificationBuilder notificationBuilder, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(deeplinkGenerator, "deeplinkGenerator");
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.stringProvider = stringProvider;
        this.notificationManager = notificationManager;
        this.deeplinkGenerator = deeplinkGenerator;
        this.notificationBuilder = notificationBuilder;
        this.dateTimeSource = dateTimeSource;
    }

    private final Notification createNotification(ItinLx itin, String deepLink) {
        String activityTitle = itin.getActivityTitle();
        String uniqueID = itin.getUniqueID();
        ItinTime startTime = itin.getStartTime();
        DateTime dateTime = startTime != null ? startTime.getDateTime() : null;
        if (activityTitle != null && dateTime != null && uniqueID != null) {
            MutableDateTime mutableDateTime = dateTime.toMutableDateTime();
            mutableDateTime.setRounding(mutableDateTime.getChronology().minuteOfHour());
            mutableDateTime.addDays(-1);
            mutableDateTime.setHourOfDay(12);
            long millis = mutableDateTime.getMillis();
            mutableDateTime.setHourOfDay(23);
            mutableDateTime.setMinuteOfHour(59);
            long millis2 = mutableDateTime.getMillis();
            String str = uniqueID + "_lx_start";
            if (!this.notificationManager.wasFired(str) && !this.dateTimeSource.isInThePast(dateTime)) {
                Notification notificationBuild = this.notificationBuilder.build(str, uniqueID, millis);
                notificationBuild.setNotificationType(NotificationType.ACTIVITY_START);
                notificationBuild.setExpirationTimeMillis(millis2);
                notificationBuild.setProductId(uniqueID);
                notificationBuild.setImageType(Notification.ImageType.NONE);
                notificationBuild.setFlags(49L);
                notificationBuild.setDeepLink(deepLink);
                String strFetch = this.stringProvider.fetch(C9869R.string.Activity_starting_soon);
                notificationBuild.setTicker(strFetch);
                notificationBuild.setTitle(strFetch);
                notificationBuild.setBody(this.stringProvider.fetchWithPhrase(C9869R.string.Your_X_ticket_can_be_redeemed_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("activitytitle", activityTitle))));
                return notificationBuild;
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.notification.LOBNotificationGenerator
    @NotNull
    public List<Notification> generateNotifications(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        ArrayList arrayList = new ArrayList();
        String tripId = itin.getTripId();
        if (tripId != null) {
            List<ItinLx> allActivities = itin.getAllActivities();
            ArrayList<ItinLx> arrayList2 = new ArrayList();
            for (Object obj : allActivities) {
                if (((ItinLx) obj).getBookingStatus() == BookingStatus.BOOKED) {
                    arrayList2.add(obj);
                }
            }
            for (ItinLx itinLx : arrayList2) {
                String tripNumber = itin.getTripNumber();
                if (tripNumber != null) {
                    Notification notificationCreateNotification = createNotification(itinLx, this.deeplinkGenerator.generateForDetails(new ItinIdentifierImpl(tripId, itinLx.getUniqueID(), null), tripNumber));
                    if (notificationCreateNotification != null) {
                        arrayList.add(notificationCreateNotification);
                    }
                }
            }
        }
        return arrayList;
    }
}
