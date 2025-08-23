package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellData.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/SegmentAttribute;", "", "bookingCode", "", "cabinCode", "isBasicEconomySegment", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getBookingCode", "()Ljava/lang/String;", "getCabinCode", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SegmentAttribute {

    @NotNull
    private final String bookingCode;

    @NotNull
    private final String cabinCode;
    private final boolean isBasicEconomySegment;

    public SegmentAttribute(@NotNull String bookingCode, @NotNull String cabinCode, boolean z14) {
        Intrinsics.checkNotNullParameter(bookingCode, "bookingCode");
        Intrinsics.checkNotNullParameter(cabinCode, "cabinCode");
        this.bookingCode = bookingCode;
        this.cabinCode = cabinCode;
        this.isBasicEconomySegment = z14;
    }

    public static /* synthetic */ SegmentAttribute copy$default(SegmentAttribute segmentAttribute, String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = segmentAttribute.bookingCode;
        }
        if ((i14 & 2) != 0) {
            str2 = segmentAttribute.cabinCode;
        }
        if ((i14 & 4) != 0) {
            z14 = segmentAttribute.isBasicEconomySegment;
        }
        return segmentAttribute.copy(str, str2, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBookingCode() {
        return this.bookingCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCabinCode() {
        return this.cabinCode;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsBasicEconomySegment() {
        return this.isBasicEconomySegment;
    }

    @NotNull
    public final SegmentAttribute copy(@NotNull String bookingCode, @NotNull String cabinCode, boolean isBasicEconomySegment) {
        Intrinsics.checkNotNullParameter(bookingCode, "bookingCode");
        Intrinsics.checkNotNullParameter(cabinCode, "cabinCode");
        return new SegmentAttribute(bookingCode, cabinCode, isBasicEconomySegment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentAttribute)) {
            return false;
        }
        SegmentAttribute segmentAttribute = (SegmentAttribute) other;
        return Intrinsics.m123810e(this.bookingCode, segmentAttribute.bookingCode) && Intrinsics.m123810e(this.cabinCode, segmentAttribute.cabinCode) && this.isBasicEconomySegment == segmentAttribute.isBasicEconomySegment;
    }

    @NotNull
    public final String getBookingCode() {
        return this.bookingCode;
    }

    @NotNull
    public final String getCabinCode() {
        return this.cabinCode;
    }

    public int hashCode() {
        return (((this.bookingCode.hashCode() * 31) + this.cabinCode.hashCode()) * 31) + Boolean.hashCode(this.isBasicEconomySegment);
    }

    public final boolean isBasicEconomySegment() {
        return this.isBasicEconomySegment;
    }

    @NotNull
    public String toString() {
        return "SegmentAttribute(bookingCode=" + this.bookingCode + ", cabinCode=" + this.cabinCode + ", isBasicEconomySegment=" + this.isBasicEconomySegment + ")";
    }
}
