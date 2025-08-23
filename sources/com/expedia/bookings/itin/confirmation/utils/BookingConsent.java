package com.expedia.bookings.itin.confirmation.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCheckoutUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/BookingConsent;", "", "totalPrice", "", "isBookingFlipped", "", "orderId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getTotalPrice", "()Ljava/lang/String;", "()Z", "getOrderId", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BookingConsent {
    public static final int $stable = 0;
    private final boolean isBookingFlipped;
    private final String orderId;
    private final String totalPrice;

    public BookingConsent() {
        this(null, false, null, 7, null);
    }

    public static /* synthetic */ BookingConsent copy$default(BookingConsent bookingConsent, String str, boolean z14, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bookingConsent.totalPrice;
        }
        if ((i14 & 2) != 0) {
            z14 = bookingConsent.isBookingFlipped;
        }
        if ((i14 & 4) != 0) {
            str2 = bookingConsent.orderId;
        }
        return bookingConsent.copy(str, z14, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsBookingFlipped() {
        return this.isBookingFlipped;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final BookingConsent copy(String totalPrice, boolean isBookingFlipped, String orderId) {
        return new BookingConsent(totalPrice, isBookingFlipped, orderId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingConsent)) {
            return false;
        }
        BookingConsent bookingConsent = (BookingConsent) other;
        return Intrinsics.m123810e(this.totalPrice, bookingConsent.totalPrice) && this.isBookingFlipped == bookingConsent.isBookingFlipped && Intrinsics.m123810e(this.orderId, bookingConsent.orderId);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        String str = this.totalPrice;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isBookingFlipped)) * 31;
        String str2 = this.orderId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isBookingFlipped() {
        return this.isBookingFlipped;
    }

    @NotNull
    public String toString() {
        return "BookingConsent(totalPrice=" + this.totalPrice + ", isBookingFlipped=" + this.isBookingFlipped + ", orderId=" + this.orderId + ")";
    }

    public BookingConsent(String str, boolean z14, String str2) {
        this.totalPrice = str;
        this.isBookingFlipped = z14;
        this.orderId = str2;
    }

    public /* synthetic */ BookingConsent(String str, boolean z14, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? "" : str2);
    }
}
