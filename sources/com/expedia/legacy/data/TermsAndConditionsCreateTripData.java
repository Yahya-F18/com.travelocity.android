package com.expedia.legacy.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TermsAndConditionsCreateTripData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012T\u0010\u0007\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JW\u0010\u0019\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\bHÆ\u0003J\u007f\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032V\b\u0002\u0010\u0007\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R_\u0010\u0007\u001aP\u0012L\u0012J\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f0\tj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f`\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, m122960d2 = {"Lcom/expedia/legacy/data/TermsAndConditionsCreateTripData;", "", "isSplitTicket", "", "evolable", "Lcom/expedia/legacy/data/Evolable;", "shouldShowBasicEconomyMessage", "baggageInfoParams", "", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "<init>", "(ZLcom/expedia/legacy/data/Evolable;ZLjava/util/List;)V", "()Z", "getEvolable", "()Lcom/expedia/legacy/data/Evolable;", "getShouldShowBasicEconomyMessage", "getBaggageInfoParams", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TermsAndConditionsCreateTripData {
    public static final int $stable = 8;

    @NotNull
    private final List<ArrayList<HashMap<String, String>>> baggageInfoParams;

    @NotNull
    private final Evolable evolable;
    private final boolean isSplitTicket;
    private final boolean shouldShowBasicEconomyMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public TermsAndConditionsCreateTripData(boolean z14, @NotNull Evolable evolable, boolean z15, @NotNull List<? extends ArrayList<HashMap<String, String>>> baggageInfoParams) {
        Intrinsics.checkNotNullParameter(evolable, "evolable");
        Intrinsics.checkNotNullParameter(baggageInfoParams, "baggageInfoParams");
        this.isSplitTicket = z14;
        this.evolable = evolable;
        this.shouldShowBasicEconomyMessage = z15;
        this.baggageInfoParams = baggageInfoParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TermsAndConditionsCreateTripData copy$default(TermsAndConditionsCreateTripData termsAndConditionsCreateTripData, boolean z14, Evolable evolable, boolean z15, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = termsAndConditionsCreateTripData.isSplitTicket;
        }
        if ((i14 & 2) != 0) {
            evolable = termsAndConditionsCreateTripData.evolable;
        }
        if ((i14 & 4) != 0) {
            z15 = termsAndConditionsCreateTripData.shouldShowBasicEconomyMessage;
        }
        if ((i14 & 8) != 0) {
            list = termsAndConditionsCreateTripData.baggageInfoParams;
        }
        return termsAndConditionsCreateTripData.copy(z14, evolable, z15, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSplitTicket() {
        return this.isSplitTicket;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Evolable getEvolable() {
        return this.evolable;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShouldShowBasicEconomyMessage() {
        return this.shouldShowBasicEconomyMessage;
    }

    @NotNull
    public final List<ArrayList<HashMap<String, String>>> component4() {
        return this.baggageInfoParams;
    }

    @NotNull
    public final TermsAndConditionsCreateTripData copy(boolean isSplitTicket, @NotNull Evolable evolable, boolean shouldShowBasicEconomyMessage, @NotNull List<? extends ArrayList<HashMap<String, String>>> baggageInfoParams) {
        Intrinsics.checkNotNullParameter(evolable, "evolable");
        Intrinsics.checkNotNullParameter(baggageInfoParams, "baggageInfoParams");
        return new TermsAndConditionsCreateTripData(isSplitTicket, evolable, shouldShowBasicEconomyMessage, baggageInfoParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionsCreateTripData)) {
            return false;
        }
        TermsAndConditionsCreateTripData termsAndConditionsCreateTripData = (TermsAndConditionsCreateTripData) other;
        return this.isSplitTicket == termsAndConditionsCreateTripData.isSplitTicket && Intrinsics.m123810e(this.evolable, termsAndConditionsCreateTripData.evolable) && this.shouldShowBasicEconomyMessage == termsAndConditionsCreateTripData.shouldShowBasicEconomyMessage && Intrinsics.m123810e(this.baggageInfoParams, termsAndConditionsCreateTripData.baggageInfoParams);
    }

    @NotNull
    public final List<ArrayList<HashMap<String, String>>> getBaggageInfoParams() {
        return this.baggageInfoParams;
    }

    @NotNull
    public final Evolable getEvolable() {
        return this.evolable;
    }

    public final boolean getShouldShowBasicEconomyMessage() {
        return this.shouldShowBasicEconomyMessage;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isSplitTicket) * 31) + this.evolable.hashCode()) * 31) + Boolean.hashCode(this.shouldShowBasicEconomyMessage)) * 31) + this.baggageInfoParams.hashCode();
    }

    public final boolean isSplitTicket() {
        return this.isSplitTicket;
    }

    @NotNull
    public String toString() {
        return "TermsAndConditionsCreateTripData(isSplitTicket=" + this.isSplitTicket + ", evolable=" + this.evolable + ", shouldShowBasicEconomyMessage=" + this.shouldShowBasicEconomyMessage + ", baggageInfoParams=" + this.baggageInfoParams + ")";
    }

    public /* synthetic */ TermsAndConditionsCreateTripData(boolean z14, Evolable evolable, boolean z15, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, evolable, z15, list);
    }
}
