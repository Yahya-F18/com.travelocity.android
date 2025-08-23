package com.expedia.bookings.androidcommon.trips;

import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsClickStreamTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/trips/TripsClickStreamTracking;", "", "trackTripsRecommendationModulePresented", "", "clickStream", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "trackTripsRecommendationModuleSelected", "trackTripsCheckinCheckOutInstructionsSelected", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsClickStreamTracking {
    void trackTripsCheckinCheckOutInstructionsSelected(@NotNull SDUIClickstreamAnalytics clickStream);

    void trackTripsRecommendationModulePresented(@NotNull SDUIClickstreamAnalytics clickStream);

    void trackTripsRecommendationModuleSelected(@NotNull SDUIClickstreamAnalytics clickStream);
}
