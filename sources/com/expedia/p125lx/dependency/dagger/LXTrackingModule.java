package com.expedia.p125lx.dependency.dagger;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.p125lx.dependency.scope.LXScope;
import com.expedia.p125lx.tracking.LXCalendarTracking;
import com.expedia.p125lx.tracking.LXFilterTracking;
import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import com.expedia.p125lx.tracking.LXInfositeTracking;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.expedia.p125lx.tracking.LXResultsTracking;
import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.expedia.p125lx.tracking.LXSearchTracking;
import com.expedia.p125lx.tracking.LXSearchTrackingSource;
import com.p063eg.clickstream.Tracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXTrackingModule.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/lx/dependency/dagger/LXTrackingModule;", "", "<init>", "()V", "provideLXSearchTracking", "Lcom/expedia/lx/tracking/LXSearchTrackingSource;", "provideLXResultsTracking", "Lcom/expedia/lx/tracking/LXResultsTrackingSource;", "clickstreamTracker", "Lcom/eg/clickstream/Tracker;", "provideLXFilterTracking", "Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "provideLXInfositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "provideLXCalendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/lx/tracking/LXCalendarTracking;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class LXTrackingModule {
    public static final int $stable = 0;

    @NotNull
    public static final LXTrackingModule INSTANCE = new LXTrackingModule();

    private LXTrackingModule() {
    }

    @LXScope
    @NotNull
    public final CalendarTracking provideLXCalendarTracking(@NotNull LXCalendarTracking calendarTracking) {
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        return calendarTracking;
    }

    @LXScope
    @NotNull
    public final LXFilterTrackingSource provideLXFilterTracking() {
        return LXFilterTracking.INSTANCE;
    }

    @LXScope
    @NotNull
    public final LXInfositeTrackingSource provideLXInfositeTracking() {
        return LXInfositeTracking.INSTANCE;
    }

    @LXScope
    @NotNull
    public final LXResultsTrackingSource provideLXResultsTracking(@NotNull Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        return new LXResultsTracking(clickstreamTracker);
    }

    @LXScope
    @NotNull
    public final LXSearchTrackingSource provideLXSearchTracking() {
        return LXSearchTracking.INSTANCE;
    }
}
