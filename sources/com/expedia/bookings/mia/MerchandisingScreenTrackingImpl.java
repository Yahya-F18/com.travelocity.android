package com.expedia.bookings.mia;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingScreenTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J4\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingScreenTrackingImpl;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "<init>", "()V", "trackTermsLinkClick", "", "listingType", "", CarSearchUrlQueryParams.PARAM_MICID, "trackListingPageLoad", "trackListingClick", "oneBasedPosition", "", "rfrrId", CarConstants.KEY_LINE_OF_BUSINESS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingScreenTrackingImpl extends OmnitureTracking implements MerchandisingScreenTracking {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.mia.MerchandisingScreenTracking
    public void trackListingClick(int oneBasedPosition, String rfrrId, String lineOfBusiness, @NotNull String listingType, @NotNull String mcicid) {
        String str;
        Intrinsics.checkNotNullParameter(listingType, "listingType");
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        if (lineOfBusiness == null) {
            str = "App.Merch." + listingType + "List." + mcicid + TypeaheadConstants.DOT_VALUE + oneBasedPosition;
        } else {
            str = "App.Merch." + listingType + "List." + lineOfBusiness + TypeaheadConstants.DOT_VALUE + mcicid + TypeaheadConstants.DOT_VALUE + oneBasedPosition;
        }
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(str), "Merch " + listingType + " Listing", null, false, null, 14, null);
        if (rfrrId != null) {
            AppAnalytics freshTrackingObject = OmnitureTracking.getFreshTrackingObject();
            freshTrackingObject.appendEvents("event227");
            freshTrackingObject.setProp(16, rfrrId);
            freshTrackingObject.setEvar(28, rfrrId);
            freshTrackingObject.setEvar(12, rfrrId);
            freshTrackingObject.track();
        }
    }

    @Override // com.expedia.bookings.mia.MerchandisingScreenTracking
    public void trackListingPageLoad(@NotNull String listingType, @NotNull String mcicid) {
        Intrinsics.checkNotNullParameter(listingType, "listingType");
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        AppAnalytics appAnalyticsCreateTrackPageLoadEventBase = OmnitureTracking.createTrackPageLoadEventBase("App.Merch." + listingType + "List." + mcicid);
        appAnalyticsCreateTrackPageLoadEventBase.setProp(2, "Merch");
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(2, "D=c2");
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(12, "App.Merch." + listingType + "List." + mcicid);
        appAnalyticsCreateTrackPageLoadEventBase.setEvar(18, "D=pageName");
        appAnalyticsCreateTrackPageLoadEventBase.track();
    }

    @Override // com.expedia.bookings.mia.MerchandisingScreenTracking
    public void trackTermsLinkClick(@NotNull String listingType, @NotNull String mcicid) {
        Intrinsics.checkNotNullParameter(listingType, "listingType");
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent("App.Merch." + listingType + "List." + mcicid + ".TC");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Merch ");
        sb4.append(listingType);
        sb4.append(" Listing");
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, sb4.toString(), null, false, null, 14, null);
    }
}
