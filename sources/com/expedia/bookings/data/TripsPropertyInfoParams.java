package com.expedia.bookings.data;

import com.expedia.bookings.apollographql.type.PropertyDateRangeInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPropertyInfoParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/TripsPropertyInfoParams;", "", "propertyId", "", "dateRangeInput", "Lcom/expedia/bookings/apollographql/type/PropertyDateRangeInput;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/PropertyDateRangeInput;)V", "getPropertyId", "()Ljava/lang/String;", "getDateRangeInput", "()Lcom/expedia/bookings/apollographql/type/PropertyDateRangeInput;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripsPropertyInfoParams {
    private final PropertyDateRangeInput dateRangeInput;

    @NotNull
    private final String propertyId;

    public TripsPropertyInfoParams(@NotNull String propertyId, PropertyDateRangeInput propertyDateRangeInput) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        this.propertyId = propertyId;
        this.dateRangeInput = propertyDateRangeInput;
    }

    public static /* synthetic */ TripsPropertyInfoParams copy$default(TripsPropertyInfoParams tripsPropertyInfoParams, String str, PropertyDateRangeInput propertyDateRangeInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsPropertyInfoParams.propertyId;
        }
        if ((i14 & 2) != 0) {
            propertyDateRangeInput = tripsPropertyInfoParams.dateRangeInput;
        }
        return tripsPropertyInfoParams.copy(str, propertyDateRangeInput);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    /* renamed from: component2, reason: from getter */
    public final PropertyDateRangeInput getDateRangeInput() {
        return this.dateRangeInput;
    }

    @NotNull
    public final TripsPropertyInfoParams copy(@NotNull String propertyId, PropertyDateRangeInput dateRangeInput) {
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        return new TripsPropertyInfoParams(propertyId, dateRangeInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPropertyInfoParams)) {
            return false;
        }
        TripsPropertyInfoParams tripsPropertyInfoParams = (TripsPropertyInfoParams) other;
        return Intrinsics.m123810e(this.propertyId, tripsPropertyInfoParams.propertyId) && Intrinsics.m123810e(this.dateRangeInput, tripsPropertyInfoParams.dateRangeInput);
    }

    public final PropertyDateRangeInput getDateRangeInput() {
        return this.dateRangeInput;
    }

    @NotNull
    public final String getPropertyId() {
        return this.propertyId;
    }

    public int hashCode() {
        int iHashCode = this.propertyId.hashCode() * 31;
        PropertyDateRangeInput propertyDateRangeInput = this.dateRangeInput;
        return iHashCode + (propertyDateRangeInput == null ? 0 : propertyDateRangeInput.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsPropertyInfoParams(propertyId=" + this.propertyId + ", dateRangeInput=" + this.dateRangeInput + ")";
    }
}
