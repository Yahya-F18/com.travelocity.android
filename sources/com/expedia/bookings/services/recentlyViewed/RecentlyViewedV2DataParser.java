package com.expedia.bookings.services.recentlyViewed;

import com.expedia.bookings.services.repo.GraphDataParser;
import fo.DiscoveryRecentActivityModuleQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentlyViewedV2DataParser.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/services/recentlyViewed/RecentlyViewedV2DataParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lfo/c$b;", "<init>", "()V", "data", "parse", "(Lfo/c$b;)Lfo/c$b;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RecentlyViewedV2DataParser implements GraphDataParser<DiscoveryRecentActivityModuleQuery.Data, DiscoveryRecentActivityModuleQuery.Data> {
    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public DiscoveryRecentActivityModuleQuery.Data parse(@NotNull DiscoveryRecentActivityModuleQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data;
    }
}
