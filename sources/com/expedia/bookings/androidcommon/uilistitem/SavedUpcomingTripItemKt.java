package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import eb2.AbstractC24458p;
import java.util.List;
import kb2.TripsHomeCardVM;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideAnalytics;

/* compiled from: SavedUpcomingTripItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lkb2/v0;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getSDUIAnalytics", "(Lkb2/v0;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SavedUpcomingTripItemKt {
    @NotNull
    public static final SDUIAnalytics getSDUIAnalytics(@NotNull TripsHomeCardVM c39119v0) {
        String linkName;
        ClientSideAnalytics analytics;
        String referrerID;
        ClientSideAnalytics analytics2;
        Intrinsics.checkNotNullParameter(c39119v0, "<this>");
        AbstractC24458p.LinkAction linkActionM116875b = c39119v0.getCardClickAction();
        if (linkActionM116875b == null || (analytics2 = linkActionM116875b.getAnalytics()) == null || (linkName = analytics2.getLinkName()) == null) {
            linkName = "";
        }
        AbstractC24458p.LinkAction linkActionM116875b2 = c39119v0.getCardClickAction();
        return new SDUIAnalytics(linkName, (linkActionM116875b2 == null || (analytics = linkActionM116875b2.getAnalytics()) == null || (referrerID = analytics.getReferrerID()) == null) ? "" : referrerID, (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null);
    }
}
