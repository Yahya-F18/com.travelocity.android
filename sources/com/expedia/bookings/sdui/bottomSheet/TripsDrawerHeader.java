package com.expedia.bookings.sdui.bottomSheet;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerHeader.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerHeader;", "", "primary", "", "secondaries", "toolbarAction", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerToolbarAction;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerToolbarAction;)V", "getPrimary", "()Ljava/lang/String;", "getSecondaries", "getToolbarAction", "()Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerToolbarAction;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsDrawerHeader {
    public static final int $stable = 8;

    @NotNull
    private final String primary;

    @NotNull
    private final String secondaries;
    private final TripsDrawerToolbarAction toolbarAction;

    public TripsDrawerHeader(@NotNull String primary, @NotNull String secondaries, TripsDrawerToolbarAction tripsDrawerToolbarAction) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.primary = primary;
        this.secondaries = secondaries;
        this.toolbarAction = tripsDrawerToolbarAction;
    }

    public static /* synthetic */ TripsDrawerHeader copy$default(TripsDrawerHeader tripsDrawerHeader, String str, String str2, TripsDrawerToolbarAction tripsDrawerToolbarAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsDrawerHeader.primary;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsDrawerHeader.secondaries;
        }
        if ((i14 & 4) != 0) {
            tripsDrawerToolbarAction = tripsDrawerHeader.toolbarAction;
        }
        return tripsDrawerHeader.copy(str, str2, tripsDrawerToolbarAction);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSecondaries() {
        return this.secondaries;
    }

    /* renamed from: component3, reason: from getter */
    public final TripsDrawerToolbarAction getToolbarAction() {
        return this.toolbarAction;
    }

    @NotNull
    public final TripsDrawerHeader copy(@NotNull String primary, @NotNull String secondaries, TripsDrawerToolbarAction toolbarAction) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        return new TripsDrawerHeader(primary, secondaries, toolbarAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDrawerHeader)) {
            return false;
        }
        TripsDrawerHeader tripsDrawerHeader = (TripsDrawerHeader) other;
        return Intrinsics.m123810e(this.primary, tripsDrawerHeader.primary) && Intrinsics.m123810e(this.secondaries, tripsDrawerHeader.secondaries) && Intrinsics.m123810e(this.toolbarAction, tripsDrawerHeader.toolbarAction);
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final String getSecondaries() {
        return this.secondaries;
    }

    public final TripsDrawerToolbarAction getToolbarAction() {
        return this.toolbarAction;
    }

    public int hashCode() {
        int iHashCode = ((this.primary.hashCode() * 31) + this.secondaries.hashCode()) * 31;
        TripsDrawerToolbarAction tripsDrawerToolbarAction = this.toolbarAction;
        return iHashCode + (tripsDrawerToolbarAction == null ? 0 : tripsDrawerToolbarAction.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsDrawerHeader(primary=" + this.primary + ", secondaries=" + this.secondaries + ", toolbarAction=" + this.toolbarAction + ")";
    }
}
