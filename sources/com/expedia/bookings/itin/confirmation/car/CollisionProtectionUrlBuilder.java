package com.expedia.bookings.itin.confirmation.car;

import com.expedia.bookings.androidcommon.utils.UriBuilder;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollisionProtectionUrlBuilder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/car/CollisionProtectionUrlBuilder;", "", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "uriBuilder", "Lcom/expedia/bookings/androidcommon/utils/UriBuilder;", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/UriBuilder;)V", "getUrl", "", "tripId", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CollisionProtectionUrlBuilder {

    @NotNull
    private static final String CARS_POST_PURCHASE_PREF_ID = "100005";

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final UriBuilder uriBuilder;
    public static final int $stable = 8;

    public CollisionProtectionUrlBuilder(@NotNull IPOSInfoProvider posInfoProvider, @NotNull UriBuilder uriBuilder) {
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        this.posInfoProvider = posInfoProvider;
        this.uriBuilder = uriBuilder;
    }

    @NotNull
    public final String getUrl(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        return this.uriBuilder.getUrl(this.posInfoProvider.getPOSUrl(), C41063f.m123530q("insurance", "universal-post-purchase/"), C41077t.m123593m(TuplesKt.m122991a("tripId", tripId), TuplesKt.m122991a("siteId", String.valueOf(this.posInfoProvider.getSiteId())), TuplesKt.m122991a(C20314k.a.f69542n, this.posInfoProvider.getLocaleIdentifier()), TuplesKt.m122991a("pref", CARS_POST_PURCHASE_PREF_ID)));
    }
}
