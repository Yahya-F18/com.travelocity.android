package com.p063eg.shareduicomponents.pricesummary;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p587rx.PriceDisplayMessage;

/* compiled from: PriceSummaryV2.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/x1;", "", "", "Lrx/ha;", "displayMessages", "Loy/n7;", "reassuranceMessage", "<init>", "(Ljava/util/List;Loy/n7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Loy/n7;", "()Loy/n7;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.pricesummary.x1, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceSummaryV2GraphqlFragments {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<PriceDisplayMessage> displayMessages;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LodgingEnrichedMessage reassuranceMessage;

    public PriceSummaryV2GraphqlFragments(List<PriceDisplayMessage> list, LodgingEnrichedMessage lodgingEnrichedMessage) {
        this.displayMessages = list;
        this.reassuranceMessage = lodgingEnrichedMessage;
    }

    /* renamed from: a */
    public final List<PriceDisplayMessage> m36925a() {
        return this.displayMessages;
    }

    /* renamed from: b, reason: from getter */
    public final LodgingEnrichedMessage getReassuranceMessage() {
        return this.reassuranceMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryV2GraphqlFragments)) {
            return false;
        }
        PriceSummaryV2GraphqlFragments priceSummaryV2GraphqlFragments = (PriceSummaryV2GraphqlFragments) other;
        return Intrinsics.m123810e(this.displayMessages, priceSummaryV2GraphqlFragments.displayMessages) && Intrinsics.m123810e(this.reassuranceMessage, priceSummaryV2GraphqlFragments.reassuranceMessage);
    }

    public int hashCode() {
        List<PriceDisplayMessage> list = this.displayMessages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LodgingEnrichedMessage lodgingEnrichedMessage = this.reassuranceMessage;
        return iHashCode + (lodgingEnrichedMessage != null ? lodgingEnrichedMessage.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSummaryV2GraphqlFragments(displayMessages=" + this.displayMessages + ", reassuranceMessage=" + this.reassuranceMessage + ")";
    }
}
