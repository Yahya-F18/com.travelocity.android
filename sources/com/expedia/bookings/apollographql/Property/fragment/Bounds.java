package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.fragment.CoordinateObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bounds.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/Bounds;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Northeast;", "northeast", "Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Southwest;", "southwest", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Northeast;Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Southwest;)V", "component1", "()Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Northeast;", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Southwest;", "copy", "(Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Northeast;Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Southwest;)Lcom/expedia/bookings/apollographql/Property/fragment/Bounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Northeast;", "getNortheast", "Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Southwest;", "getSouthwest", "Northeast", "Southwest", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Bounds implements InterfaceC46486m0 {

    @NotNull
    private final Northeast northeast;

    @NotNull
    private final Southwest southwest;

    /* compiled from: Bounds.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Northeast;", "", "__typename", "", "coordinateObject", "Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;)V", "get__typename", "()Ljava/lang/String;", "getCoordinateObject", "()Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Northeast {

        @NotNull
        private final String __typename;

        @NotNull
        private final CoordinateObject coordinateObject;

        public Northeast(@NotNull String __typename, @NotNull CoordinateObject coordinateObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinateObject, "coordinateObject");
            this.__typename = __typename;
            this.coordinateObject = coordinateObject;
        }

        public static /* synthetic */ Northeast copy$default(Northeast northeast, String str, CoordinateObject coordinateObject, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = northeast.__typename;
            }
            if ((i14 & 2) != 0) {
                coordinateObject = northeast.coordinateObject;
            }
            return northeast.copy(str, coordinateObject);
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
        public final Northeast copy(@NotNull String __typename, @NotNull CoordinateObject coordinateObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinateObject, "coordinateObject");
            return new Northeast(__typename, coordinateObject);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Northeast)) {
                return false;
            }
            Northeast northeast = (Northeast) other;
            return Intrinsics.m123810e(this.__typename, northeast.__typename) && Intrinsics.m123810e(this.coordinateObject, northeast.coordinateObject);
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
            return "Northeast(__typename=" + this.__typename + ", coordinateObject=" + this.coordinateObject + ")";
        }
    }

    /* compiled from: Bounds.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/Bounds$Southwest;", "", "__typename", "", "coordinateObject", "Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;)V", "get__typename", "()Ljava/lang/String;", "getCoordinateObject", "()Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Southwest {

        @NotNull
        private final String __typename;

        @NotNull
        private final CoordinateObject coordinateObject;

        public Southwest(@NotNull String __typename, @NotNull CoordinateObject coordinateObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinateObject, "coordinateObject");
            this.__typename = __typename;
            this.coordinateObject = coordinateObject;
        }

        public static /* synthetic */ Southwest copy$default(Southwest southwest, String str, CoordinateObject coordinateObject, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = southwest.__typename;
            }
            if ((i14 & 2) != 0) {
                coordinateObject = southwest.coordinateObject;
            }
            return southwest.copy(str, coordinateObject);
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
        public final Southwest copy(@NotNull String __typename, @NotNull CoordinateObject coordinateObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinateObject, "coordinateObject");
            return new Southwest(__typename, coordinateObject);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Southwest)) {
                return false;
            }
            Southwest southwest = (Southwest) other;
            return Intrinsics.m123810e(this.__typename, southwest.__typename) && Intrinsics.m123810e(this.coordinateObject, southwest.coordinateObject);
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
            return "Southwest(__typename=" + this.__typename + ", coordinateObject=" + this.coordinateObject + ")";
        }
    }

    public Bounds(@NotNull Northeast northeast, @NotNull Southwest southwest) {
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        this.northeast = northeast;
        this.southwest = southwest;
    }

    public static /* synthetic */ Bounds copy$default(Bounds bounds, Northeast northeast, Southwest southwest, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            northeast = bounds.northeast;
        }
        if ((i14 & 2) != 0) {
            southwest = bounds.southwest;
        }
        return bounds.copy(northeast, southwest);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Northeast getNortheast() {
        return this.northeast;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Southwest getSouthwest() {
        return this.southwest;
    }

    @NotNull
    public final Bounds copy(@NotNull Northeast northeast, @NotNull Southwest southwest) {
        Intrinsics.checkNotNullParameter(northeast, "northeast");
        Intrinsics.checkNotNullParameter(southwest, "southwest");
        return new Bounds(northeast, southwest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Bounds)) {
            return false;
        }
        Bounds bounds = (Bounds) other;
        return Intrinsics.m123810e(this.northeast, bounds.northeast) && Intrinsics.m123810e(this.southwest, bounds.southwest);
    }

    @NotNull
    public final Northeast getNortheast() {
        return this.northeast;
    }

    @NotNull
    public final Southwest getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        return (this.northeast.hashCode() * 31) + this.southwest.hashCode();
    }

    @NotNull
    public String toString() {
        return "Bounds(northeast=" + this.northeast + ", southwest=" + this.southwest + ")";
    }
}
