package com.expedia.cars.search;

import com.appsflyer.AdRevenueScheme;
import com.expedia.cars.common.ViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z20.BrandResultsListingCarsAdFragment;

/* compiled from: CarBRLResultsState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u0007\u0010\u000f\"\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/cars/search/CarBRLResultsState;", "Lcom/expedia/cars/common/ViewState;", "Lz20/x;", "carsFragment", "", AdRevenueScheme.PLACEMENT, "", "isBRLLoading", "<init>", "(Lz20/x;ILjava/lang/Boolean;)V", "component1", "()Lz20/x;", "component2", "()I", "component3", "()Ljava/lang/Boolean;", "copy", "(Lz20/x;ILjava/lang/Boolean;)Lcom/expedia/cars/search/CarBRLResultsState;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lz20/x;", "getCarsFragment", "I", "getPlacement", "Ljava/lang/Boolean;", "setBRLLoading", "(Ljava/lang/Boolean;)V", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarBRLResultsState implements ViewState {
    public static final int $stable = 0;
    private final BrandResultsListingCarsAdFragment carsFragment;
    private Boolean isBRLLoading;
    private final int placement;

    public CarBRLResultsState() {
        this(null, 0, null, 7, null);
    }

    public static /* synthetic */ CarBRLResultsState copy$default(CarBRLResultsState carBRLResultsState, BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment, int i14, Boolean bool, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            brandResultsListingCarsAdFragment = carBRLResultsState.carsFragment;
        }
        if ((i15 & 2) != 0) {
            i14 = carBRLResultsState.placement;
        }
        if ((i15 & 4) != 0) {
            bool = carBRLResultsState.isBRLLoading;
        }
        return carBRLResultsState.copy(brandResultsListingCarsAdFragment, i14, bool);
    }

    /* renamed from: component1, reason: from getter */
    public final BrandResultsListingCarsAdFragment getCarsFragment() {
        return this.carsFragment;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPlacement() {
        return this.placement;
    }

    /* renamed from: component3, reason: from getter */
    public final Boolean getIsBRLLoading() {
        return this.isBRLLoading;
    }

    @NotNull
    public final CarBRLResultsState copy(BrandResultsListingCarsAdFragment carsFragment, int placement, Boolean isBRLLoading) {
        return new CarBRLResultsState(carsFragment, placement, isBRLLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarBRLResultsState)) {
            return false;
        }
        CarBRLResultsState carBRLResultsState = (CarBRLResultsState) other;
        return Intrinsics.m123810e(this.carsFragment, carBRLResultsState.carsFragment) && this.placement == carBRLResultsState.placement && Intrinsics.m123810e(this.isBRLLoading, carBRLResultsState.isBRLLoading);
    }

    public final BrandResultsListingCarsAdFragment getCarsFragment() {
        return this.carsFragment;
    }

    public final int getPlacement() {
        return this.placement;
    }

    public int hashCode() {
        BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment = this.carsFragment;
        int iHashCode = (((brandResultsListingCarsAdFragment == null ? 0 : brandResultsListingCarsAdFragment.hashCode()) * 31) + Integer.hashCode(this.placement)) * 31;
        Boolean bool = this.isBRLLoading;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isBRLLoading() {
        return this.isBRLLoading;
    }

    public final void setBRLLoading(Boolean bool) {
        this.isBRLLoading = bool;
    }

    @NotNull
    public String toString() {
        return "CarBRLResultsState(carsFragment=" + this.carsFragment + ", placement=" + this.placement + ", isBRLLoading=" + this.isBRLLoading + ")";
    }

    public CarBRLResultsState(BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment, int i14, Boolean bool) {
        this.carsFragment = brandResultsListingCarsAdFragment;
        this.placement = i14;
        this.isBRLLoading = bool;
    }

    public /* synthetic */ CarBRLResultsState(BrandResultsListingCarsAdFragment brandResultsListingCarsAdFragment, int i14, Boolean bool, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : brandResultsListingCarsAdFragment, (i15 & 2) != 0 ? -1 : i14, (i15 & 4) != 0 ? null : bool);
    }
}
