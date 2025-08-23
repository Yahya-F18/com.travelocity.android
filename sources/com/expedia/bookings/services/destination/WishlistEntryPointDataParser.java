package com.expedia.bookings.services.destination;

import com.expedia.bookings.services.repo.GraphDataParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p709wm.WishlistQuery;

/* compiled from: WishlistEntryPointDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/destination/WishlistEntryPointDataParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lwm/p$b;", "Ldn/v4;", "<init>", "()V", "data", "parse", "(Lwm/p$b;)Ldn/v4;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WishlistEntryPointDataParser implements GraphDataParser<WishlistQuery.Data, DestinationWishListResponse> {
    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public DestinationWishListResponse parse(@NotNull WishlistQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getDestinationWishlist().getDestinationWishListResponse();
    }
}
