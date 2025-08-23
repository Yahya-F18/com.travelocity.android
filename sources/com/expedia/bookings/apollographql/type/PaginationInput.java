package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaginationInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ4\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PaginationInput;", "", "Lma/w0;", "", "size", "startingIndex", "<init>", "(Lma/w0;Lma/w0;)V", "component1", "()Lma/w0;", "component2", "copy", "(Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/type/PaginationInput;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "getSize", "getStartingIndex", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PaginationInput {

    @NotNull
    private final AbstractC46506w0<Integer> size;

    @NotNull
    private final AbstractC46506w0<Integer> startingIndex;

    /* JADX WARN: Multi-variable type inference failed */
    public PaginationInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaginationInput copy$default(PaginationInput paginationInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = paginationInput.size;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w02 = paginationInput.startingIndex;
        }
        return paginationInput.copy(abstractC46506w0, abstractC46506w02);
    }

    @NotNull
    public final AbstractC46506w0<Integer> component1() {
        return this.size;
    }

    @NotNull
    public final AbstractC46506w0<Integer> component2() {
        return this.startingIndex;
    }

    @NotNull
    public final PaginationInput copy(@NotNull AbstractC46506w0<Integer> size, @NotNull AbstractC46506w0<Integer> startingIndex) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(startingIndex, "startingIndex");
        return new PaginationInput(size, startingIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginationInput)) {
            return false;
        }
        PaginationInput paginationInput = (PaginationInput) other;
        return Intrinsics.m123810e(this.size, paginationInput.size) && Intrinsics.m123810e(this.startingIndex, paginationInput.startingIndex);
    }

    @NotNull
    public final AbstractC46506w0<Integer> getSize() {
        return this.size;
    }

    @NotNull
    public final AbstractC46506w0<Integer> getStartingIndex() {
        return this.startingIndex;
    }

    public int hashCode() {
        return (this.size.hashCode() * 31) + this.startingIndex.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaginationInput(size=" + this.size + ", startingIndex=" + this.startingIndex + ")";
    }

    public PaginationInput(@NotNull AbstractC46506w0<Integer> size, @NotNull AbstractC46506w0<Integer> startingIndex) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(startingIndex, "startingIndex");
        this.size = size;
        this.startingIndex = startingIndex;
    }

    public /* synthetic */ PaginationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
