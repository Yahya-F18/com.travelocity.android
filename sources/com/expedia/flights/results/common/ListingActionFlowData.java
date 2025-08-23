package com.expedia.flights.results.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListingActionFlowProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/flights/results/common/ListingActionFlowData;", "", "layoutPosition", "", "<init>", "(I)V", "getLayoutPosition", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ListingActionFlowData {
    public static final int $stable = 0;
    private final int layoutPosition;

    public ListingActionFlowData(int i14) {
        this.layoutPosition = i14;
    }

    public static /* synthetic */ ListingActionFlowData copy$default(ListingActionFlowData listingActionFlowData, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = listingActionFlowData.layoutPosition;
        }
        return listingActionFlowData.copy(i14);
    }

    /* renamed from: component1, reason: from getter */
    public final int getLayoutPosition() {
        return this.layoutPosition;
    }

    @NotNull
    public final ListingActionFlowData copy(int layoutPosition) {
        return new ListingActionFlowData(layoutPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ListingActionFlowData) && this.layoutPosition == ((ListingActionFlowData) other).layoutPosition;
    }

    public final int getLayoutPosition() {
        return this.layoutPosition;
    }

    public int hashCode() {
        return Integer.hashCode(this.layoutPosition);
    }

    @NotNull
    public String toString() {
        return "ListingActionFlowData(layoutPosition=" + this.layoutPosition + ")";
    }
}
