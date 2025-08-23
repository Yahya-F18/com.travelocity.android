package com.expedia.legacy.utils;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.FetchCalendarRulesParameters;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.packages.C16389R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageCalendarRulesProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/legacy/utils/PackageCalendarRulesProvider;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRulesProvider;", "resourceSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/features/FeatureSource;)V", "getResourceSource", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "getRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "fetchCalendarRulesParameters", "Lcom/expedia/bookings/androidcommon/calendar/FetchCalendarRulesParameters;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageCalendarRulesProvider implements CalendarRulesProvider {
    public static final int $stable = 8;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final IFetchResources resourceSource;

    public PackageCalendarRulesProvider(@NotNull IFetchResources resourceSource, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.resourceSource = resourceSource;
        this.featureSource = featureSource;
    }

    @NotNull
    public final FeatureSource getFeatureSource() {
        return this.featureSource;
    }

    @NotNull
    public final IFetchResources getResourceSource() {
        return this.resourceSource;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider
    @NotNull
    public CalendarRules getRules(FetchCalendarRulesParameters fetchCalendarRulesParameters) {
        return new CalendarRules(this.resourceSource.mo279873int(C16389R.integer.calendar_max_duration_package_28_days), this.resourceSource.mo279873int(C16389R.integer.calendar_max_range_package), false, false, false, null, 32, null);
    }
}
