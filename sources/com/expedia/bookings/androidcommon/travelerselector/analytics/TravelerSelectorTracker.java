package com.expedia.bookings.androidcommon.travelerselector.analytics;

import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.utils.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorTracker.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/analytics/TravelerSelectorTracker;", "Ljava/io/Serializable;", "trackTravelerAdded", "", Constants.HOTEL_FILTER_TRAVELER_TYPE, "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", "trackTravelerRemoved", "travelerSelectorDisplayed", "trackTravelerSelectorDoneClicked", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TravelerSelectorTracker extends Serializable {
    void trackTravelerAdded(@NotNull TravelerType travelerType);

    void trackTravelerRemoved(@NotNull TravelerType travelerType);

    void trackTravelerSelectorDoneClicked();

    void travelerSelectorDisplayed();
}
