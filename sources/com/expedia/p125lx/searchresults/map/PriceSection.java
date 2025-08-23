package com.expedia.p125lx.searchresults.map;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityMapData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/lx/searchresults/map/PriceSection;", "", "lockupPrice", "", "strikethroughPrice", "ticketType", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLockupPrice", "()Ljava/lang/String;", "getStrikethroughPrice", "getTicketType", "getDisclaimer", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PriceSection {
    public static final int $stable = 0;
    private final String disclaimer;
    private final String lockupPrice;
    private final String strikethroughPrice;
    private final String ticketType;

    public PriceSection(String str, String str2, String str3, String str4) {
        this.lockupPrice = str;
        this.strikethroughPrice = str2;
        this.ticketType = str3;
        this.disclaimer = str4;
    }

    public static /* synthetic */ PriceSection copy$default(PriceSection priceSection, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceSection.lockupPrice;
        }
        if ((i14 & 2) != 0) {
            str2 = priceSection.strikethroughPrice;
        }
        if ((i14 & 4) != 0) {
            str3 = priceSection.ticketType;
        }
        if ((i14 & 8) != 0) {
            str4 = priceSection.disclaimer;
        }
        return priceSection.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLockupPrice() {
        return this.lockupPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final String getStrikethroughPrice() {
        return this.strikethroughPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTicketType() {
        return this.ticketType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final PriceSection copy(String lockupPrice, String strikethroughPrice, String ticketType, String disclaimer) {
        return new PriceSection(lockupPrice, strikethroughPrice, ticketType, disclaimer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSection)) {
            return false;
        }
        PriceSection priceSection = (PriceSection) other;
        return Intrinsics.m123810e(this.lockupPrice, priceSection.lockupPrice) && Intrinsics.m123810e(this.strikethroughPrice, priceSection.strikethroughPrice) && Intrinsics.m123810e(this.ticketType, priceSection.ticketType) && Intrinsics.m123810e(this.disclaimer, priceSection.disclaimer);
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final String getLockupPrice() {
        return this.lockupPrice;
    }

    public final String getStrikethroughPrice() {
        return this.strikethroughPrice;
    }

    public final String getTicketType() {
        return this.ticketType;
    }

    public int hashCode() {
        String str = this.lockupPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.strikethroughPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ticketType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.disclaimer;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceSection(lockupPrice=" + this.lockupPrice + ", strikethroughPrice=" + this.strikethroughPrice + ", ticketType=" + this.ticketType + ", disclaimer=" + this.disclaimer + ")";
    }
}
