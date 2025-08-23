package com.expedia.flights.results.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListingActionFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/results/common/ListingClickedFlowData;", "", "offerId", "", "isBargainFare", "", "layoutPosition", "", "isFromSponsoredContent", "<init>", "(Ljava/lang/String;ZIZ)V", "getOfferId", "()Ljava/lang/String;", "()Z", "getLayoutPosition", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ListingClickedFlowData {
    public static final int $stable = 0;
    private final boolean isBargainFare;
    private final boolean isFromSponsoredContent;
    private final int layoutPosition;

    @NotNull
    private final String offerId;

    public ListingClickedFlowData(@NotNull String offerId, boolean z14, int i14, boolean z15) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        this.offerId = offerId;
        this.isBargainFare = z14;
        this.layoutPosition = i14;
        this.isFromSponsoredContent = z15;
    }

    public static /* synthetic */ ListingClickedFlowData copy$default(ListingClickedFlowData listingClickedFlowData, String str, boolean z14, int i14, boolean z15, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = listingClickedFlowData.offerId;
        }
        if ((i15 & 2) != 0) {
            z14 = listingClickedFlowData.isBargainFare;
        }
        if ((i15 & 4) != 0) {
            i14 = listingClickedFlowData.layoutPosition;
        }
        if ((i15 & 8) != 0) {
            z15 = listingClickedFlowData.isFromSponsoredContent;
        }
        return listingClickedFlowData.copy(str, z14, i14, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsBargainFare() {
        return this.isBargainFare;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLayoutPosition() {
        return this.layoutPosition;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsFromSponsoredContent() {
        return this.isFromSponsoredContent;
    }

    @NotNull
    public final ListingClickedFlowData copy(@NotNull String offerId, boolean isBargainFare, int layoutPosition, boolean isFromSponsoredContent) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        return new ListingClickedFlowData(offerId, isBargainFare, layoutPosition, isFromSponsoredContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingClickedFlowData)) {
            return false;
        }
        ListingClickedFlowData listingClickedFlowData = (ListingClickedFlowData) other;
        return Intrinsics.m123810e(this.offerId, listingClickedFlowData.offerId) && this.isBargainFare == listingClickedFlowData.isBargainFare && this.layoutPosition == listingClickedFlowData.layoutPosition && this.isFromSponsoredContent == listingClickedFlowData.isFromSponsoredContent;
    }

    public final int getLayoutPosition() {
        return this.layoutPosition;
    }

    @NotNull
    public final String getOfferId() {
        return this.offerId;
    }

    public int hashCode() {
        return (((((this.offerId.hashCode() * 31) + Boolean.hashCode(this.isBargainFare)) * 31) + Integer.hashCode(this.layoutPosition)) * 31) + Boolean.hashCode(this.isFromSponsoredContent);
    }

    public final boolean isBargainFare() {
        return this.isBargainFare;
    }

    public final boolean isFromSponsoredContent() {
        return this.isFromSponsoredContent;
    }

    @NotNull
    public String toString() {
        return "ListingClickedFlowData(offerId=" + this.offerId + ", isBargainFare=" + this.isBargainFare + ", layoutPosition=" + this.layoutPosition + ", isFromSponsoredContent=" + this.isFromSponsoredContent + ")";
    }

    public /* synthetic */ ListingClickedFlowData(String str, boolean z14, int i14, boolean z15, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z14, i14, (i15 & 8) != 0 ? false : z15);
    }
}
