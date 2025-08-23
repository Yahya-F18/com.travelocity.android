package com.expedia.cars.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarsDialog;

/* compiled from: MoreCarsDialogData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/cars/data/MoreCarsDialogData;", "", "", "show", "Ltl/t7;", "carsDialog", "<init>", "(ZLtl/t7;)V", "component1", "()Z", "component2", "()Ltl/t7;", "copy", "(ZLtl/t7;)Lcom/expedia/cars/data/MoreCarsDialogData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getShow", "Ltl/t7;", "getCarsDialog", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class MoreCarsDialogData {
    public static final int $stable = CarsDialog.f295235i;
    private final CarsDialog carsDialog;
    private final boolean show;

    /* JADX WARN: Multi-variable type inference failed */
    public MoreCarsDialogData() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MoreCarsDialogData copy$default(MoreCarsDialogData moreCarsDialogData, boolean z14, CarsDialog carsDialog, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = moreCarsDialogData.show;
        }
        if ((i14 & 2) != 0) {
            carsDialog = moreCarsDialogData.carsDialog;
        }
        return moreCarsDialogData.copy(z14, carsDialog);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    /* renamed from: component2, reason: from getter */
    public final CarsDialog getCarsDialog() {
        return this.carsDialog;
    }

    @NotNull
    public final MoreCarsDialogData copy(boolean show, CarsDialog carsDialog) {
        return new MoreCarsDialogData(show, carsDialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreCarsDialogData)) {
            return false;
        }
        MoreCarsDialogData moreCarsDialogData = (MoreCarsDialogData) other;
        return this.show == moreCarsDialogData.show && Intrinsics.m123810e(this.carsDialog, moreCarsDialogData.carsDialog);
    }

    public final CarsDialog getCarsDialog() {
        return this.carsDialog;
    }

    public final boolean getShow() {
        return this.show;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.show) * 31;
        CarsDialog carsDialog = this.carsDialog;
        return iHashCode + (carsDialog == null ? 0 : carsDialog.hashCode());
    }

    @NotNull
    public String toString() {
        return "MoreCarsDialogData(show=" + this.show + ", carsDialog=" + this.carsDialog + ")";
    }

    public MoreCarsDialogData(boolean z14, CarsDialog carsDialog) {
        this.show = z14;
        this.carsDialog = carsDialog;
    }

    public /* synthetic */ MoreCarsDialogData(boolean z14, CarsDialog carsDialog, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : carsDialog);
    }
}
