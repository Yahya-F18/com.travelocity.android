package com.expedia.bookings.data.travelgraph;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/RecentSearchDetail;", "", "recentSearchInfo", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "properties", "", "<init>", "(Lcom/expedia/bookings/data/travelgraph/SearchInfo;Ljava/util/List;)V", "getRecentSearchInfo", "()Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "getProperties", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RecentSearchDetail {

    @NotNull
    private final List<SearchInfo> properties;

    @NotNull
    private final SearchInfo recentSearchInfo;

    public RecentSearchDetail(@NotNull SearchInfo recentSearchInfo, @NotNull List<SearchInfo> properties) {
        Intrinsics.checkNotNullParameter(recentSearchInfo, "recentSearchInfo");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.recentSearchInfo = recentSearchInfo;
        this.properties = properties;
    }

    @NotNull
    public final List<SearchInfo> getProperties() {
        return this.properties;
    }

    @NotNull
    public final SearchInfo getRecentSearchInfo() {
        return this.recentSearchInfo;
    }
}
