package com.expedia.bookings.sdui;

import b53.InterfaceC6047d;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyColumnViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ8\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00022\u0012\b\u0002\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\tR$\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsTypographyColumnViewModel;", "Lb53/d;", "", "Lj23/d;", "leftColumnViewModels", "rightColumnViewModels", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/sdui/TripsTypographyColumnViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getLeftColumnViewModels", "getRightColumnViewModels", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsTypographyColumnViewModel implements InterfaceC6047d {
    public static final int $stable = 8;

    @NotNull
    private final List<AbstractC36062d<?>> leftColumnViewModels;

    @NotNull
    private final List<AbstractC36062d<?>> rightColumnViewModels;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTypographyColumnViewModel(@NotNull List<? extends AbstractC36062d<?>> leftColumnViewModels, @NotNull List<? extends AbstractC36062d<?>> rightColumnViewModels) {
        Intrinsics.checkNotNullParameter(leftColumnViewModels, "leftColumnViewModels");
        Intrinsics.checkNotNullParameter(rightColumnViewModels, "rightColumnViewModels");
        this.leftColumnViewModels = leftColumnViewModels;
        this.rightColumnViewModels = rightColumnViewModels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTypographyColumnViewModel copy$default(TripsTypographyColumnViewModel tripsTypographyColumnViewModel, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = tripsTypographyColumnViewModel.leftColumnViewModels;
        }
        if ((i14 & 2) != 0) {
            list2 = tripsTypographyColumnViewModel.rightColumnViewModels;
        }
        return tripsTypographyColumnViewModel.copy(list, list2);
    }

    @NotNull
    public final List<AbstractC36062d<?>> component1() {
        return this.leftColumnViewModels;
    }

    @NotNull
    public final List<AbstractC36062d<?>> component2() {
        return this.rightColumnViewModels;
    }

    @NotNull
    public final TripsTypographyColumnViewModel copy(@NotNull List<? extends AbstractC36062d<?>> leftColumnViewModels, @NotNull List<? extends AbstractC36062d<?>> rightColumnViewModels) {
        Intrinsics.checkNotNullParameter(leftColumnViewModels, "leftColumnViewModels");
        Intrinsics.checkNotNullParameter(rightColumnViewModels, "rightColumnViewModels");
        return new TripsTypographyColumnViewModel(leftColumnViewModels, rightColumnViewModels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTypographyColumnViewModel)) {
            return false;
        }
        TripsTypographyColumnViewModel tripsTypographyColumnViewModel = (TripsTypographyColumnViewModel) other;
        return Intrinsics.m123810e(this.leftColumnViewModels, tripsTypographyColumnViewModel.leftColumnViewModels) && Intrinsics.m123810e(this.rightColumnViewModels, tripsTypographyColumnViewModel.rightColumnViewModels);
    }

    @Override // b53.InterfaceC6047d
    @NotNull
    public List<AbstractC36062d<?>> getLeftColumnViewModels() {
        return this.leftColumnViewModels;
    }

    @Override // b53.InterfaceC6047d
    @NotNull
    public List<AbstractC36062d<?>> getRightColumnViewModels() {
        return this.rightColumnViewModels;
    }

    public int hashCode() {
        return (this.leftColumnViewModels.hashCode() * 31) + this.rightColumnViewModels.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsTypographyColumnViewModel(leftColumnViewModels=" + this.leftColumnViewModels + ", rightColumnViewModels=" + this.rightColumnViewModels + ")";
    }
}
