package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StickyBar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/StickyBar;", "", "priceSummary", "Lcom/expedia/bookings/data/hotels/PriceSummary;", "qualifier", "", "secondaryPrice", "buttonLabel", "<init>", "(Lcom/expedia/bookings/data/hotels/PriceSummary;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPriceSummary", "()Lcom/expedia/bookings/data/hotels/PriceSummary;", "getQualifier", "()Ljava/lang/String;", "getSecondaryPrice", "getButtonLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StickyBar {
    private final String buttonLabel;

    @NotNull
    private final PriceSummary priceSummary;
    private final String qualifier;
    private final String secondaryPrice;

    public StickyBar(@NotNull PriceSummary priceSummary, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        this.priceSummary = priceSummary;
        this.qualifier = str;
        this.secondaryPrice = str2;
        this.buttonLabel = str3;
    }

    public static /* synthetic */ StickyBar copy$default(StickyBar stickyBar, PriceSummary priceSummary, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            priceSummary = stickyBar.priceSummary;
        }
        if ((i14 & 2) != 0) {
            str = stickyBar.qualifier;
        }
        if ((i14 & 4) != 0) {
            str2 = stickyBar.secondaryPrice;
        }
        if ((i14 & 8) != 0) {
            str3 = stickyBar.buttonLabel;
        }
        return stickyBar.copy(priceSummary, str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    /* renamed from: component2, reason: from getter */
    public final String getQualifier() {
        return this.qualifier;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSecondaryPrice() {
        return this.secondaryPrice;
    }

    /* renamed from: component4, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final StickyBar copy(@NotNull PriceSummary priceSummary, String qualifier, String secondaryPrice, String buttonLabel) {
        Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
        return new StickyBar(priceSummary, qualifier, secondaryPrice, buttonLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StickyBar)) {
            return false;
        }
        StickyBar stickyBar = (StickyBar) other;
        return Intrinsics.m123810e(this.priceSummary, stickyBar.priceSummary) && Intrinsics.m123810e(this.qualifier, stickyBar.qualifier) && Intrinsics.m123810e(this.secondaryPrice, stickyBar.secondaryPrice) && Intrinsics.m123810e(this.buttonLabel, stickyBar.buttonLabel);
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    public final String getQualifier() {
        return this.qualifier;
    }

    public final String getSecondaryPrice() {
        return this.secondaryPrice;
    }

    public int hashCode() {
        int iHashCode = this.priceSummary.hashCode() * 31;
        String str = this.qualifier;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.secondaryPrice;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonLabel;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StickyBar(priceSummary=" + this.priceSummary + ", qualifier=" + this.qualifier + ", secondaryPrice=" + this.secondaryPrice + ", buttonLabel=" + this.buttonLabel + ")";
    }
}
