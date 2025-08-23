package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerDismissValue.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissValue;", "", "snackbar", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "success", "", "<init>", "(Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;Z)V", "getSnackbar", "()Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsDrawerDismissValue {
    public static final int $stable = SnackbarViewModel.$stable;

    @NotNull
    private final SnackbarViewModel snackbar;
    private final boolean success;

    public TripsDrawerDismissValue(@NotNull SnackbarViewModel snackbar, boolean z14) {
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        this.snackbar = snackbar;
        this.success = z14;
    }

    public static /* synthetic */ TripsDrawerDismissValue copy$default(TripsDrawerDismissValue tripsDrawerDismissValue, SnackbarViewModel snackbarViewModel, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            snackbarViewModel = tripsDrawerDismissValue.snackbar;
        }
        if ((i14 & 2) != 0) {
            z14 = tripsDrawerDismissValue.success;
        }
        return tripsDrawerDismissValue.copy(snackbarViewModel, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SnackbarViewModel getSnackbar() {
        return this.snackbar;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final TripsDrawerDismissValue copy(@NotNull SnackbarViewModel snackbar, boolean success) {
        Intrinsics.checkNotNullParameter(snackbar, "snackbar");
        return new TripsDrawerDismissValue(snackbar, success);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDrawerDismissValue)) {
            return false;
        }
        TripsDrawerDismissValue tripsDrawerDismissValue = (TripsDrawerDismissValue) other;
        return Intrinsics.m123810e(this.snackbar, tripsDrawerDismissValue.snackbar) && this.success == tripsDrawerDismissValue.success;
    }

    @NotNull
    public final SnackbarViewModel getSnackbar() {
        return this.snackbar;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return (this.snackbar.hashCode() * 31) + Boolean.hashCode(this.success);
    }

    @NotNull
    public String toString() {
        return "TripsDrawerDismissValue(snackbar=" + this.snackbar + ", success=" + this.success + ")";
    }
}
