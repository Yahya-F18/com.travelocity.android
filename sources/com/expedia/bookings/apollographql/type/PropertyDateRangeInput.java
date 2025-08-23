package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyDateRangeInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PropertyDateRangeInput;", "", "checkInDate", "Lcom/expedia/bookings/apollographql/type/DateInput;", "checkOutDate", "<init>", "(Lcom/expedia/bookings/apollographql/type/DateInput;Lcom/expedia/bookings/apollographql/type/DateInput;)V", "getCheckInDate", "()Lcom/expedia/bookings/apollographql/type/DateInput;", "getCheckOutDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyDateRangeInput {

    @NotNull
    private final DateInput checkInDate;

    @NotNull
    private final DateInput checkOutDate;

    public PropertyDateRangeInput(@NotNull DateInput checkInDate, @NotNull DateInput checkOutDate) {
        Intrinsics.checkNotNullParameter(checkInDate, "checkInDate");
        Intrinsics.checkNotNullParameter(checkOutDate, "checkOutDate");
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public static /* synthetic */ PropertyDateRangeInput copy$default(PropertyDateRangeInput propertyDateRangeInput, DateInput dateInput, DateInput dateInput2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateInput = propertyDateRangeInput.checkInDate;
        }
        if ((i14 & 2) != 0) {
            dateInput2 = propertyDateRangeInput.checkOutDate;
        }
        return propertyDateRangeInput.copy(dateInput, dateInput2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DateInput getCheckInDate() {
        return this.checkInDate;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DateInput getCheckOutDate() {
        return this.checkOutDate;
    }

    @NotNull
    public final PropertyDateRangeInput copy(@NotNull DateInput checkInDate, @NotNull DateInput checkOutDate) {
        Intrinsics.checkNotNullParameter(checkInDate, "checkInDate");
        Intrinsics.checkNotNullParameter(checkOutDate, "checkOutDate");
        return new PropertyDateRangeInput(checkInDate, checkOutDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyDateRangeInput)) {
            return false;
        }
        PropertyDateRangeInput propertyDateRangeInput = (PropertyDateRangeInput) other;
        return Intrinsics.m123810e(this.checkInDate, propertyDateRangeInput.checkInDate) && Intrinsics.m123810e(this.checkOutDate, propertyDateRangeInput.checkOutDate);
    }

    @NotNull
    public final DateInput getCheckInDate() {
        return this.checkInDate;
    }

    @NotNull
    public final DateInput getCheckOutDate() {
        return this.checkOutDate;
    }

    public int hashCode() {
        return (this.checkInDate.hashCode() * 31) + this.checkOutDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyDateRangeInput(checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ")";
    }
}
