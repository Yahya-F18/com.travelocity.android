package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Region.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/Region;", "Lma/m0;", "", "id", "name", "fullName", "Lcom/expedia/bookings/apollographql/fragment/Region$Coordinates;", "coordinates", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/Region$Coordinates;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/expedia/bookings/apollographql/fragment/Region$Coordinates;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/Region$Coordinates;)Lcom/expedia/bookings/apollographql/fragment/Region;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getName", "getFullName", "Lcom/expedia/bookings/apollographql/fragment/Region$Coordinates;", "getCoordinates", "Coordinates", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Region implements InterfaceC46486m0 {

    @NotNull
    private final Coordinates coordinates;

    @NotNull
    private final String fullName;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    /* compiled from: Region.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/Region$Coordinates;", "", "__typename", "", "coordinateObject", "Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;)V", "get__typename", "()Ljava/lang/String;", "getCoordinateObject", "()Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    public Region(@NotNull String id4, @NotNull String name, @NotNull String fullName, @NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        this.id = id4;
        this.name = name;
        this.fullName = fullName;
        this.coordinates = coordinates;
    }

    public static /* synthetic */ Region copy$default(Region region, String str, String str2, String str3, Coordinates coordinates, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = region.id;
        }
        if ((i14 & 2) != 0) {
            str2 = region.name;
        }
        if ((i14 & 4) != 0) {
            str3 = region.fullName;
        }
        if ((i14 & 8) != 0) {
            coordinates = region.coordinates;
        }
        return region.copy(str, str2, str3, coordinates);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final Region copy(@NotNull String id4, @NotNull String name, @NotNull String fullName, @NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        return new Region(id4, name, fullName, coordinates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Region)) {
            return false;
        }
        Region region = (Region) other;
        return Intrinsics.m123810e(this.id, region.id) && Intrinsics.m123810e(this.name, region.name) && Intrinsics.m123810e(this.fullName, region.fullName) && Intrinsics.m123810e(this.coordinates, region.coordinates);
    }

    @NotNull
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final String getFullName() {
        return this.fullName;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.fullName.hashCode()) * 31) + this.coordinates.hashCode();
    }

    @NotNull
    public String toString() {
        return "Region(id=" + this.id + ", name=" + this.name + ", fullName=" + this.fullName + ", coordinates=" + this.coordinates + ")";
    }
}
