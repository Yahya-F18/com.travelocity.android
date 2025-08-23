package com.expedia.hotels.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelErrorTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/hotels/tracking/HotelErrorTrackingImpl;", "Lcom/expedia/hotels/tracking/HotelErrorTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackHotelDetailError", "", "errorMessage", "", "trackHotelsNoResult", "trackHotelsNoPinnedResult", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelErrorTrackingImpl extends OmnitureTracking implements HotelErrorTracking {
    public static final int $stable = 0;

    @Override // com.expedia.hotels.tracking.HotelErrorTracking
    public void trackHotelDetailError(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Log.m40552d("OmnitureTracking", "Tracking \"" + HotelErrorTrackingConstantsKt.HOTELSV2_DETAILS_ERROR + "\" error");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(HotelErrorTrackingConstantsKt.HOTELSV2_DETAILS_ERROR);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "D=c2");
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, HotelErrorTrackingConstantsKt.HOTELV2_LOB);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(36, errorMessage);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    @Override // com.expedia.hotels.tracking.HotelErrorTracking
    public void trackHotelsNoPinnedResult(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Log.m40552d("OmnitureTracking", "Tracking \"App.Hotels.Search.SelectedHotelNotFound\" pageLoad...");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(HotelErrorTrackingConstantsKt.HOTELSV2_NO_PINNED_RESULT);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "D=c2");
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, HotelErrorTrackingConstantsKt.HOTELV2_LOB);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(36, errorMessage);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    @Override // com.expedia.hotels.tracking.HotelErrorTracking
    public void trackHotelsNoResult(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Log.m40552d("OmnitureTracking", "Tracking \"App.Hotels.Search.NoResults\" pageLoad...");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase(HotelErrorTrackingConstantsKt.HOTELSV2_NO_RESULT);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "D=c2");
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, HotelErrorTrackingConstantsKt.HOTELV2_LOB);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(36, errorMessage);
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }
}
