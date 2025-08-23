package com.expedia.bookings.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerParams.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0000J\"\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/TravelerParams;", "", "numberOfAdults", "", "childrenAges", "", "youthAges", "seniorAges", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getNumberOfAdults", "()I", "getChildrenAges", "()Ljava/util/List;", "getYouthAges", "getSeniorAges", "getTravelerCount", "equalParams", "", "other", "compareLists", "list1", "list2", "component1", "component2", "component3", "component4", "copy", "equals", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TravelerParams {

    @NotNull
    private final List<Integer> childrenAges;
    private final int numberOfAdults;

    @NotNull
    private final List<Integer> seniorAges;

    @NotNull
    private final List<Integer> youthAges;

    public TravelerParams(int i14, @NotNull List<Integer> childrenAges, @NotNull List<Integer> youthAges, @NotNull List<Integer> seniorAges) {
        Intrinsics.checkNotNullParameter(childrenAges, "childrenAges");
        Intrinsics.checkNotNullParameter(youthAges, "youthAges");
        Intrinsics.checkNotNullParameter(seniorAges, "seniorAges");
        this.numberOfAdults = i14;
        this.childrenAges = childrenAges;
        this.youthAges = youthAges;
        this.seniorAges = seniorAges;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TravelerParams copy$default(TravelerParams travelerParams, int i14, List list, List list2, List list3, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = travelerParams.numberOfAdults;
        }
        if ((i15 & 2) != 0) {
            list = travelerParams.childrenAges;
        }
        if ((i15 & 4) != 0) {
            list2 = travelerParams.youthAges;
        }
        if ((i15 & 8) != 0) {
            list3 = travelerParams.seniorAges;
        }
        return travelerParams.copy(i14, list, list2, list3);
    }

    public final boolean compareLists(@NotNull List<Integer> list1, @NotNull List<Integer> list2) {
        Intrinsics.checkNotNullParameter(list1, "list1");
        Intrinsics.checkNotNullParameter(list2, "list2");
        if (list1.size() != list2.size()) {
            return false;
        }
        int size = list1.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (list1.get(i14).intValue() != list2.get(i14).intValue()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: component1, reason: from getter */
    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.childrenAges;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.youthAges;
    }

    @NotNull
    public final List<Integer> component4() {
        return this.seniorAges;
    }

    @NotNull
    public final TravelerParams copy(int numberOfAdults, @NotNull List<Integer> childrenAges, @NotNull List<Integer> youthAges, @NotNull List<Integer> seniorAges) {
        Intrinsics.checkNotNullParameter(childrenAges, "childrenAges");
        Intrinsics.checkNotNullParameter(youthAges, "youthAges");
        Intrinsics.checkNotNullParameter(seniorAges, "seniorAges");
        return new TravelerParams(numberOfAdults, childrenAges, youthAges, seniorAges);
    }

    public final boolean equalParams(@NotNull TravelerParams other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.numberOfAdults == other.numberOfAdults && compareLists(this.childrenAges, other.childrenAges) && compareLists(this.youthAges, other.youthAges) && compareLists(this.seniorAges, other.seniorAges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerParams)) {
            return false;
        }
        TravelerParams travelerParams = (TravelerParams) other;
        return this.numberOfAdults == travelerParams.numberOfAdults && Intrinsics.m123810e(this.childrenAges, travelerParams.childrenAges) && Intrinsics.m123810e(this.youthAges, travelerParams.youthAges) && Intrinsics.m123810e(this.seniorAges, travelerParams.seniorAges);
    }

    @NotNull
    public final List<Integer> getChildrenAges() {
        return this.childrenAges;
    }

    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    @NotNull
    public final List<Integer> getSeniorAges() {
        return this.seniorAges;
    }

    public final int getTravelerCount() {
        return this.numberOfAdults + this.seniorAges.size() + this.youthAges.size() + this.childrenAges.size();
    }

    @NotNull
    public final List<Integer> getYouthAges() {
        return this.youthAges;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.numberOfAdults) * 31) + this.childrenAges.hashCode()) * 31) + this.youthAges.hashCode()) * 31) + this.seniorAges.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerParams(numberOfAdults=" + this.numberOfAdults + ", childrenAges=" + this.childrenAges + ", youthAges=" + this.youthAges + ", seniorAges=" + this.seniorAges + ")";
    }
}
