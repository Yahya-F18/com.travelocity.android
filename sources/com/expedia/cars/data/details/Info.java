package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/data/details/Info;", "", "carActionableItem", "Lcom/expedia/cars/data/details/CarActionableItem;", "vehicleFeatureDialog", "Lcom/expedia/cars/data/details/CommonDialog;", "<init>", "(Lcom/expedia/cars/data/details/CarActionableItem;Lcom/expedia/cars/data/details/CommonDialog;)V", "getCarActionableItem", "()Lcom/expedia/cars/data/details/CarActionableItem;", "getVehicleFeatureDialog", "()Lcom/expedia/cars/data/details/CommonDialog;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Info {
    public static final int $stable = 8;
    private final CarActionableItem carActionableItem;
    private final CommonDialog vehicleFeatureDialog;

    public Info(CarActionableItem carActionableItem, CommonDialog commonDialog) {
        this.carActionableItem = carActionableItem;
        this.vehicleFeatureDialog = commonDialog;
    }

    public static /* synthetic */ Info copy$default(Info info, CarActionableItem carActionableItem, CommonDialog commonDialog, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carActionableItem = info.carActionableItem;
        }
        if ((i14 & 2) != 0) {
            commonDialog = info.vehicleFeatureDialog;
        }
        return info.copy(carActionableItem, commonDialog);
    }

    /* renamed from: component1, reason: from getter */
    public final CarActionableItem getCarActionableItem() {
        return this.carActionableItem;
    }

    /* renamed from: component2, reason: from getter */
    public final CommonDialog getVehicleFeatureDialog() {
        return this.vehicleFeatureDialog;
    }

    @NotNull
    public final Info copy(CarActionableItem carActionableItem, CommonDialog vehicleFeatureDialog) {
        return new Info(carActionableItem, vehicleFeatureDialog);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Info)) {
            return false;
        }
        Info info = (Info) other;
        return Intrinsics.m123810e(this.carActionableItem, info.carActionableItem) && Intrinsics.m123810e(this.vehicleFeatureDialog, info.vehicleFeatureDialog);
    }

    public final CarActionableItem getCarActionableItem() {
        return this.carActionableItem;
    }

    public final CommonDialog getVehicleFeatureDialog() {
        return this.vehicleFeatureDialog;
    }

    public int hashCode() {
        CarActionableItem carActionableItem = this.carActionableItem;
        int iHashCode = (carActionableItem == null ? 0 : carActionableItem.hashCode()) * 31;
        CommonDialog commonDialog = this.vehicleFeatureDialog;
        return iHashCode + (commonDialog != null ? commonDialog.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Info(carActionableItem=" + this.carActionableItem + ", vehicleFeatureDialog=" + this.vehicleFeatureDialog + ")";
    }
}
