package com.expedia.flights.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiDestSearchValidationError.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JI\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/flights/search/MultiDestSearchValidationError;", "", "originList", "", "", "destinationList", "dateList", "originDestinationSameList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getOriginList", "()Ljava/util/List;", "getDestinationList", "getDateList", "getOriginDestinationSameList", "isMultipleValidationErrors", "", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MultiDestSearchValidationError {
    public static final int $stable = 8;

    @NotNull
    private final List<Integer> dateList;

    @NotNull
    private final List<Integer> destinationList;

    @NotNull
    private final List<Integer> originDestinationSameList;

    @NotNull
    private final List<Integer> originList;

    public MultiDestSearchValidationError(@NotNull List<Integer> originList, @NotNull List<Integer> destinationList, @NotNull List<Integer> dateList, @NotNull List<Integer> originDestinationSameList) {
        Intrinsics.checkNotNullParameter(originList, "originList");
        Intrinsics.checkNotNullParameter(destinationList, "destinationList");
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        Intrinsics.checkNotNullParameter(originDestinationSameList, "originDestinationSameList");
        this.originList = originList;
        this.destinationList = destinationList;
        this.dateList = dateList;
        this.originDestinationSameList = originDestinationSameList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiDestSearchValidationError copy$default(MultiDestSearchValidationError multiDestSearchValidationError, List list, List list2, List list3, List list4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = multiDestSearchValidationError.originList;
        }
        if ((i14 & 2) != 0) {
            list2 = multiDestSearchValidationError.destinationList;
        }
        if ((i14 & 4) != 0) {
            list3 = multiDestSearchValidationError.dateList;
        }
        if ((i14 & 8) != 0) {
            list4 = multiDestSearchValidationError.originDestinationSameList;
        }
        return multiDestSearchValidationError.copy(list, list2, list3, list4);
    }

    @NotNull
    public final List<Integer> component1() {
        return this.originList;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.destinationList;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.dateList;
    }

    @NotNull
    public final List<Integer> component4() {
        return this.originDestinationSameList;
    }

    @NotNull
    public final MultiDestSearchValidationError copy(@NotNull List<Integer> originList, @NotNull List<Integer> destinationList, @NotNull List<Integer> dateList, @NotNull List<Integer> originDestinationSameList) {
        Intrinsics.checkNotNullParameter(originList, "originList");
        Intrinsics.checkNotNullParameter(destinationList, "destinationList");
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        Intrinsics.checkNotNullParameter(originDestinationSameList, "originDestinationSameList");
        return new MultiDestSearchValidationError(originList, destinationList, dateList, originDestinationSameList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiDestSearchValidationError)) {
            return false;
        }
        MultiDestSearchValidationError multiDestSearchValidationError = (MultiDestSearchValidationError) other;
        return Intrinsics.m123810e(this.originList, multiDestSearchValidationError.originList) && Intrinsics.m123810e(this.destinationList, multiDestSearchValidationError.destinationList) && Intrinsics.m123810e(this.dateList, multiDestSearchValidationError.dateList) && Intrinsics.m123810e(this.originDestinationSameList, multiDestSearchValidationError.originDestinationSameList);
    }

    @NotNull
    public final List<Integer> getDateList() {
        return this.dateList;
    }

    @NotNull
    public final List<Integer> getDestinationList() {
        return this.destinationList;
    }

    @NotNull
    public final List<Integer> getOriginDestinationSameList() {
        return this.originDestinationSameList;
    }

    @NotNull
    public final List<Integer> getOriginList() {
        return this.originList;
    }

    public int hashCode() {
        return (((((this.originList.hashCode() * 31) + this.destinationList.hashCode()) * 31) + this.dateList.hashCode()) * 31) + this.originDestinationSameList.hashCode();
    }

    public final boolean isMultipleValidationErrors() {
        return ((this.originList.size() + this.destinationList.size()) + this.dateList.size()) + this.originDestinationSameList.size() > 1;
    }

    @NotNull
    public String toString() {
        return "MultiDestSearchValidationError(originList=" + this.originList + ", destinationList=" + this.destinationList + ", dateList=" + this.dateList + ", originDestinationSameList=" + this.originDestinationSameList + ")";
    }
}
