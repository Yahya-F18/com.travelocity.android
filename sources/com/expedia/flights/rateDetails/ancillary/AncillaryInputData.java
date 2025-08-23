package com.expedia.flights.rateDetails.ancillary;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsAncillaryCriteriaInput;
import md0.d01;
import org.jetbrains.annotations.NotNull;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import tz2.InterfaceC74591w;

/* compiled from: AncillaryInputData.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0090\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010\u0018J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u00100R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0018R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001aR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010\u001cR#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b7\u0010\u001aR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b8\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010 R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\b<\u0010\"¨\u0006="}, m122960d2 = {"Lcom/expedia/flights/rateDetails/ancillary/AncillaryInputData;", "", "Lmd0/b01;", "ancillaryCriteriaInput", "", "inlineErrorMessage", "Lkotlin/Function1;", "Lro/b$e;", "", "flightsAncillarySelectionAction", "Lkotlin/Function0;", "fareUpgradeAction", "flightsAncillarySelectionData", "Lmd0/d01;", "onDisplayActionData", "Lq22/p;", "cachedAncillaryData", "Ltz2/w;", "packageTracking", "<init>", "(Lmd0/b01;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lq22/p;Ltz2/w;)V", "component1", "()Lmd0/b01;", "component2", "()Ljava/lang/String;", "component3", "()Lkotlin/jvm/functions/Function1;", "component4", "()Lkotlin/jvm/functions/Function0;", "component5", "component6", "component7", "()Lq22/p;", "component8", "()Ltz2/w;", "copy", "(Lmd0/b01;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lq22/p;Ltz2/w;)Lcom/expedia/flights/rateDetails/ancillary/AncillaryInputData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/b01;", "getAncillaryCriteriaInput", "setAncillaryCriteriaInput", "(Lmd0/b01;)V", "Ljava/lang/String;", "getInlineErrorMessage", "Lkotlin/jvm/functions/Function1;", "getFlightsAncillarySelectionAction", "Lkotlin/jvm/functions/Function0;", "getFareUpgradeAction", "getFlightsAncillarySelectionData", "getOnDisplayActionData", "Lq22/p;", "getCachedAncillaryData", "Ltz2/w;", "getPackageTracking", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AncillaryInputData {
    public static final int $stable = 8;
    private FlightsAncillaryCriteriaInput ancillaryCriteriaInput;
    private final PreLoadAncillaryCardSection cachedAncillaryData;

    @NotNull
    private final Function0<Unit> fareUpgradeAction;

    @NotNull
    private final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionAction;

    @NotNull
    private final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionData;
    private final String inlineErrorMessage;

    @NotNull
    private final Function1<d01, Unit> onDisplayActionData;

    @NotNull
    private final InterfaceC74591w packageTracking;

    /* JADX WARN: Multi-variable type inference failed */
    public AncillaryInputData(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, @NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionAction, @NotNull Function0<Unit> fareUpgradeAction, @NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionData, @NotNull Function1<? super d01, Unit> onDisplayActionData, PreLoadAncillaryCardSection preLoadAncillaryCardSection, @NotNull InterfaceC74591w packageTracking) {
        Intrinsics.checkNotNullParameter(flightsAncillarySelectionAction, "flightsAncillarySelectionAction");
        Intrinsics.checkNotNullParameter(fareUpgradeAction, "fareUpgradeAction");
        Intrinsics.checkNotNullParameter(flightsAncillarySelectionData, "flightsAncillarySelectionData");
        Intrinsics.checkNotNullParameter(onDisplayActionData, "onDisplayActionData");
        Intrinsics.checkNotNullParameter(packageTracking, "packageTracking");
        this.ancillaryCriteriaInput = flightsAncillaryCriteriaInput;
        this.inlineErrorMessage = str;
        this.flightsAncillarySelectionAction = flightsAncillarySelectionAction;
        this.fareUpgradeAction = fareUpgradeAction;
        this.flightsAncillarySelectionData = flightsAncillarySelectionData;
        this.onDisplayActionData = onDisplayActionData;
        this.cachedAncillaryData = preLoadAncillaryCardSection;
        this.packageTracking = packageTracking;
    }

    public static /* synthetic */ AncillaryInputData copy$default(AncillaryInputData ancillaryInputData, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, Function1 function1, Function0 function0, Function1 function12, Function1 function13, PreLoadAncillaryCardSection preLoadAncillaryCardSection, InterfaceC74591w interfaceC74591w, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsAncillaryCriteriaInput = ancillaryInputData.ancillaryCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            str = ancillaryInputData.inlineErrorMessage;
        }
        if ((i14 & 4) != 0) {
            function1 = ancillaryInputData.flightsAncillarySelectionAction;
        }
        if ((i14 & 8) != 0) {
            function0 = ancillaryInputData.fareUpgradeAction;
        }
        if ((i14 & 16) != 0) {
            function12 = ancillaryInputData.flightsAncillarySelectionData;
        }
        if ((i14 & 32) != 0) {
            function13 = ancillaryInputData.onDisplayActionData;
        }
        if ((i14 & 64) != 0) {
            preLoadAncillaryCardSection = ancillaryInputData.cachedAncillaryData;
        }
        if ((i14 & 128) != 0) {
            interfaceC74591w = ancillaryInputData.packageTracking;
        }
        PreLoadAncillaryCardSection preLoadAncillaryCardSection2 = preLoadAncillaryCardSection;
        InterfaceC74591w interfaceC74591w2 = interfaceC74591w;
        Function1 function14 = function12;
        Function1 function15 = function13;
        return ancillaryInputData.copy(flightsAncillaryCriteriaInput, str, function1, function0, function14, function15, preLoadAncillaryCardSection2, interfaceC74591w2);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightsAncillaryCriteriaInput getAncillaryCriteriaInput() {
        return this.ancillaryCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInlineErrorMessage() {
        return this.inlineErrorMessage;
    }

    @NotNull
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> component3() {
        return this.flightsAncillarySelectionAction;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.fareUpgradeAction;
    }

    @NotNull
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> component5() {
        return this.flightsAncillarySelectionData;
    }

    @NotNull
    public final Function1<d01, Unit> component6() {
        return this.onDisplayActionData;
    }

    /* renamed from: component7, reason: from getter */
    public final PreLoadAncillaryCardSection getCachedAncillaryData() {
        return this.cachedAncillaryData;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final InterfaceC74591w getPackageTracking() {
        return this.packageTracking;
    }

    @NotNull
    public final AncillaryInputData copy(FlightsAncillaryCriteriaInput ancillaryCriteriaInput, String inlineErrorMessage, @NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionAction, @NotNull Function0<Unit> fareUpgradeAction, @NotNull Function1<? super AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> flightsAncillarySelectionData, @NotNull Function1<? super d01, Unit> onDisplayActionData, PreLoadAncillaryCardSection cachedAncillaryData, @NotNull InterfaceC74591w packageTracking) {
        Intrinsics.checkNotNullParameter(flightsAncillarySelectionAction, "flightsAncillarySelectionAction");
        Intrinsics.checkNotNullParameter(fareUpgradeAction, "fareUpgradeAction");
        Intrinsics.checkNotNullParameter(flightsAncillarySelectionData, "flightsAncillarySelectionData");
        Intrinsics.checkNotNullParameter(onDisplayActionData, "onDisplayActionData");
        Intrinsics.checkNotNullParameter(packageTracking, "packageTracking");
        return new AncillaryInputData(ancillaryCriteriaInput, inlineErrorMessage, flightsAncillarySelectionAction, fareUpgradeAction, flightsAncillarySelectionData, onDisplayActionData, cachedAncillaryData, packageTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryInputData)) {
            return false;
        }
        AncillaryInputData ancillaryInputData = (AncillaryInputData) other;
        return Intrinsics.m123810e(this.ancillaryCriteriaInput, ancillaryInputData.ancillaryCriteriaInput) && Intrinsics.m123810e(this.inlineErrorMessage, ancillaryInputData.inlineErrorMessage) && Intrinsics.m123810e(this.flightsAncillarySelectionAction, ancillaryInputData.flightsAncillarySelectionAction) && Intrinsics.m123810e(this.fareUpgradeAction, ancillaryInputData.fareUpgradeAction) && Intrinsics.m123810e(this.flightsAncillarySelectionData, ancillaryInputData.flightsAncillarySelectionData) && Intrinsics.m123810e(this.onDisplayActionData, ancillaryInputData.onDisplayActionData) && Intrinsics.m123810e(this.cachedAncillaryData, ancillaryInputData.cachedAncillaryData) && Intrinsics.m123810e(this.packageTracking, ancillaryInputData.packageTracking);
    }

    public final FlightsAncillaryCriteriaInput getAncillaryCriteriaInput() {
        return this.ancillaryCriteriaInput;
    }

    public final PreLoadAncillaryCardSection getCachedAncillaryData() {
        return this.cachedAncillaryData;
    }

    @NotNull
    public final Function0<Unit> getFareUpgradeAction() {
        return this.fareUpgradeAction;
    }

    @NotNull
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> getFlightsAncillarySelectionAction() {
        return this.flightsAncillarySelectionAction;
    }

    @NotNull
    public final Function1<AndroidFlightsAncillarySummaryLoadingQuery.Data, Unit> getFlightsAncillarySelectionData() {
        return this.flightsAncillarySelectionData;
    }

    public final String getInlineErrorMessage() {
        return this.inlineErrorMessage;
    }

    @NotNull
    public final Function1<d01, Unit> getOnDisplayActionData() {
        return this.onDisplayActionData;
    }

    @NotNull
    public final InterfaceC74591w getPackageTracking() {
        return this.packageTracking;
    }

    public int hashCode() {
        FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = this.ancillaryCriteriaInput;
        int iHashCode = (flightsAncillaryCriteriaInput == null ? 0 : flightsAncillaryCriteriaInput.hashCode()) * 31;
        String str = this.inlineErrorMessage;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.flightsAncillarySelectionAction.hashCode()) * 31) + this.fareUpgradeAction.hashCode()) * 31) + this.flightsAncillarySelectionData.hashCode()) * 31) + this.onDisplayActionData.hashCode()) * 31;
        PreLoadAncillaryCardSection preLoadAncillaryCardSection = this.cachedAncillaryData;
        return ((iHashCode2 + (preLoadAncillaryCardSection != null ? preLoadAncillaryCardSection.hashCode() : 0)) * 31) + this.packageTracking.hashCode();
    }

    public final void setAncillaryCriteriaInput(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput) {
        this.ancillaryCriteriaInput = flightsAncillaryCriteriaInput;
    }

    @NotNull
    public String toString() {
        return "AncillaryInputData(ancillaryCriteriaInput=" + this.ancillaryCriteriaInput + ", inlineErrorMessage=" + this.inlineErrorMessage + ", flightsAncillarySelectionAction=" + this.flightsAncillarySelectionAction + ", fareUpgradeAction=" + this.fareUpgradeAction + ", flightsAncillarySelectionData=" + this.flightsAncillarySelectionData + ", onDisplayActionData=" + this.onDisplayActionData + ", cachedAncillaryData=" + this.cachedAncillaryData + ", packageTracking=" + this.packageTracking + ")";
    }

    public /* synthetic */ AncillaryInputData(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, Function1 function1, Function0 function0, Function1 function12, Function1 function13, PreLoadAncillaryCardSection preLoadAncillaryCardSection, InterfaceC74591w interfaceC74591w, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(flightsAncillaryCriteriaInput, (i14 & 2) != 0 ? null : str, function1, function0, function12, function13, (i14 & 64) != 0 ? null : preLoadAncillaryCardSection, interfaceC74591w);
    }
}
