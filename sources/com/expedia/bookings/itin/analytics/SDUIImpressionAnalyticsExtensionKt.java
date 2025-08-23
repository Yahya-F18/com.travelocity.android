package com.expedia.bookings.itin.analytics;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.jt0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIImpressionAnalyticsExtension.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, m122960d2 = {"getEvent", "", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getPageName", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIImpressionAnalyticsExtensionKt {
    public static final String getEvent(@NotNull SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(sDUIImpressionAnalytics, "<this>");
        String name = sDUIImpressionAnalytics.getName();
        if (Intrinsics.m123810e(name, jt0.f193893p.getRawValue())) {
            return "event252";
        }
        if (Intrinsics.m123810e(name, jt0.f193894q.getRawValue())) {
            return "event256";
        }
        if (Intrinsics.m123810e(name, jt0.f193896s.getRawValue())) {
            return "event257";
        }
        if (Intrinsics.m123810e(name, jt0.f193897t.getRawValue())) {
            return "event250";
        }
        if (Intrinsics.m123810e(name, jt0.f193898u.getRawValue())) {
            return "event253";
        }
        if (Intrinsics.m123810e(name, jt0.f193900v.getRawValue())) {
            return "event255";
        }
        if (Intrinsics.m123810e(name, jt0.f193902w.getRawValue())) {
            return "event254";
        }
        if (Intrinsics.m123810e(name, jt0.f193864N0.getRawValue())) {
            return "event550";
        }
        if (Intrinsics.m123810e(name, jt0.f193856J0.getRawValue())) {
            return TripPlanningFoldersTracking.TRAVEL_GUIDE;
        }
        if (Intrinsics.m123810e(name, jt0.f193850G0.getRawValue())) {
            return "event572";
        }
        if (Intrinsics.m123810e(name, jt0.f193907y0.getRawValue())) {
            return "event573";
        }
        return null;
    }

    @NotNull
    public static final String getPageName(@NotNull SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(sDUIImpressionAnalytics, "<this>");
        String name = sDUIImpressionAnalytics.getName();
        return (Intrinsics.m123810e(name, jt0.f193893p.getRawValue()) || Intrinsics.m123810e(name, jt0.f193894q.getRawValue()) || Intrinsics.m123810e(name, jt0.f193896s.getRawValue()) || Intrinsics.m123810e(name, jt0.f193897t.getRawValue()) || Intrinsics.m123810e(name, jt0.f193898u.getRawValue()) || Intrinsics.m123810e(name, jt0.f193900v.getRawValue()) || Intrinsics.m123810e(name, jt0.f193902w.getRawValue()) || Intrinsics.m123810e(name, jt0.f193864N0.getRawValue()) || Intrinsics.m123810e(name, jt0.f193856J0.getRawValue())) ? "App.Trips.Impression" : (Intrinsics.m123810e(name, jt0.f193850G0.getRawValue()) || Intrinsics.m123810e(name, jt0.f193907y0.getRawValue())) ? "App.LaunchScreen" : "";
    }
}
