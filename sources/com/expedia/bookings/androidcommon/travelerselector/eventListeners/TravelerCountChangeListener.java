package com.expedia.bookings.androidcommon.travelerselector.eventListeners;

import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepInputConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerCountChangeListener.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "", "onTravelerCountChanged", "", "config", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepInputConfig;", "travelerInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/StepData;", "isCountIncremented", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TravelerCountChangeListener {
    void onTravelerCountChanged(@NotNull StepInputConfig config, @NotNull StepData travelerInfo, boolean isCountIncremented);
}
