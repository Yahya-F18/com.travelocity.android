package com.expedia.legacy.rateDetails.upsell;

import com.expedia.bookings.data.FlightTripResponse;
import com.expedia.legacy.rateDetails.upsell.data.ListUpSellCarouselFragmentData;
import com.expedia.legacy.rateDetails.upsell.data.UpsellDataProcessor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: UpsellWidgetManager.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0014\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/UpsellWidgetManager;", "", "Lvt3/b;", "", "getUpdatedDataSubject", "()Lvt3/b;", "updatedDataSubject", "Lcom/expedia/bookings/data/FlightTripResponse;", "getCreateTripResponse", "()Lcom/expedia/bookings/data/FlightTripResponse;", "createTripResponse", "Lcom/expedia/legacy/rateDetails/upsell/data/UpsellDataProcessor;", "getUpsellDataProcessor", "()Lcom/expedia/legacy/rateDetails/upsell/data/UpsellDataProcessor;", "upsellDataProcessor", "Lcom/expedia/legacy/rateDetails/upsell/data/ListUpSellCarouselFragmentData;", "getUpsellDataClass", "()Lcom/expedia/legacy/rateDetails/upsell/data/ListUpSellCarouselFragmentData;", "setUpsellDataClass", "(Lcom/expedia/legacy/rateDetails/upsell/data/ListUpSellCarouselFragmentData;)V", "upsellDataClass", "getUpdateOnCreateTripResponse", "updateOnCreateTripResponse", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface UpsellWidgetManager {
    @NotNull
    FlightTripResponse getCreateTripResponse();

    @NotNull
    C78332b<FlightTripResponse> getUpdateOnCreateTripResponse();

    @NotNull
    C78332b<Integer> getUpdatedDataSubject();

    @NotNull
    ListUpSellCarouselFragmentData getUpsellDataClass();

    @NotNull
    UpsellDataProcessor getUpsellDataProcessor();

    void setUpsellDataClass(@NotNull ListUpSellCarouselFragmentData listUpSellCarouselFragmentData);
}
