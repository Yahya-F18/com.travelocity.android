package com.expedia.bookings.utils;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.notifications.NotificationType;
import java.util.Locale;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationTrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J*\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/utils/NotificationTrackingUtils;", "", "<init>", "()V", "NOTIFICATION_ACTIVITY_START", "", "NOTIFICATION_CAR_DROP_OFF", "NOTIFICATION_CAR_PICK_UP", "NOTIFICATION_FLIGHT_CHECK_IN", "NOTIFICATION_HOTEL_CHECK_IN", "NOTIFICATION_HOTEL_CHECK_OUT", "NOTIFICATION_HOTEL_GET_READY", "setItinNotificationLink", "notificationType", "Lcom/expedia/bookings/itin/notifications/NotificationType;", "templateName", "getMarketLinkForOmnitureTracking", "nullableMarketingCode", "nullableMarketingOLAcidFromUri", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "countryCode", "getDefaultOLAcid", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NotificationTrackingUtils {
    public static final int $stable = 0;

    @NotNull
    public static final NotificationTrackingUtils INSTANCE = new NotificationTrackingUtils();

    @NotNull
    private static final String NOTIFICATION_ACTIVITY_START = "Activity.Start";

    @NotNull
    private static final String NOTIFICATION_CAR_DROP_OFF = "Car.DropOff";

    @NotNull
    private static final String NOTIFICATION_CAR_PICK_UP = "Car.PickUp";

    @NotNull
    private static final String NOTIFICATION_FLIGHT_CHECK_IN = "Flight.CheckIn";

    @NotNull
    private static final String NOTIFICATION_HOTEL_CHECK_IN = "Hotel.CheckIn";

    @NotNull
    private static final String NOTIFICATION_HOTEL_CHECK_OUT = "Hotel.CheckOut";

    @NotNull
    private static final String NOTIFICATION_HOTEL_GET_READY = "Hotel.GetReady";

    /* compiled from: NotificationTrackingUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NotificationType.values().length];
            try {
                iArr[NotificationType.ACTIVITY_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationType.CAR_DROP_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NotificationType.CAR_PICK_UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NotificationType.FLIGHT_CHECK_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NotificationType.HOTEL_CHECK_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NotificationType.HOTEL_CHECK_OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NotificationType.HOTEL_GET_READY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private NotificationTrackingUtils() {
    }

    private final String getDefaultOLAcid(StringSource stringSource, String countryCode) {
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String upperCase = "travelocity".toUpperCase(US);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String string = C37921a.m113653e(stringSource.fetch(C9869R.string.carnival_default_olacid_TEMPLATE)).m113662l("brand", upperCase).m113662l("pos", countryCode).m113657b().toString();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase2 = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    @NotNull
    public final String getMarketLinkForOmnitureTracking(String nullableMarketingCode, String nullableMarketingOLAcidFromUri, @NotNull StringSource stringSource, @NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        if (nullableMarketingCode == null) {
            nullableMarketingCode = "";
        }
        if (nullableMarketingOLAcidFromUri == null) {
            nullableMarketingOLAcidFromUri = "";
        }
        return nullableMarketingCode.length() > 0 ? nullableMarketingCode : nullableMarketingOLAcidFromUri.length() > 0 ? nullableMarketingOLAcidFromUri : getDefaultOLAcid(stringSource, countryCode);
    }

    @NotNull
    public final String setItinNotificationLink(@NotNull NotificationType notificationType, @NotNull String templateName) {
        Intrinsics.checkNotNullParameter(notificationType, "notificationType");
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        if (templateName.length() > 0) {
            return templateName;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[notificationType.ordinal()]) {
            case 1:
                return NOTIFICATION_ACTIVITY_START;
            case 2:
                return NOTIFICATION_CAR_DROP_OFF;
            case 3:
                return NOTIFICATION_CAR_PICK_UP;
            case 4:
                return NOTIFICATION_FLIGHT_CHECK_IN;
            case 5:
                return NOTIFICATION_HOTEL_CHECK_IN;
            case 6:
                return NOTIFICATION_HOTEL_CHECK_OUT;
            case 7:
                return NOTIFICATION_HOTEL_GET_READY;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
