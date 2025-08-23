package com.expedia.packages.shared.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingPathPrimers.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/shared/data/PropertyRoom;", "", "childAges", "", "", "numberOfAdults", "<init>", "(Ljava/util/List;I)V", "getChildAges", "()Ljava/util/List;", "getNumberOfAdults", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PropertyRoom {
    public static final int $stable = 8;

    @NotNull
    private final List<Integer> childAges;
    private final int numberOfAdults;

    public PropertyRoom(@NotNull List<Integer> childAges, int i14) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        this.childAges = childAges;
        this.numberOfAdults = i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PropertyRoom copy$default(PropertyRoom propertyRoom, List list, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = propertyRoom.childAges;
        }
        if ((i15 & 2) != 0) {
            i14 = propertyRoom.numberOfAdults;
        }
        return propertyRoom.copy(list, i14);
    }

    @NotNull
    public final List<Integer> component1() {
        return this.childAges;
    }

    /* renamed from: component2, reason: from getter */
    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    @NotNull
    public final PropertyRoom copy(@NotNull List<Integer> childAges, int numberOfAdults) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        return new PropertyRoom(childAges, numberOfAdults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyRoom)) {
            return false;
        }
        PropertyRoom propertyRoom = (PropertyRoom) other;
        return Intrinsics.m123810e(this.childAges, propertyRoom.childAges) && this.numberOfAdults == propertyRoom.numberOfAdults;
    }

    @NotNull
    public final List<Integer> getChildAges() {
        return this.childAges;
    }

    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    public int hashCode() {
        return (this.childAges.hashCode() * 31) + Integer.hashCode(this.numberOfAdults);
    }

    @NotNull
    public String toString() {
        return "PropertyRoom(childAges=" + this.childAges + ", numberOfAdults=" + this.numberOfAdults + ")";
    }
}
