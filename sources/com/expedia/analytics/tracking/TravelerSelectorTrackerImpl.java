package com.expedia.analytics.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorTrackerImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/tracking/TravelerSelectorTrackerImpl;", "Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "rfrrId", "", "getRfrrId", "()Ljava/lang/String;", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "travelerSelectorDisplayed", "", "trackTravelerAdded", Constants.HOTEL_FILTER_TRAVELER_TYPE, "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", "trackTravelerRemoved", "trackTravelerSelectorDoneClicked", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class TravelerSelectorTrackerImpl extends OmnitureTracking implements TravelerSelectorTracker {

    @NotNull
    private final String linkName = "Traveler Selector Update";

    @NotNull
    public abstract String getRfrrId();

    @Override // com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker
    public void trackTravelerAdded(@NotNull TravelerType travelerType) {
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".Traveler.Add." + travelerType.getRawValue()), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker
    public void trackTravelerRemoved(@NotNull TravelerType travelerType) {
        Intrinsics.checkNotNullParameter(travelerType, "travelerType");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".Traveler.Remove." + travelerType.getRawValue()), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker
    public void trackTravelerSelectorDoneClicked() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".Traveler.Done"), this.linkName, null, false, null, 14, null);
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.analytics.TravelerSelectorTracker
    public void travelerSelectorDisplayed() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(getRfrrId() + ".Traveler.Selector"), this.linkName, null, false, null, 14, null);
    }
}
