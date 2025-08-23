package com.expedia.bookings.launch.coupon;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;

/* compiled from: CouponCardOmnitureTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/coupon/CouponCardOmnitureTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackCouponCardViewClick", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CouponCardOmnitureTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackCouponCardViewClick(String linkName, String referrerId) {
        if (linkName == null || referrerId == null) {
            return;
        }
        OmnitureTracking.createAndTrackLinkEvent(referrerId, linkName);
    }
}
