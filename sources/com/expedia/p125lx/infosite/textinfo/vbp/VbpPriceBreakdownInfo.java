package com.expedia.p125lx.infosite.textinfo.vbp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VbpBreakdownInfo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/lx/infosite/textinfo/vbp/VbpPriceBreakdownInfo;", "", "ticketCount", "", "perTicketPrice", "", "<init>", "(ILjava/lang/String;)V", "getTicketCount", "()I", "getPerTicketPrice", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VbpPriceBreakdownInfo {
    public static final int $stable = 0;

    @NotNull
    private final String perTicketPrice;
    private final int ticketCount;

    public VbpPriceBreakdownInfo(int i14, @NotNull String perTicketPrice) {
        Intrinsics.checkNotNullParameter(perTicketPrice, "perTicketPrice");
        this.ticketCount = i14;
        this.perTicketPrice = perTicketPrice;
    }

    public static /* synthetic */ VbpPriceBreakdownInfo copy$default(VbpPriceBreakdownInfo vbpPriceBreakdownInfo, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = vbpPriceBreakdownInfo.ticketCount;
        }
        if ((i15 & 2) != 0) {
            str = vbpPriceBreakdownInfo.perTicketPrice;
        }
        return vbpPriceBreakdownInfo.copy(i14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTicketCount() {
        return this.ticketCount;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPerTicketPrice() {
        return this.perTicketPrice;
    }

    @NotNull
    public final VbpPriceBreakdownInfo copy(int ticketCount, @NotNull String perTicketPrice) {
        Intrinsics.checkNotNullParameter(perTicketPrice, "perTicketPrice");
        return new VbpPriceBreakdownInfo(ticketCount, perTicketPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VbpPriceBreakdownInfo)) {
            return false;
        }
        VbpPriceBreakdownInfo vbpPriceBreakdownInfo = (VbpPriceBreakdownInfo) other;
        return this.ticketCount == vbpPriceBreakdownInfo.ticketCount && Intrinsics.m123810e(this.perTicketPrice, vbpPriceBreakdownInfo.perTicketPrice);
    }

    @NotNull
    public final String getPerTicketPrice() {
        return this.perTicketPrice;
    }

    public final int getTicketCount() {
        return this.ticketCount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.ticketCount) * 31) + this.perTicketPrice.hashCode();
    }

    @NotNull
    public String toString() {
        return "VbpPriceBreakdownInfo(ticketCount=" + this.ticketCount + ", perTicketPrice=" + this.perTicketPrice + ")";
    }
}
