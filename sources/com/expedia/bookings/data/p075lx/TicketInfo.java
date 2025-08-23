package com.expedia.bookings.data.p075lx;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCreateTripRequestParams.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/TicketInfo;", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "count", "", AppsFlyerConstants.TRAVELER_COUNT, "promoId", "amount", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getCount", "()I", "getTravelerCount", "getPromoId", "getAmount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TicketInfo {

    @NotNull
    private final String amount;

    @NotNull
    private final String code;
    private final int count;
    private final String promoId;
    private final int travelerCount;

    public TicketInfo(@NotNull String code, int i14, int i15, String str, @NotNull String amount) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(amount, "amount");
        this.code = code;
        this.count = i14;
        this.travelerCount = i15;
        this.promoId = str;
        this.amount = amount;
    }

    public static /* synthetic */ TicketInfo copy$default(TicketInfo ticketInfo, String str, int i14, int i15, String str2, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = ticketInfo.code;
        }
        if ((i16 & 2) != 0) {
            i14 = ticketInfo.count;
        }
        if ((i16 & 4) != 0) {
            i15 = ticketInfo.travelerCount;
        }
        if ((i16 & 8) != 0) {
            str2 = ticketInfo.promoId;
        }
        if ((i16 & 16) != 0) {
            str3 = ticketInfo.amount;
        }
        String str4 = str3;
        int i17 = i15;
        return ticketInfo.copy(str, i14, i17, str2, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTravelerCount() {
        return this.travelerCount;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPromoId() {
        return this.promoId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final TicketInfo copy(@NotNull String code, int count, int travelerCount, String promoId, @NotNull String amount) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(amount, "amount");
        return new TicketInfo(code, count, travelerCount, promoId, amount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketInfo)) {
            return false;
        }
        TicketInfo ticketInfo = (TicketInfo) other;
        return Intrinsics.m123810e(this.code, ticketInfo.code) && this.count == ticketInfo.count && this.travelerCount == ticketInfo.travelerCount && Intrinsics.m123810e(this.promoId, ticketInfo.promoId) && Intrinsics.m123810e(this.amount, ticketInfo.amount);
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getPromoId() {
        return this.promoId;
    }

    public final int getTravelerCount() {
        return this.travelerCount;
    }

    public int hashCode() {
        int iHashCode = ((((this.code.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.travelerCount)) * 31;
        String str = this.promoId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.amount.hashCode();
    }

    @NotNull
    public String toString() {
        return "TicketInfo(code=" + this.code + ", count=" + this.count + ", travelerCount=" + this.travelerCount + ", promoId=" + this.promoId + ", amount=" + this.amount + ")";
    }
}
