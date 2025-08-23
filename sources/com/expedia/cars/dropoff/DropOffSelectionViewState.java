package com.expedia.cars.dropoff;

import com.expedia.cars.common.ViewState;
import com.expedia.cars.data.dropoff.DropOffSelection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelectionViewState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffSelectionViewState;", "Lcom/expedia/cars/common/ViewState;", "isLoading", "", "hasError", "dropOffSelection", "Lcom/expedia/cars/data/dropoff/DropOffSelection;", "drpOffMapState", "Lcom/expedia/cars/dropoff/DropOffMapState;", "<init>", "(ZZLcom/expedia/cars/data/dropoff/DropOffSelection;Lcom/expedia/cars/dropoff/DropOffMapState;)V", "()Z", "getHasError", "getDropOffSelection", "()Lcom/expedia/cars/data/dropoff/DropOffSelection;", "getDrpOffMapState", "()Lcom/expedia/cars/dropoff/DropOffMapState;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DropOffSelectionViewState implements ViewState {
    public static final int $stable = 0;
    private final DropOffSelection dropOffSelection;
    private final DropOffMapState drpOffMapState;
    private final boolean hasError;
    private final boolean isLoading;

    public DropOffSelectionViewState() {
        this(false, false, null, null, 15, null);
    }

    public static /* synthetic */ DropOffSelectionViewState copy$default(DropOffSelectionViewState dropOffSelectionViewState, boolean z14, boolean z15, DropOffSelection dropOffSelection, DropOffMapState dropOffMapState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = dropOffSelectionViewState.isLoading;
        }
        if ((i14 & 2) != 0) {
            z15 = dropOffSelectionViewState.hasError;
        }
        if ((i14 & 4) != 0) {
            dropOffSelection = dropOffSelectionViewState.dropOffSelection;
        }
        if ((i14 & 8) != 0) {
            dropOffMapState = dropOffSelectionViewState.drpOffMapState;
        }
        return dropOffSelectionViewState.copy(z14, z15, dropOffSelection, dropOffMapState);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* renamed from: component3, reason: from getter */
    public final DropOffSelection getDropOffSelection() {
        return this.dropOffSelection;
    }

    /* renamed from: component4, reason: from getter */
    public final DropOffMapState getDrpOffMapState() {
        return this.drpOffMapState;
    }

    @NotNull
    public final DropOffSelectionViewState copy(boolean isLoading, boolean hasError, DropOffSelection dropOffSelection, DropOffMapState drpOffMapState) {
        return new DropOffSelectionViewState(isLoading, hasError, dropOffSelection, drpOffMapState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropOffSelectionViewState)) {
            return false;
        }
        DropOffSelectionViewState dropOffSelectionViewState = (DropOffSelectionViewState) other;
        return this.isLoading == dropOffSelectionViewState.isLoading && this.hasError == dropOffSelectionViewState.hasError && Intrinsics.m123810e(this.dropOffSelection, dropOffSelectionViewState.dropOffSelection) && Intrinsics.m123810e(this.drpOffMapState, dropOffSelectionViewState.drpOffMapState);
    }

    public final DropOffSelection getDropOffSelection() {
        return this.dropOffSelection;
    }

    public final DropOffMapState getDrpOffMapState() {
        return this.drpOffMapState;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.hasError)) * 31;
        DropOffSelection dropOffSelection = this.dropOffSelection;
        int iHashCode2 = (iHashCode + (dropOffSelection == null ? 0 : dropOffSelection.hashCode())) * 31;
        DropOffMapState dropOffMapState = this.drpOffMapState;
        return iHashCode2 + (dropOffMapState != null ? dropOffMapState.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "DropOffSelectionViewState(isLoading=" + this.isLoading + ", hasError=" + this.hasError + ", dropOffSelection=" + this.dropOffSelection + ", drpOffMapState=" + this.drpOffMapState + ")";
    }

    public DropOffSelectionViewState(boolean z14, boolean z15, DropOffSelection dropOffSelection, DropOffMapState dropOffMapState) {
        this.isLoading = z14;
        this.hasError = z15;
        this.dropOffSelection = dropOffSelection;
        this.drpOffMapState = dropOffMapState;
    }

    public /* synthetic */ DropOffSelectionViewState(boolean z14, boolean z15, DropOffSelection dropOffSelection, DropOffMapState dropOffMapState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? null : dropOffSelection, (i14 & 8) != 0 ? null : dropOffMapState);
    }
}
