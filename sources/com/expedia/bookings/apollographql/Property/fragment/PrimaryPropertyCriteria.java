package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.fragment.CoordinateObject;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryPropertyCriteria.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001d\u001e\u001fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Destination;", "destination", "Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$DateRange;", "dateRange", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Destination;Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$DateRange;)V", "component1", "()Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Destination;", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$DateRange;", "copy", "(Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Destination;Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$DateRange;)Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Destination;", "getDestination", "Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$DateRange;", "getDateRange", "Destination", "DateRange", "Coordinates", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PrimaryPropertyCriteria implements InterfaceC46486m0 {
    private final DateRange dateRange;

    @NotNull
    private final Destination destination;

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Coordinates;", "", "__typename", "", "coordinateObject", "Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;)V", "get__typename", "()Ljava/lang/String;", "getCoordinateObject", "()Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Coordinates {

        @NotNull
        private final String __typename;

        @NotNull
        private final CoordinateObject coordinateObject;

        public Coordinates(@NotNull String __typename, @NotNull CoordinateObject coordinateObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinateObject, "coordinateObject");
            this.__typename = __typename;
            this.coordinateObject = coordinateObject;
        }

        public static /* synthetic */ Coordinates copy$default(Coordinates coordinates, String str, CoordinateObject coordinateObject, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = coordinates.__typename;
            }
            if ((i14 & 2) != 0) {
                coordinateObject = coordinates.coordinateObject;
            }
            return coordinates.copy(str, coordinateObject);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final CoordinateObject getCoordinateObject() {
            return this.coordinateObject;
        }

        @NotNull
        public final Coordinates copy(@NotNull String __typename, @NotNull CoordinateObject coordinateObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinateObject, "coordinateObject");
            return new Coordinates(__typename, coordinateObject);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinates)) {
                return false;
            }
            Coordinates coordinates = (Coordinates) other;
            return Intrinsics.m123810e(this.__typename, coordinates.__typename) && Intrinsics.m123810e(this.coordinateObject, coordinates.coordinateObject);
        }

        @NotNull
        public final CoordinateObject getCoordinateObject() {
            return this.coordinateObject;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinateObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "Coordinates(__typename=" + this.__typename + ", coordinateObject=" + this.coordinateObject + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$DateRange;", "", "__typename", "", "propertyDateRange", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange;)V", "get__typename", "()Ljava/lang/String;", "getPropertyDateRange", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyDateRange;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DateRange {

        @NotNull
        private final String __typename;

        @NotNull
        private final PropertyDateRange propertyDateRange;

        public DateRange(@NotNull String __typename, @NotNull PropertyDateRange propertyDateRange) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyDateRange, "propertyDateRange");
            this.__typename = __typename;
            this.propertyDateRange = propertyDateRange;
        }

        public static /* synthetic */ DateRange copy$default(DateRange dateRange, String str, PropertyDateRange propertyDateRange, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = dateRange.__typename;
            }
            if ((i14 & 2) != 0) {
                propertyDateRange = dateRange.propertyDateRange;
            }
            return dateRange.copy(str, propertyDateRange);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PropertyDateRange getPropertyDateRange() {
            return this.propertyDateRange;
        }

        @NotNull
        public final DateRange copy(@NotNull String __typename, @NotNull PropertyDateRange propertyDateRange) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyDateRange, "propertyDateRange");
            return new DateRange(__typename, propertyDateRange);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateRange)) {
                return false;
            }
            DateRange dateRange = (DateRange) other;
            return Intrinsics.m123810e(this.__typename, dateRange.__typename) && Intrinsics.m123810e(this.propertyDateRange, dateRange.propertyDateRange);
        }

        @NotNull
        public final PropertyDateRange getPropertyDateRange() {
            return this.propertyDateRange;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyDateRange.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateRange(__typename=" + this.__typename + ", propertyDateRange=" + this.propertyDateRange + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Destination;", "", "regionId", "", "regionName", PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER, "coordinates", "Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Coordinates;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Coordinates;)V", "getRegionId", "()Ljava/lang/String;", "getRegionName", "getPinnedPropertyId", "getCoordinates", "()Lcom/expedia/bookings/apollographql/Property/fragment/PrimaryPropertyCriteria$Coordinates;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Destination {
        private final Coordinates coordinates;
        private final String pinnedPropertyId;
        private final String regionId;
        private final String regionName;

        public Destination(String str, String str2, String str3, Coordinates coordinates) {
            this.regionId = str;
            this.regionName = str2;
            this.pinnedPropertyId = str3;
            this.coordinates = coordinates;
        }

        public static /* synthetic */ Destination copy$default(Destination destination, String str, String str2, String str3, Coordinates coordinates, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = destination.regionId;
            }
            if ((i14 & 2) != 0) {
                str2 = destination.regionName;
            }
            if ((i14 & 4) != 0) {
                str3 = destination.pinnedPropertyId;
            }
            if ((i14 & 8) != 0) {
                coordinates = destination.coordinates;
            }
            return destination.copy(str, str2, str3, coordinates);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPinnedPropertyId() {
            return this.pinnedPropertyId;
        }

        /* renamed from: component4, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
        }

        @NotNull
        public final Destination copy(String regionId, String regionName, String pinnedPropertyId, Coordinates coordinates) {
            return new Destination(regionId, regionName, pinnedPropertyId, coordinates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Destination)) {
                return false;
            }
            Destination destination = (Destination) other;
            return Intrinsics.m123810e(this.regionId, destination.regionId) && Intrinsics.m123810e(this.regionName, destination.regionName) && Intrinsics.m123810e(this.pinnedPropertyId, destination.pinnedPropertyId) && Intrinsics.m123810e(this.coordinates, destination.coordinates);
        }

        public final Coordinates getCoordinates() {
            return this.coordinates;
        }

        public final String getPinnedPropertyId() {
            return this.pinnedPropertyId;
        }

        public final String getRegionId() {
            return this.regionId;
        }

        public final String getRegionName() {
            return this.regionName;
        }

        public int hashCode() {
            String str = this.regionId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.regionName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.pinnedPropertyId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Coordinates coordinates = this.coordinates;
            return iHashCode3 + (coordinates != null ? coordinates.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Destination(regionId=" + this.regionId + ", regionName=" + this.regionName + ", pinnedPropertyId=" + this.pinnedPropertyId + ", coordinates=" + this.coordinates + ")";
        }
    }

    public PrimaryPropertyCriteria(@NotNull Destination destination, DateRange dateRange) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.destination = destination;
        this.dateRange = dateRange;
    }

    public static /* synthetic */ PrimaryPropertyCriteria copy$default(PrimaryPropertyCriteria primaryPropertyCriteria, Destination destination, DateRange dateRange, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            destination = primaryPropertyCriteria.destination;
        }
        if ((i14 & 2) != 0) {
            dateRange = primaryPropertyCriteria.dateRange;
        }
        return primaryPropertyCriteria.copy(destination, dateRange);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Destination getDestination() {
        return this.destination;
    }

    /* renamed from: component2, reason: from getter */
    public final DateRange getDateRange() {
        return this.dateRange;
    }

    @NotNull
    public final PrimaryPropertyCriteria copy(@NotNull Destination destination, DateRange dateRange) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new PrimaryPropertyCriteria(destination, dateRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryPropertyCriteria)) {
            return false;
        }
        PrimaryPropertyCriteria primaryPropertyCriteria = (PrimaryPropertyCriteria) other;
        return Intrinsics.m123810e(this.destination, primaryPropertyCriteria.destination) && Intrinsics.m123810e(this.dateRange, primaryPropertyCriteria.dateRange);
    }

    public final DateRange getDateRange() {
        return this.dateRange;
    }

    @NotNull
    public final Destination getDestination() {
        return this.destination;
    }

    public int hashCode() {
        int iHashCode = this.destination.hashCode() * 31;
        DateRange dateRange = this.dateRange;
        return iHashCode + (dateRange == null ? 0 : dateRange.hashCode());
    }

    @NotNull
    public String toString() {
        return "PrimaryPropertyCriteria(destination=" + this.destination + ", dateRange=" + this.dateRange + ")";
    }
}
