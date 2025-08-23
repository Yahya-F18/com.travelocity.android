package com.expedia.bookings.data.hotels;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Hotel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u001b\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0007HÆ\u0003JU\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/RoomParamsData;", "", "adults", "", "children", "", "multiRoomAdults", "", "multiRoomChildren", "<init>", "(ILjava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getAdults", "()I", "getChildren", "()Ljava/util/List;", "getMultiRoomAdults", "()Ljava/util/Map;", "getMultiRoomChildren", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RoomParamsData {
    private final int adults;

    @NotNull
    private final List<Integer> children;

    @NotNull
    private final Map<Integer, Integer> multiRoomAdults;

    @NotNull
    private final Map<Integer, List<Integer>> multiRoomChildren;

    /* JADX WARN: Multi-variable type inference failed */
    public RoomParamsData(int i14, @NotNull List<Integer> children, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        this.adults = i14;
        this.children = children;
        this.multiRoomAdults = multiRoomAdults;
        this.multiRoomChildren = multiRoomChildren;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoomParamsData copy$default(RoomParamsData roomParamsData, int i14, List list, Map map, Map map2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = roomParamsData.adults;
        }
        if ((i15 & 2) != 0) {
            list = roomParamsData.children;
        }
        if ((i15 & 4) != 0) {
            map = roomParamsData.multiRoomAdults;
        }
        if ((i15 & 8) != 0) {
            map2 = roomParamsData.multiRoomChildren;
        }
        return roomParamsData.copy(i14, list, map, map2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.children;
    }

    @NotNull
    public final Map<Integer, Integer> component3() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> component4() {
        return this.multiRoomChildren;
    }

    @NotNull
    public final RoomParamsData copy(int adults, @NotNull List<Integer> children, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        return new RoomParamsData(adults, children, multiRoomAdults, multiRoomChildren);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomParamsData)) {
            return false;
        }
        RoomParamsData roomParamsData = (RoomParamsData) other;
        return this.adults == roomParamsData.adults && Intrinsics.m123810e(this.children, roomParamsData.children) && Intrinsics.m123810e(this.multiRoomAdults, roomParamsData.multiRoomAdults) && Intrinsics.m123810e(this.multiRoomChildren, roomParamsData.multiRoomChildren);
    }

    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    @NotNull
    public final Map<Integer, Integer> getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getMultiRoomChildren() {
        return this.multiRoomChildren;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.adults) * 31) + this.children.hashCode()) * 31) + this.multiRoomAdults.hashCode()) * 31) + this.multiRoomChildren.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoomParamsData(adults=" + this.adults + ", children=" + this.children + ", multiRoomAdults=" + this.multiRoomAdults + ", multiRoomChildren=" + this.multiRoomChildren + ")";
    }
}
