package com.expedia.flights.results;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchLoadingResult.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/results/Pagination;", "", "size", "", "startingIndex", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartingIndex", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/expedia/flights/results/Pagination;", "equals", "", "other", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Pagination {
    public static final int $stable = 0;
    private final Integer size;
    private final Integer startingIndex;

    public Pagination(Integer num, Integer num2) {
        this.size = num;
        this.startingIndex = num2;
    }

    public static /* synthetic */ Pagination copy$default(Pagination pagination, Integer num, Integer num2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = pagination.size;
        }
        if ((i14 & 2) != 0) {
            num2 = pagination.startingIndex;
        }
        return pagination.copy(num, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getStartingIndex() {
        return this.startingIndex;
    }

    @NotNull
    public final Pagination copy(Integer size, Integer startingIndex) {
        return new Pagination(size, startingIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Pagination)) {
            return false;
        }
        Pagination pagination = (Pagination) other;
        return Intrinsics.m123810e(this.size, pagination.size) && Intrinsics.m123810e(this.startingIndex, pagination.startingIndex);
    }

    public final Integer getSize() {
        return this.size;
    }

    public final Integer getStartingIndex() {
        return this.startingIndex;
    }

    public int hashCode() {
        Integer num = this.size;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.startingIndex;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Pagination(size=" + this.size + ", startingIndex=" + this.startingIndex + ")";
    }
}
