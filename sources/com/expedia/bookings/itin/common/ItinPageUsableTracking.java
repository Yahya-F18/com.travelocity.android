package com.expedia.bookings.itin.common;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import kotlin.Metadata;

/* compiled from: ItinPageUsableTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\r\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ItinPageUsableTracking;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "<init>", "()V", "markSuccessfulStartTime", "", "time", "", "markTripResultsUsable", "getLoadTimeInLongMillis", "()Ljava/lang/Long;", "hasStartTime", "", "resetStartTime", "resetEndTime", "hasEndTime", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinPageUsableTracking extends PageUsableData {
    public static final int $stable = 0;

    public final Long getLoadTimeInLongMillis() {
        if (hasStartTime() && hasEndTime()) {
            return Long.valueOf(getViewsUsableTimeMillis() - getPageLoadStartedMillis());
        }
        return null;
    }

    public final boolean hasEndTime() {
        return getViewsUsableTimeMillis() != getInvalidTime();
    }

    public final boolean hasStartTime() {
        return getPageLoadStartedMillis() != getInvalidTime();
    }

    public final void markSuccessfulStartTime(long time) {
        markPageLoadStarted(time);
    }

    public final void markTripResultsUsable(long time) {
        markAllViewsLoaded(time);
    }

    public final void resetEndTime() {
        setViewsUsableTimeMillis(getInvalidTime());
    }

    public final void resetStartTime() {
        setPageLoadStartedMillis(getInvalidTime());
    }
}
