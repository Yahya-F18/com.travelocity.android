package com.expedia.bookings.data.packages;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemDetailsBodyModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/MultiItemApiDetailsRoom;", "", "adultCount", "", "childAges", "", "<init>", "(ILjava/util/List;)V", "getAdultCount", "()I", "getChildAges", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MultiItemApiDetailsRoom {
    private final int adultCount;
    private final List<Integer> childAges;

    public MultiItemApiDetailsRoom(int i14, List<Integer> list) {
        this.adultCount = i14;
        this.childAges = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiItemApiDetailsRoom copy$default(MultiItemApiDetailsRoom multiItemApiDetailsRoom, int i14, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = multiItemApiDetailsRoom.adultCount;
        }
        if ((i15 & 2) != 0) {
            list = multiItemApiDetailsRoom.childAges;
        }
        return multiItemApiDetailsRoom.copy(i14, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAdultCount() {
        return this.adultCount;
    }

    public final List<Integer> component2() {
        return this.childAges;
    }

    @NotNull
    public final MultiItemApiDetailsRoom copy(int adultCount, List<Integer> childAges) {
        return new MultiItemApiDetailsRoom(adultCount, childAges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemApiDetailsRoom)) {
            return false;
        }
        MultiItemApiDetailsRoom multiItemApiDetailsRoom = (MultiItemApiDetailsRoom) other;
        return this.adultCount == multiItemApiDetailsRoom.adultCount && Intrinsics.m123810e(this.childAges, multiItemApiDetailsRoom.childAges);
    }

    public final int getAdultCount() {
        return this.adultCount;
    }

    public final List<Integer> getChildAges() {
        return this.childAges;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.adultCount) * 31;
        List<Integer> list = this.childAges;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "MultiItemApiDetailsRoom(adultCount=" + this.adultCount + ", childAges=" + this.childAges + ")";
    }
}
