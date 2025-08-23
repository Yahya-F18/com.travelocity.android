package com.expedia.trips.provider;

import androidx.compose.foundation.ScrollState;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateScrollStateProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ:\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateScrollStateProvider;", "", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Ln0/i1;", "", "isElevationThresholdMet", "showTransparentToolbar", "<init>", "(Landroidx/compose/foundation/ScrollState;Ln0/i1;Ln0/i1;)V", "component1", "()Landroidx/compose/foundation/ScrollState;", "component2", "()Ln0/i1;", "component3", "copy", "(Landroidx/compose/foundation/ScrollState;Ln0/i1;Ln0/i1;)Lcom/expedia/trips/provider/TripsTemplateScrollStateProvider;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/ScrollState;", "getScrollState", "Ln0/i1;", "getShowTransparentToolbar", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateScrollStateProvider {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC53449i1<Boolean> isElevationThresholdMet;

    @NotNull
    private final ScrollState scrollState;

    @NotNull
    private final InterfaceC53449i1<Boolean> showTransparentToolbar;

    public TripsTemplateScrollStateProvider(@NotNull ScrollState scrollState, @NotNull InterfaceC53449i1<Boolean> isElevationThresholdMet, @NotNull InterfaceC53449i1<Boolean> showTransparentToolbar) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(isElevationThresholdMet, "isElevationThresholdMet");
        Intrinsics.checkNotNullParameter(showTransparentToolbar, "showTransparentToolbar");
        this.scrollState = scrollState;
        this.isElevationThresholdMet = isElevationThresholdMet;
        this.showTransparentToolbar = showTransparentToolbar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTemplateScrollStateProvider copy$default(TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider, ScrollState scrollState, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            scrollState = tripsTemplateScrollStateProvider.scrollState;
        }
        if ((i14 & 2) != 0) {
            interfaceC53449i1 = tripsTemplateScrollStateProvider.isElevationThresholdMet;
        }
        if ((i14 & 4) != 0) {
            interfaceC53449i12 = tripsTemplateScrollStateProvider.showTransparentToolbar;
        }
        return tripsTemplateScrollStateProvider.copy(scrollState, interfaceC53449i1, interfaceC53449i12);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ScrollState getScrollState() {
        return this.scrollState;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> component2() {
        return this.isElevationThresholdMet;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> component3() {
        return this.showTransparentToolbar;
    }

    @NotNull
    public final TripsTemplateScrollStateProvider copy(@NotNull ScrollState scrollState, @NotNull InterfaceC53449i1<Boolean> isElevationThresholdMet, @NotNull InterfaceC53449i1<Boolean> showTransparentToolbar) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(isElevationThresholdMet, "isElevationThresholdMet");
        Intrinsics.checkNotNullParameter(showTransparentToolbar, "showTransparentToolbar");
        return new TripsTemplateScrollStateProvider(scrollState, isElevationThresholdMet, showTransparentToolbar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTemplateScrollStateProvider)) {
            return false;
        }
        TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider = (TripsTemplateScrollStateProvider) other;
        return Intrinsics.m123810e(this.scrollState, tripsTemplateScrollStateProvider.scrollState) && Intrinsics.m123810e(this.isElevationThresholdMet, tripsTemplateScrollStateProvider.isElevationThresholdMet) && Intrinsics.m123810e(this.showTransparentToolbar, tripsTemplateScrollStateProvider.showTransparentToolbar);
    }

    @NotNull
    public final ScrollState getScrollState() {
        return this.scrollState;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> getShowTransparentToolbar() {
        return this.showTransparentToolbar;
    }

    public int hashCode() {
        return (((this.scrollState.hashCode() * 31) + this.isElevationThresholdMet.hashCode()) * 31) + this.showTransparentToolbar.hashCode();
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> isElevationThresholdMet() {
        return this.isElevationThresholdMet;
    }

    @NotNull
    public String toString() {
        return "TripsTemplateScrollStateProvider(scrollState=" + this.scrollState + ", isElevationThresholdMet=" + this.isElevationThresholdMet + ", showTransparentToolbar=" + this.showTransparentToolbar + ")";
    }

    public /* synthetic */ TripsTemplateScrollStateProvider(ScrollState scrollState, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(scrollState, interfaceC53449i1, (i14 & 4) != 0 ? C53513x2.m167685f(Boolean.FALSE, null, 2, null) : interfaceC53449i12);
    }
}
