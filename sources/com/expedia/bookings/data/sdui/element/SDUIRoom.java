package com.expedia.bookings.data.sdui.element;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIRoom;", "", "adults", "", "children", "", "<init>", "(ILjava/util/List;)V", "getAdults", "()I", "getChildren", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIRoom {
    private final int adults;

    @NotNull
    private final List<Integer> children;

    public SDUIRoom(int i14, @NotNull List<Integer> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.adults = i14;
        this.children = children;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIRoom copy$default(SDUIRoom sDUIRoom, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = sDUIRoom.adults;
        }
        if ((i15 & 2) != 0) {
            list = sDUIRoom.children;
        }
        return sDUIRoom.copy(i14, list);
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
    public final SDUIRoom copy(int adults, @NotNull List<Integer> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new SDUIRoom(adults, children);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIRoom)) {
            return false;
        }
        SDUIRoom sDUIRoom = (SDUIRoom) other;
        return this.adults == sDUIRoom.adults && Intrinsics.m123810e(this.children, sDUIRoom.children);
    }

    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    public int hashCode() {
        return (Integer.hashCode(this.adults) * 31) + this.children.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIRoom(adults=" + this.adults + ", children=" + this.children + ")";
    }
}
