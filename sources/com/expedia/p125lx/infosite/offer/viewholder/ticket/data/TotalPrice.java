package com.expedia.p125lx.infosite.offer.viewholder.ticket.data;

import com.expedia.bookings.platformfeatures.Money;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TotalPrice.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TotalPrice;", "", "leadPrice", "Lcom/expedia/bookings/platformfeatures/Money;", "strikeOutPrice", "<init>", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;)V", "getLeadPrice", "()Lcom/expedia/bookings/platformfeatures/Money;", "getStrikeOutPrice", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TotalPrice {
    public static final int $stable = 8;

    @NotNull
    private final Money leadPrice;

    @NotNull
    private final Money strikeOutPrice;

    public TotalPrice(@NotNull Money leadPrice, @NotNull Money strikeOutPrice) {
        Intrinsics.checkNotNullParameter(leadPrice, "leadPrice");
        Intrinsics.checkNotNullParameter(strikeOutPrice, "strikeOutPrice");
        this.leadPrice = leadPrice;
        this.strikeOutPrice = strikeOutPrice;
    }

    public static /* synthetic */ TotalPrice copy$default(TotalPrice totalPrice, Money money, Money money2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            money = totalPrice.leadPrice;
        }
        if ((i14 & 2) != 0) {
            money2 = totalPrice.strikeOutPrice;
        }
        return totalPrice.copy(money, money2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Money getLeadPrice() {
        return this.leadPrice;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Money getStrikeOutPrice() {
        return this.strikeOutPrice;
    }

    @NotNull
    public final TotalPrice copy(@NotNull Money leadPrice, @NotNull Money strikeOutPrice) {
        Intrinsics.checkNotNullParameter(leadPrice, "leadPrice");
        Intrinsics.checkNotNullParameter(strikeOutPrice, "strikeOutPrice");
        return new TotalPrice(leadPrice, strikeOutPrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalPrice)) {
            return false;
        }
        TotalPrice totalPrice = (TotalPrice) other;
        return Intrinsics.m123810e(this.leadPrice, totalPrice.leadPrice) && Intrinsics.m123810e(this.strikeOutPrice, totalPrice.strikeOutPrice);
    }

    @NotNull
    public final Money getLeadPrice() {
        return this.leadPrice;
    }

    @NotNull
    public final Money getStrikeOutPrice() {
        return this.strikeOutPrice;
    }

    public int hashCode() {
        return (this.leadPrice.hashCode() * 31) + this.strikeOutPrice.hashCode();
    }

    @NotNull
    public String toString() {
        return "TotalPrice(leadPrice=" + this.leadPrice + ", strikeOutPrice=" + this.strikeOutPrice + ")";
    }
}
