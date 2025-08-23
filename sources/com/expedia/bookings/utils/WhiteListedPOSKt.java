package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;

/* compiled from: WhiteListedPOS.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"whiteListedPoS", "", "Lcom/expedia/bookings/platformfeatures/pos/PointOfSaleId;", "getWhiteListedPoS", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WhiteListedPOSKt {

    @NotNull
    private static final List<PointOfSaleId> whiteListedPoS = C41063f.m123530q(PointOfSaleId.UNITED_STATES, PointOfSaleId.MEXICO, PointOfSaleId.FRANCE, PointOfSaleId.CANADA, PointOfSaleId.UNITED_KINGDOM);

    @NotNull
    public static final List<PointOfSaleId> getWhiteListedPoS() {
        return whiteListedPoS;
    }
}
