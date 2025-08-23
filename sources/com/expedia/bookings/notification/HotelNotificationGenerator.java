package com.expedia.bookings.notification;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.notifications.NotificationType;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.TimePolicy;
import com.expedia.bookings.itin.tripstore.data.Traveler;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierImpl;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateTimeSource;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.MutableDateTime;
import org.joda.time.Period;

/* compiled from: HotelNotificationGenerator.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u00018BS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$H\u0016J\"\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*H\u0002J*\u0010+\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0002J\"\u0010-\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020*H\u0002J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020*H\u0002J \u00103\u001a\u0002012\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020*H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/notification/HotelNotificationGenerator;", "Lcom/expedia/bookings/notification/LOBNotificationGenerator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "notificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "timeUtils", "Lcom/expedia/bookings/notification/NotificationTimeUtils;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "deeplinkGenerator", "Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;", "notificationBuilder", "Lcom/expedia/bookings/notification/NotificationBuilder;", C20312i.a.f69502e, "", "logger", "Lcom/expedia/bookings/services/NonFatalLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/notification/INotificationManager;Lcom/expedia/bookings/notification/NotificationTimeUtils;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;Lcom/expedia/bookings/notification/NotificationBuilder;Ljava/lang/String;Lcom/expedia/bookings/services/NonFatalLogger;)V", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getStringProvider", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getNotificationManager", "()Lcom/expedia/bookings/notification/INotificationManager;", "getTimeUtils", "()Lcom/expedia/bookings/notification/NotificationTimeUtils;", "getDateTimeSource", "()Lcom/expedia/bookings/utils/DateTimeSource;", "generateNotifications", "", "Lcom/expedia/bookings/notification/Notification;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "generateCheckinNotification", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "deepLink", "checkinDate", "Lorg/joda/time/DateTime;", "generateCheckoutNotification", "checkoutDate", "generateGetReadyNotification", "roundTime", "time", "isLastDay", "", "date", "isDurationLongerThanDays", "days", "", "startDate", "endDate", "CheckInPolicyNotFoundException", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelNotificationGenerator implements LOBNotificationGenerator {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final TripsDeepLinkGenerator deeplinkGenerator;

    @NotNull
    private final NonFatalLogger logger;

    @NotNull
    private final String mediaUrl;

    @NotNull
    private final NotificationBuilder notificationBuilder;

    @NotNull
    private final INotificationManager notificationManager;

    @NotNull
    private final StringSource stringProvider;

    @NotNull
    private final NotificationTimeUtils timeUtils;

    /* compiled from: HotelNotificationGenerator.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/notification/HotelNotificationGenerator$CheckInPolicyNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "uniqueId", "", "<init>", "(Ljava/lang/String;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckInPolicyNotFoundException extends Exception {
        public CheckInPolicyNotFoundException(String str) {
            super("checkInStartTimePolicy Not Found Exception. uniqueId: " + str);
        }
    }

    public HotelNotificationGenerator(@NotNull ABTestEvaluator abTestEvaluator, @NotNull StringSource stringProvider, @NotNull INotificationManager notificationManager, @NotNull NotificationTimeUtils timeUtils, @NotNull DateTimeSource dateTimeSource, @NotNull TripsDeepLinkGenerator deeplinkGenerator, @NotNull NotificationBuilder notificationBuilder, @NotNull String mediaUrl, @NotNull NonFatalLogger logger) {
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(timeUtils, "timeUtils");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(deeplinkGenerator, "deeplinkGenerator");
        Intrinsics.checkNotNullParameter(notificationBuilder, "notificationBuilder");
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.abTestEvaluator = abTestEvaluator;
        this.stringProvider = stringProvider;
        this.notificationManager = notificationManager;
        this.timeUtils = timeUtils;
        this.dateTimeSource = dateTimeSource;
        this.deeplinkGenerator = deeplinkGenerator;
        this.notificationBuilder = notificationBuilder;
        this.mediaUrl = mediaUrl;
        this.logger = logger;
    }

    private final Notification generateCheckinNotification(ItinHotel hotel, String deepLink, DateTime checkinDate) {
        TimePolicy checkInStartTimePolicy;
        String uniqueID = hotel.getUniqueID();
        HotelPropertyInfo hotelPropertyInfo = hotel.getHotelPropertyInfo();
        String name = hotelPropertyInfo != null ? hotelPropertyInfo.getName() : null;
        String value = (hotelPropertyInfo == null || (checkInStartTimePolicy = hotelPropertyInfo.getCheckInStartTimePolicy()) == null) ? null : checkInStartTimePolicy.getValue();
        if (value == null) {
            this.logger.logException(new CheckInPolicyNotFoundException(uniqueID));
            value = this.timeUtils.getTwelveHourFormatWithLeastAmountOfDigits(checkinDate);
        }
        if (uniqueID != null && name != null) {
            String str = uniqueID + "_checkin";
            boolean zIsInThePast = this.dateTimeSource.isInThePast(checkinDate);
            if (!this.notificationManager.wasFired(str) && !zIsInThePast) {
                DateTime dateTimeRoundTime = roundTime(checkinDate);
                MutableDateTime mutableDateTime = dateTimeRoundTime.toMutableDateTime();
                mutableDateTime.addDays(-1);
                long millis = mutableDateTime.getMillis();
                MutableDateTime mutableDateTime2 = dateTimeRoundTime.toMutableDateTime();
                mutableDateTime2.setHourOfDay(23);
                mutableDateTime2.setMinuteOfHour(59);
                long millis2 = mutableDateTime2.getMillis();
                Notification notificationBuild = this.notificationBuilder.build(str, uniqueID, millis);
                notificationBuild.setNotificationType(NotificationType.HOTEL_CHECK_IN);
                notificationBuild.setExpirationTimeMillis(millis2);
                notificationBuild.setFlags(21L);
                notificationBuild.setIconResId(C9869R.drawable.ic_stat_hotel);
                notificationBuild.setDeepLink(deepLink);
                String strFetch = this.stringProvider.fetch(C9869R.string.check_in_notification_title);
                notificationBuild.setTicker(strFetch);
                notificationBuild.setTitle(strFetch);
                notificationBuild.setBody(this.stringProvider.fetchWithPhrase(C9869R.string.check_in_notification_body_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(Constants.PRODUCT_HOTEL, name), TuplesKt.m122991a("checkin", value))));
                String photoThumbnailURL = hotelPropertyInfo.getPhotoThumbnailURL();
                if (photoThumbnailURL != null && photoThumbnailURL.length() != 0) {
                    notificationBuild.setImageUrls(C41062e.m123518e(this.mediaUrl + photoThumbnailURL));
                }
                return notificationBuild;
            }
        }
        return null;
    }

    private final Notification generateCheckoutNotification(ItinHotel hotel, String deepLink, DateTime checkinDate, DateTime checkoutDate) {
        String strFetchWithPhrase;
        String strFetchWithPhrase2;
        TimePolicy checkOutTimePolicy;
        String value;
        String uniqueID = hotel.getUniqueID();
        String str = uniqueID + "_checkout";
        HotelPropertyInfo hotelPropertyInfo = hotel.getHotelPropertyInfo();
        String name = hotelPropertyInfo != null ? hotelPropertyInfo.getName() : null;
        String twelveHourFormatWithLeastAmountOfDigits = this.timeUtils.getTwelveHourFormatWithLeastAmountOfDigits(checkoutDate);
        if (hotelPropertyInfo != null && (checkOutTimePolicy = hotelPropertyInfo.getCheckOutTimePolicy()) != null && (value = checkOutTimePolicy.getValue()) != null) {
            twelveHourFormatWithLeastAmountOfDigits = value;
        }
        if (uniqueID != null && hotelPropertyInfo != null && name != null) {
            boolean zIsInThePast = this.dateTimeSource.isInThePast(checkoutDate);
            if (!this.notificationManager.wasFired(str) && !zIsInThePast) {
                DateTime dateTimeRoundTime = roundTime(checkoutDate);
                MutableDateTime mutableDateTime = dateTimeRoundTime.toMutableDateTime();
                if (isDurationLongerThanDays(2, checkinDate, checkoutDate)) {
                    mutableDateTime.addDays(-1);
                } else {
                    mutableDateTime.addHours(-12);
                }
                long millis = mutableDateTime.getMillis();
                MutableDateTime mutableDateTime2 = dateTimeRoundTime.toMutableDateTime();
                mutableDateTime2.setHourOfDay(23);
                mutableDateTime2.setMinuteOfHour(59);
                long millis2 = mutableDateTime2.getMillis();
                Notification notificationBuild = this.notificationBuilder.build(str, uniqueID, millis);
                notificationBuild.setNotificationType(NotificationType.HOTEL_CHECK_OUT);
                notificationBuild.setExpirationTimeMillis(millis2);
                notificationBuild.setFlags(21L);
                notificationBuild.setIconResId(C9869R.drawable.ic_stat_hotel);
                notificationBuild.setDeepLink(deepLink);
                if (isLastDay(checkoutDate)) {
                    strFetchWithPhrase = this.stringProvider.fetchWithPhrase(C9869R.string.check_out_notification_title_day_of_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("checkout", twelveHourFormatWithLeastAmountOfDigits)));
                    strFetchWithPhrase2 = this.stringProvider.fetchWithPhrase(C9869R.string.check_out_notification_body_day_of_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(Constants.PRODUCT_HOTEL, name), TuplesKt.m122991a("checkout", twelveHourFormatWithLeastAmountOfDigits)));
                } else {
                    strFetchWithPhrase = this.stringProvider.fetchWithPhrase(C9869R.string.check_out_notification_title_day_before_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("checkout", twelveHourFormatWithLeastAmountOfDigits)));
                    strFetchWithPhrase2 = this.stringProvider.fetchWithPhrase(C9869R.string.check_out_notification_body_day_before_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(Constants.PRODUCT_HOTEL, name), TuplesKt.m122991a("checkout", twelveHourFormatWithLeastAmountOfDigits)));
                }
                notificationBuild.setTicker(strFetchWithPhrase);
                notificationBuild.setTitle(strFetchWithPhrase);
                notificationBuild.setBody(strFetchWithPhrase2);
                String photoThumbnailURL = hotelPropertyInfo.getPhotoThumbnailURL();
                if (photoThumbnailURL != null && photoThumbnailURL.length() != 0) {
                    notificationBuild.setImageUrls(C41062e.m123518e(this.mediaUrl + photoThumbnailURL));
                }
                return notificationBuild;
            }
        }
        return null;
    }

    private final Notification generateGetReadyNotification(ItinHotel hotel, String deepLink, DateTime checkinDate) {
        TimePolicy checkInStartTimePolicy;
        String uniqueID = hotel.getUniqueID();
        String str = uniqueID + "_getready";
        Traveler primaryTraveler = hotel.getPrimaryTraveler();
        HotelPropertyInfo hotelPropertyInfo = hotel.getHotelPropertyInfo();
        String name = hotelPropertyInfo != null ? hotelPropertyInfo.getName() : null;
        String value = (hotelPropertyInfo == null || (checkInStartTimePolicy = hotelPropertyInfo.getCheckInStartTimePolicy()) == null) ? null : checkInStartTimePolicy.getValue();
        if (value == null) {
            this.logger.logException(new CheckInPolicyNotFoundException(uniqueID));
            value = this.timeUtils.getTwelveHourFormatWithLeastAmountOfDigits(checkinDate);
        }
        if (uniqueID != null && name != null && primaryTraveler != null) {
            boolean zIsInThePast = this.dateTimeSource.isInThePast(checkinDate);
            if (!this.notificationManager.wasFired(str) && !zIsInThePast) {
                DateTime dateTimeRoundTime = roundTime(checkinDate);
                MutableDateTime mutableDateTime = dateTimeRoundTime.toMutableDateTime();
                mutableDateTime.addDays(-3);
                long millis = mutableDateTime.getMillis();
                MutableDateTime mutableDateTime2 = dateTimeRoundTime.toMutableDateTime();
                mutableDateTime2.setHourOfDay(23);
                mutableDateTime2.setMinuteOfHour(59);
                long millis2 = mutableDateTime2.getMillis();
                Notification notificationBuild = this.notificationBuilder.build(str, uniqueID, millis);
                notificationBuild.setNotificationType(NotificationType.HOTEL_GET_READY);
                notificationBuild.setExpirationTimeMillis(millis2);
                notificationBuild.setFlags(21L);
                notificationBuild.setIconResId(C9869R.drawable.ic_stat_hotel);
                notificationBuild.setDeepLink(deepLink);
                String strFetch = this.stringProvider.fetch(C9869R.string.get_ready_for_trip);
                notificationBuild.setTicker(strFetch);
                notificationBuild.setTitle(strFetch);
                notificationBuild.setBody(this.stringProvider.fetchWithPhrase(C9869R.string.get_ready_for_trip_body_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("firstname", primaryTraveler.getFirstName()), TuplesKt.m122991a(Constants.PRODUCT_HOTEL, name), TuplesKt.m122991a("startday", value))));
                String photoThumbnailURL = hotelPropertyInfo.getPhotoThumbnailURL();
                if (photoThumbnailURL != null && photoThumbnailURL.length() != 0) {
                    notificationBuild.setImageUrls(C41062e.m123518e(this.mediaUrl + photoThumbnailURL));
                }
                return notificationBuild;
            }
        }
        return null;
    }

    private final boolean isDurationLongerThanDays(int days, DateTime startDate, DateTime endDate) {
        return endDate.withTimeAtStartOfDay().isAfter(startDate.withTimeAtStartOfDay().plusDays(days));
    }

    private final boolean isLastDay(DateTime date) {
        return new Period(date.withTimeAtStartOfDay(), this.dateTimeSource.now().withTimeAtStartOfDay()).getDays() == 0;
    }

    private final DateTime roundTime(DateTime time) {
        MutableDateTime mutableDateTime = time.toMutableDateTime();
        mutableDateTime.setRounding(mutableDateTime.getChronology().minuteOfHour());
        DateTime dateTime = mutableDateTime.toDateTime();
        Intrinsics.checkNotNullExpressionValue(dateTime, "toDateTime(...)");
        return dateTime;
    }

    @Override // com.expedia.bookings.notification.LOBNotificationGenerator
    @NotNull
    public List<Notification> generateNotifications(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        ArrayList arrayList = new ArrayList();
        List<ItinHotel> allHotels = itin.getAllHotels();
        ArrayList<ItinHotel> arrayList2 = new ArrayList();
        for (Object obj : allHotels) {
            if (((ItinHotel) obj).getBookingStatus() == BookingStatus.BOOKED) {
                arrayList2.add(obj);
            }
        }
        for (ItinHotel itinHotel : arrayList2) {
            ItinTime checkInDateTime = itinHotel.getCheckInDateTime();
            DateTime dateTime = checkInDateTime != null ? checkInDateTime.getDateTime() : null;
            ItinTime checkOutDateTime = itinHotel.getCheckOutDateTime();
            DateTime dateTime2 = checkOutDateTime != null ? checkOutDateTime.getDateTime() : null;
            String tripId = itin.getTripId();
            String tripNumber = itin.getTripNumber();
            if (dateTime != null && dateTime2 != null && tripId != null && tripNumber != null) {
                String strGenerateForDetails = this.deeplinkGenerator.generateForDetails(new ItinIdentifierImpl(tripId, itinHotel.getUniqueID(), null), tripNumber);
                Notification notificationGenerateCheckinNotification = generateCheckinNotification(itinHotel, strGenerateForDetails, dateTime);
                if (notificationGenerateCheckinNotification != null) {
                    arrayList.add(notificationGenerateCheckinNotification);
                }
                Notification notificationGenerateCheckoutNotification = generateCheckoutNotification(itinHotel, strGenerateForDetails, dateTime, dateTime2);
                if (notificationGenerateCheckoutNotification != null) {
                    arrayList.add(notificationGenerateCheckoutNotification);
                }
                if (itinHotel.getTravelerCount() > 2 || isDurationLongerThanDays(2, dateTime, dateTime2)) {
                    Notification notificationGenerateGetReadyNotification = generateGetReadyNotification(itinHotel, strGenerateForDetails, dateTime);
                    if (notificationGenerateGetReadyNotification != null) {
                        arrayList.add(notificationGenerateGetReadyNotification);
                    }
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final DateTimeSource getDateTimeSource() {
        return this.dateTimeSource;
    }

    @NotNull
    public final INotificationManager getNotificationManager() {
        return this.notificationManager;
    }

    @NotNull
    public final StringSource getStringProvider() {
        return this.stringProvider;
    }

    @NotNull
    public final NotificationTimeUtils getTimeUtils() {
        return this.timeUtils;
    }
}
