package com.expedia.packages.udp;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class PackagesUDPFragment$setAncillaryCards$1$1 extends FunctionReferenceImpl implements Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> {
    public PackagesUDPFragment$setAncillaryCards$1$1(Object obj) {
        super(1, obj, PackagesUDPFragment.class, "openSeatSelectionPage", "openSeatSelectionPage(Lcom/bex/graphqlmodels/spinner/flights/AndroidFlightsAncillarySummaryLoadingQuery$Data;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AndroidFlightsAncillarySummaryLoadingQuery.Data data) {
        invoke2(data);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AndroidFlightsAncillarySummaryLoadingQuery.Data p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((PackagesUDPFragment) this.receiver).openSeatSelectionPage(p04);
    }
}
