package p364jz;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.jc0;
import md0.k10;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryPropertyCriteria.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001:\n\u0018\" '\u001a$()\u001c\u001eB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006*"}, m122960d2 = {"Ljz/a;", "Lma/m0;", "Ljz/a$d;", "destination", "Ljz/a$c;", "dateRange", "Ljz/a$f;", "flexSearchCriteria", "", "Ljz/a$h;", ShareLogConstants.ROOMS, "<init>", "(Ljz/a$d;Ljz/a$c;Ljz/a$f;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljz/a$d;", "b", "()Ljz/a$d;", "e", "Ljz/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljz/a$c;", PhoneLaunchActivity.TAG, "Ljz/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljz/a$f;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "i", "j", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jz.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PrimaryPropertyCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Destination destination;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DateRange dateRange;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlexSearchCriteria flexSearchCriteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Room> rooms;

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\n¨\u0006\u0011"}, m122960d2 = {"Ljz/a$a;", "", "", "age", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$a, reason: from toString */
    public static final /* data */ class Child {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int age;

        public Child(int i14) {
            this.age = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getAge() {
            return this.age;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Child) && this.age == ((Child) other).age;
        }

        public int hashCode() {
            return Integer.hashCode(this.age);
        }

        @NotNull
        public String toString() {
            return "Child(age=" + this.age + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljz/a$b;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$b, reason: from toString */
    public static final /* data */ class Coordinates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.Coordinates coordinates;

        public Coordinates(@NotNull String __typename, @NotNull p813zj.Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.Coordinates getCoordinates() {
            return this.coordinates;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinates)) {
                return false;
            }
            Coordinates coordinates = (Coordinates) other;
            return Intrinsics.m123810e(this.__typename, coordinates.__typename) && Intrinsics.m123810e(this.coordinates, coordinates.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Coordinates(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljz/a$c;", "", "", "__typename", "Ljz/m;", "propertyDateRange", "<init>", "(Ljava/lang/String;Ljz/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljz/m;", "()Ljz/m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$c, reason: from toString */
    public static final /* data */ class DateRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyDateRange propertyDateRange;

        public DateRange(@NotNull String __typename, @NotNull PropertyDateRange propertyDateRange) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyDateRange, "propertyDateRange");
            this.__typename = __typename;
            this.propertyDateRange = propertyDateRange;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyDateRange getPropertyDateRange() {
            return this.propertyDateRange;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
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

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyDateRange.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateRange(__typename=" + this.__typename + ", propertyDateRange=" + this.propertyDateRange + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ljz/a$d;", "", "", "regionId", "regionName", PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER, "Ljz/a$b;", "coordinates", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljz/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Ljz/a$b;", "()Ljz/a$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$d, reason: from toString */
    public static final /* data */ class Destination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String regionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String regionName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String pinnedPropertyId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Coordinates coordinates;

        public Destination(String str, String str2, String str3, Coordinates coordinates) {
            this.regionId = str;
            this.regionName = str2;
            this.pinnedPropertyId = str3;
            this.coordinates = coordinates;
        }

        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
        }

        /* renamed from: b, reason: from getter */
        public final String getPinnedPropertyId() {
            return this.pinnedPropertyId;
        }

        /* renamed from: c, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        /* renamed from: d, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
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

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljz/a$e;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$e, reason: from toString */
    public static final /* data */ class End {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public End(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof End)) {
                return false;
            }
            End end = (End) other;
            return Intrinsics.m123810e(this.__typename, end.__typename) && Intrinsics.m123810e(this.date, end.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "End(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Ljz/a$f;", "", "", "Ljz/a$g;", ShoppingDeeplinkValues.PARAMS_FLEXIBILITY, "", ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT, "Ljz/a$i;", ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$f, reason: from toString */
    public static final /* data */ class FlexSearchCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flexibility> flexibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> flexibleSearchRequirement;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<SearchRange> searchRange;

        public FlexSearchCriteria(List<Flexibility> list, List<String> list2, List<SearchRange> list3) {
            this.flexibility = list;
            this.flexibleSearchRequirement = list2;
            this.searchRange = list3;
        }

        /* renamed from: a */
        public final List<Flexibility> m115018a() {
            return this.flexibility;
        }

        /* renamed from: b */
        public final List<String> m115019b() {
            return this.flexibleSearchRequirement;
        }

        /* renamed from: c */
        public final List<SearchRange> m115020c() {
            return this.searchRange;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlexSearchCriteria)) {
                return false;
            }
            FlexSearchCriteria flexSearchCriteria = (FlexSearchCriteria) other;
            return Intrinsics.m123810e(this.flexibility, flexSearchCriteria.flexibility) && Intrinsics.m123810e(this.flexibleSearchRequirement, flexSearchCriteria.flexibleSearchRequirement) && Intrinsics.m123810e(this.searchRange, flexSearchCriteria.searchRange);
        }

        public int hashCode() {
            List<Flexibility> list = this.flexibility;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.flexibleSearchRequirement;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<SearchRange> list3 = this.searchRange;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FlexSearchCriteria(flexibility=" + this.flexibility + ", flexibleSearchRequirement=" + this.flexibleSearchRequirement + ", searchRange=" + this.searchRange + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljz/a$g;", "", "Lmd0/k10;", "bound", "", "length", "Lmd0/jc0;", "unit", "<init>", "(Lmd0/k10;ILmd0/jc0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/k10;", "()Lmd0/k10;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/jc0;", "()Lmd0/jc0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$g, reason: from toString */
    public static final /* data */ class Flexibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final k10 bound;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int length;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final jc0 unit;

        public Flexibility(k10 k10Var, int i14, @NotNull jc0 unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.bound = k10Var;
            this.length = i14;
            this.unit = unit;
        }

        /* renamed from: a, reason: from getter */
        public final k10 getBound() {
            return this.bound;
        }

        /* renamed from: b, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final jc0 getUnit() {
            return this.unit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flexibility)) {
                return false;
            }
            Flexibility flexibility = (Flexibility) other;
            return this.bound == flexibility.bound && this.length == flexibility.length && this.unit == flexibility.unit;
        }

        public int hashCode() {
            k10 k10Var = this.bound;
            return ((((k10Var == null ? 0 : k10Var.hashCode()) * 31) + Integer.hashCode(this.length)) * 31) + this.unit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flexibility(bound=" + this.bound + ", length=" + this.length + ", unit=" + this.unit + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ljz/a$h;", "", "", "adults", "", "Ljz/a$a;", "children", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$h, reason: from toString */
    public static final /* data */ class Room {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int adults;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Child> children;

        public Room(int i14, List<Child> list) {
            this.adults = i14;
            this.children = list;
        }

        /* renamed from: a, reason: from getter */
        public final int getAdults() {
            return this.adults;
        }

        /* renamed from: b */
        public final List<Child> m115025b() {
            return this.children;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Room)) {
                return false;
            }
            Room room = (Room) other;
            return this.adults == room.adults && Intrinsics.m123810e(this.children, room.children);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.adults) * 31;
            List<Child> list = this.children;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Room(adults=" + this.adults + ", children=" + this.children + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljz/a$i;", "", "Ljz/a$j;", "start", "Ljz/a$e;", "end", "<init>", "(Ljz/a$j;Ljz/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljz/a$j;", "b", "()Ljz/a$j;", "Ljz/a$e;", "()Ljz/a$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$i, reason: from toString */
    public static final /* data */ class SearchRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Start start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final End end;

        public SearchRange(@NotNull Start start, @NotNull End end) {
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            this.start = start;
            this.end = end;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final End getEnd() {
            return this.end;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Start getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchRange)) {
                return false;
            }
            SearchRange searchRange = (SearchRange) other;
            return Intrinsics.m123810e(this.start, searchRange.start) && Intrinsics.m123810e(this.end, searchRange.end);
        }

        public int hashCode() {
            return (this.start.hashCode() * 31) + this.end.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchRange(start=" + this.start + ", end=" + this.end + ")";
        }
    }

    /* compiled from: PrimaryPropertyCriteria.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljz/a$j;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jz.a$j, reason: from toString */
    public static final /* data */ class Start {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public Start(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Start)) {
                return false;
            }
            Start start = (Start) other;
            return Intrinsics.m123810e(this.__typename, start.__typename) && Intrinsics.m123810e(this.date, start.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "Start(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    public PrimaryPropertyCriteria(@NotNull Destination destination, DateRange dateRange, FlexSearchCriteria flexSearchCriteria, @NotNull List<Room> rooms) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.destination = destination;
        this.dateRange = dateRange;
        this.flexSearchCriteria = flexSearchCriteria;
        this.rooms = rooms;
    }

    /* renamed from: a, reason: from getter */
    public final DateRange getDateRange() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Destination getDestination() {
        return this.destination;
    }

    /* renamed from: c, reason: from getter */
    public final FlexSearchCriteria getFlexSearchCriteria() {
        return this.flexSearchCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final List<Room> m115006d() {
        return this.rooms;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryPropertyCriteria)) {
            return false;
        }
        PrimaryPropertyCriteria primaryPropertyCriteria = (PrimaryPropertyCriteria) other;
        return Intrinsics.m123810e(this.destination, primaryPropertyCriteria.destination) && Intrinsics.m123810e(this.dateRange, primaryPropertyCriteria.dateRange) && Intrinsics.m123810e(this.flexSearchCriteria, primaryPropertyCriteria.flexSearchCriteria) && Intrinsics.m123810e(this.rooms, primaryPropertyCriteria.rooms);
    }

    public int hashCode() {
        int iHashCode = this.destination.hashCode() * 31;
        DateRange dateRange = this.dateRange;
        int iHashCode2 = (iHashCode + (dateRange == null ? 0 : dateRange.hashCode())) * 31;
        FlexSearchCriteria flexSearchCriteria = this.flexSearchCriteria;
        return ((iHashCode2 + (flexSearchCriteria != null ? flexSearchCriteria.hashCode() : 0)) * 31) + this.rooms.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryPropertyCriteria(destination=" + this.destination + ", dateRange=" + this.dateRange + ", flexSearchCriteria=" + this.flexSearchCriteria + ", rooms=" + this.rooms + ")";
    }
}
