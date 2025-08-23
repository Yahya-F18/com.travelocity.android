package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.fragment.DateFields;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyDateRange.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckInDate;", "checkInDate", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckOutDate;", "checkOutDate", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckInDate;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckOutDate;)V", "component1", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckInDate;", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckOutDate;", "copy", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckInDate;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckOutDate;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckInDate;", "getCheckInDate", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckOutDate;", "getCheckOutDate", "CheckInDate", "CheckOutDate", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyDateRange implements InterfaceC46486m0 {

    @NotNull
    private final CheckInDate checkInDate;

    @NotNull
    private final CheckOutDate checkOutDate;

    /* compiled from: PropertyDateRange.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckInDate;", "", "__typename", "", "dateFields", "Lcom/expedia/bookings/apollographql/fragment/DateFields;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/DateFields;)V", "get__typename", "()Ljava/lang/String;", "getDateFields", "()Lcom/expedia/bookings/apollographql/fragment/DateFields;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckInDate {

        @NotNull
        private final String __typename;

        @NotNull
        private final DateFields dateFields;

        public CheckInDate(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            this.__typename = __typename;
            this.dateFields = dateFields;
        }

        public static /* synthetic */ CheckInDate copy$default(CheckInDate checkInDate, String str, DateFields dateFields, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = checkInDate.__typename;
            }
            if ((i14 & 2) != 0) {
                dateFields = checkInDate.dateFields;
            }
            return checkInDate.copy(str, dateFields);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final CheckInDate copy(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            return new CheckInDate(__typename, dateFields);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInDate)) {
                return false;
            }
            CheckInDate checkInDate = (CheckInDate) other;
            return Intrinsics.m123810e(this.__typename, checkInDate.__typename) && Intrinsics.m123810e(this.dateFields, checkInDate.dateFields);
        }

        @NotNull
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateFields.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckInDate(__typename=" + this.__typename + ", dateFields=" + this.dateFields + ")";
        }
    }

    /* compiled from: PropertyDateRange.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange$CheckOutDate;", "", "__typename", "", "dateFields", "Lcom/expedia/bookings/apollographql/fragment/DateFields;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/DateFields;)V", "get__typename", "()Ljava/lang/String;", "getDateFields", "()Lcom/expedia/bookings/apollographql/fragment/DateFields;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CheckOutDate {

        @NotNull
        private final String __typename;

        @NotNull
        private final DateFields dateFields;

        public CheckOutDate(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            this.__typename = __typename;
            this.dateFields = dateFields;
        }

        public static /* synthetic */ CheckOutDate copy$default(CheckOutDate checkOutDate, String str, DateFields dateFields, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = checkOutDate.__typename;
            }
            if ((i14 & 2) != 0) {
                dateFields = checkOutDate.dateFields;
            }
            return checkOutDate.copy(str, dateFields);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final CheckOutDate copy(@NotNull String __typename, @NotNull DateFields dateFields) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(dateFields, "dateFields");
            return new CheckOutDate(__typename, dateFields);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckOutDate)) {
                return false;
            }
            CheckOutDate checkOutDate = (CheckOutDate) other;
            return Intrinsics.m123810e(this.__typename, checkOutDate.__typename) && Intrinsics.m123810e(this.dateFields, checkOutDate.dateFields);
        }

        @NotNull
        public final DateFields getDateFields() {
            return this.dateFields;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.dateFields.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckOutDate(__typename=" + this.__typename + ", dateFields=" + this.dateFields + ")";
        }
    }

    public PropertyDateRange(@NotNull CheckInDate checkInDate, @NotNull CheckOutDate checkOutDate) {
        Intrinsics.checkNotNullParameter(checkInDate, "checkInDate");
        Intrinsics.checkNotNullParameter(checkOutDate, "checkOutDate");
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public static /* synthetic */ PropertyDateRange copy$default(PropertyDateRange propertyDateRange, CheckInDate checkInDate, CheckOutDate checkOutDate, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            checkInDate = propertyDateRange.checkInDate;
        }
        if ((i14 & 2) != 0) {
            checkOutDate = propertyDateRange.checkOutDate;
        }
        return propertyDateRange.copy(checkInDate, checkOutDate);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CheckInDate getCheckInDate() {
        return this.checkInDate;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CheckOutDate getCheckOutDate() {
        return this.checkOutDate;
    }

    @NotNull
    public final PropertyDateRange copy(@NotNull CheckInDate checkInDate, @NotNull CheckOutDate checkOutDate) {
        Intrinsics.checkNotNullParameter(checkInDate, "checkInDate");
        Intrinsics.checkNotNullParameter(checkOutDate, "checkOutDate");
        return new PropertyDateRange(checkInDate, checkOutDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyDateRange)) {
            return false;
        }
        PropertyDateRange propertyDateRange = (PropertyDateRange) other;
        return Intrinsics.m123810e(this.checkInDate, propertyDateRange.checkInDate) && Intrinsics.m123810e(this.checkOutDate, propertyDateRange.checkOutDate);
    }

    @NotNull
    public final CheckInDate getCheckInDate() {
        return this.checkInDate;
    }

    @NotNull
    public final CheckOutDate getCheckOutDate() {
        return this.checkOutDate;
    }

    public int hashCode() {
        return (this.checkInDate.hashCode() * 31) + this.checkOutDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyDateRange(checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ")";
    }
}
