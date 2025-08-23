package com.expedia.bookings.sdui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.zu3;
import org.jetbrains.annotations.NotNull;
import z23.InterfaceC86697e;

/* compiled from: TripsContainerDividerViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsContainerDividerViewModel;", "Lz23/e;", "Lmd0/zu3;", TabsElement.JSON_PROPERTY_DIVIDER, "<init>", "(Lmd0/zu3;)V", "component1", "()Lmd0/zu3;", "copy", "(Lmd0/zu3;)Lcom/expedia/bookings/sdui/TripsContainerDividerViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/zu3;", "getDivider", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsContainerDividerViewModel implements InterfaceC86697e {
    public static final int $stable = 0;

    @NotNull
    private final zu3 divider;

    public TripsContainerDividerViewModel(@NotNull zu3 divider) {
        Intrinsics.checkNotNullParameter(divider, "divider");
        this.divider = divider;
    }

    public static /* synthetic */ TripsContainerDividerViewModel copy$default(TripsContainerDividerViewModel tripsContainerDividerViewModel, zu3 zu3Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            zu3Var = tripsContainerDividerViewModel.divider;
        }
        return tripsContainerDividerViewModel.copy(zu3Var);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final zu3 getDivider() {
        return this.divider;
    }

    @NotNull
    public final TripsContainerDividerViewModel copy(@NotNull zu3 divider) {
        Intrinsics.checkNotNullParameter(divider, "divider");
        return new TripsContainerDividerViewModel(divider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsContainerDividerViewModel) && this.divider == ((TripsContainerDividerViewModel) other).divider;
    }

    @Override // z23.InterfaceC86697e
    @NotNull
    public zu3 getDivider() {
        return this.divider;
    }

    public int hashCode() {
        return this.divider.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsContainerDividerViewModel(divider=" + this.divider + ")";
    }
}
