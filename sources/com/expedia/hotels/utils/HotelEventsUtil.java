package com.expedia.hotels.utils;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelEventsUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0002\b\u0013J+\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelEventsUtil;", "", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "<init>", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "logAnalyticsEvent", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "pairList", "", "Lkotlin/Pair;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/hotels/utils/HotelAnalyticsEvent;", "logAnalyticsEvent$hotels_release", "getSDUIEventType", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", "getSDUIEventType$hotels_release", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelEventsUtil {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    /* compiled from: HotelEventsUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HotelAnalyticsEvent.values().length];
            try {
                iArr[HotelAnalyticsEvent.LIST_IMPRESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HotelAnalyticsEvent.GALLERY_LIST_IMPRESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HotelAnalyticsEvent.CAROUSEL_SWIPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HotelAnalyticsEvent.THUMBNAIL_CLICK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HotelAnalyticsEvent.GALLERY_FILTER_CLICK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HotelAnalyticsEvent.GALLERY_LIST_TYPE_CHANGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HotelAnalyticsEvent.CHEVRON_ICON_CLICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[HotelAnalyticsEvent.THUMBNAIL_CARD_CLICK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[HotelAnalyticsEvent.UNKNOWN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HotelEventsUtil(@NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.analyticsLogger = analyticsLogger;
    }

    public static /* synthetic */ void logAnalyticsEvent$hotels_release$default(HotelEventsUtil hotelEventsUtil, String str, String str2, List list, HotelAnalyticsEvent hotelAnalyticsEvent, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            hotelAnalyticsEvent = HotelAnalyticsEvent.THUMBNAIL_CLICK;
        }
        hotelEventsUtil.logAnalyticsEvent$hotels_release(str, str2, list, hotelAnalyticsEvent);
    }

    @NotNull
    public final SDUIEventType getSDUIEventType$hotels_release(@NotNull HotelAnalyticsEvent eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        switch (WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()]) {
            case 1:
            case 2:
                return SDUIEventType.IMPRESSION;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return SDUIEventType.CLICK;
            case 9:
                return SDUIEventType.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void logAnalyticsEvent$hotels_release(String linkName, String referrerId, @NotNull List<Pair<String, String>> pairList, @NotNull HotelAnalyticsEvent eventType) {
        Intrinsics.checkNotNullParameter(pairList, "pairList");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (linkName == null || referrerId == null) {
            return;
        }
        AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, new SDUIAnalytics(linkName, referrerId, getSDUIEventType$hotels_release(eventType), (String) null, pairList, (SDUIClickstreamAnalytics) null, 40, (DefaultConstructorMarker) null), null, 2, null);
    }

    public static /* synthetic */ void logAnalyticsEvent$hotels_release$default(HotelEventsUtil hotelEventsUtil, String str, String str2, SDUIEventType sDUIEventType, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            sDUIEventType = SDUIEventType.IMPRESSION;
        }
        hotelEventsUtil.logAnalyticsEvent$hotels_release(str, str2, sDUIEventType);
    }

    public final void logAnalyticsEvent$hotels_release(String linkName, String referrerId, @NotNull SDUIEventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (linkName == null || referrerId == null) {
            return;
        }
        AnalyticsLogger.DefaultImpls.logEvent$default(this.analyticsLogger, new SDUIAnalytics(linkName, referrerId, eventType, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null), null, 2, null);
    }
}
