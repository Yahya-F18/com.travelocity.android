package com.expedia.flights.results.common;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListingActionFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/results/common/ListingClickedFlowProviderImpl;", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "", "extraBufferCapacity", "replay", "<init>", "(II)V", "Law3/d0;", "Lcom/expedia/flights/results/common/ListingClickedFlowData;", CancelUrlParams.flow, "Law3/d0;", "getFlow", "()Law3/d0;", "Lcom/expedia/flights/results/common/ListingActionFlowData;", "triggerSheetFlow", "getTriggerSheetFlow", "Lcom/expedia/flights/results/common/ExpandoListingFlowData;", "expandoVariantFlow", "getExpandoVariantFlow", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ListingClickedFlowProviderImpl implements ListingActionFlowProvider {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<ExpandoListingFlowData> expandoVariantFlow;

    @NotNull
    private final InterfaceC5595d0<ListingClickedFlowData> flow;

    @NotNull
    private final InterfaceC5595d0<ListingActionFlowData> triggerSheetFlow;

    /* JADX WARN: Illegal instructions before constructor call */
    public ListingClickedFlowProviderImpl() {
        int i14 = 0;
        this(i14, i14, 3, null);
    }

    @Override // com.expedia.flights.results.common.ListingActionFlowProvider
    @NotNull
    public InterfaceC5595d0<ExpandoListingFlowData> getExpandoVariantFlow() {
        return this.expandoVariantFlow;
    }

    @Override // com.expedia.flights.results.common.ListingActionFlowProvider
    @NotNull
    public InterfaceC5595d0<ListingClickedFlowData> getFlow() {
        return this.flow;
    }

    @Override // com.expedia.flights.results.common.ListingActionFlowProvider
    @NotNull
    public InterfaceC5595d0<ListingActionFlowData> getTriggerSheetFlow() {
        return this.triggerSheetFlow;
    }

    public ListingClickedFlowProviderImpl(int i14, int i15) {
        this.flow = C5609k0.m25715b(i15, i14, null, 4, null);
        this.triggerSheetFlow = C5609k0.m25715b(i15, i14, null, 4, null);
        this.expandoVariantFlow = C5609k0.m25715b(i15, i14, null, 4, null);
    }

    public /* synthetic */ ListingClickedFlowProviderImpl(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 1 : i14, (i16 & 2) != 0 ? 1 : i15);
    }
}
