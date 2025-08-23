package com.expedia.bookings.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;

/* compiled from: RecentSearchCardTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0005H\u0004¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/tracking/RecentSearchCardTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "toOneBasedPosition", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class RecentSearchCardTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final int toOneBasedPosition(int i14) {
        return i14 + 1;
    }
}
