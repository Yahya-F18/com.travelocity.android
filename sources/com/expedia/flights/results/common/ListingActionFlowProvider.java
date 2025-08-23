package com.expedia.flights.results.common;

import aw3.InterfaceC5595d0;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListingActionFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "", "Law3/d0;", "Lcom/expedia/flights/results/common/ListingClickedFlowData;", "getFlow", "()Law3/d0;", CancelUrlParams.flow, "Lcom/expedia/flights/results/common/ListingActionFlowData;", "getTriggerSheetFlow", "triggerSheetFlow", "Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "getExpandoVariantFlow", "expandoVariantFlow", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ListingActionFlowProvider {
    @NotNull
    InterfaceC5595d0<ExpandoListingFlowData> getExpandoVariantFlow();

    @NotNull
    InterfaceC5595d0<ListingClickedFlowData> getFlow();

    @NotNull
    InterfaceC5595d0<ListingActionFlowData> getTriggerSheetFlow();
}
