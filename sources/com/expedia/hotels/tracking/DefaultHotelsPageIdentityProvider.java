package com.expedia.hotels.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultHotelsPageIdentityProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/hotels/tracking/DefaultHotelsPageIdentityProvider;", "", "<init>", "()V", "getHotelDetailsPageInformation", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DefaultHotelsPageIdentityProvider {
    public static final int $stable = 0;

    @NotNull
    public final UISPrimeData.PageIdentity getHotelDetailsPageInformation() {
        return new UISPrimeData.PageIdentity(30, "H", "page.Hotels.Infosite.Information");
    }
}
