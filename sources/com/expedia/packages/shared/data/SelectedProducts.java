package com.expedia.packages.shared.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: selectedProducts.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/packages/shared/data/SelectedProducts;", "", "selectedProperty", "Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "selectedFlight", "Lcom/expedia/packages/shared/data/FlightNaturalKey;", "selectedCar", "Lcom/expedia/packages/shared/data/CarNaturalKey;", "<init>", "(Lcom/expedia/packages/shared/data/PropertyNaturalKey;Lcom/expedia/packages/shared/data/FlightNaturalKey;Lcom/expedia/packages/shared/data/CarNaturalKey;)V", "getSelectedProperty", "()Lcom/expedia/packages/shared/data/PropertyNaturalKey;", "getSelectedFlight", "()Lcom/expedia/packages/shared/data/FlightNaturalKey;", "getSelectedCar", "()Lcom/expedia/packages/shared/data/CarNaturalKey;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SelectedProducts {
    public static final int $stable = 8;
    private final CarNaturalKey selectedCar;
    private final FlightNaturalKey selectedFlight;
    private final PropertyNaturalKey selectedProperty;

    public SelectedProducts(PropertyNaturalKey propertyNaturalKey, FlightNaturalKey flightNaturalKey, CarNaturalKey carNaturalKey) {
        this.selectedProperty = propertyNaturalKey;
        this.selectedFlight = flightNaturalKey;
        this.selectedCar = carNaturalKey;
    }

    public static /* synthetic */ SelectedProducts copy$default(SelectedProducts selectedProducts, PropertyNaturalKey propertyNaturalKey, FlightNaturalKey flightNaturalKey, CarNaturalKey carNaturalKey, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            propertyNaturalKey = selectedProducts.selectedProperty;
        }
        if ((i14 & 2) != 0) {
            flightNaturalKey = selectedProducts.selectedFlight;
        }
        if ((i14 & 4) != 0) {
            carNaturalKey = selectedProducts.selectedCar;
        }
        return selectedProducts.copy(propertyNaturalKey, flightNaturalKey, carNaturalKey);
    }

    /* renamed from: component1, reason: from getter */
    public final PropertyNaturalKey getSelectedProperty() {
        return this.selectedProperty;
    }

    /* renamed from: component2, reason: from getter */
    public final FlightNaturalKey getSelectedFlight() {
        return this.selectedFlight;
    }

    /* renamed from: component3, reason: from getter */
    public final CarNaturalKey getSelectedCar() {
        return this.selectedCar;
    }

    @NotNull
    public final SelectedProducts copy(PropertyNaturalKey selectedProperty, FlightNaturalKey selectedFlight, CarNaturalKey selectedCar) {
        return new SelectedProducts(selectedProperty, selectedFlight, selectedCar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedProducts)) {
            return false;
        }
        SelectedProducts selectedProducts = (SelectedProducts) other;
        return Intrinsics.m123810e(this.selectedProperty, selectedProducts.selectedProperty) && Intrinsics.m123810e(this.selectedFlight, selectedProducts.selectedFlight) && Intrinsics.m123810e(this.selectedCar, selectedProducts.selectedCar);
    }

    public final CarNaturalKey getSelectedCar() {
        return this.selectedCar;
    }

    public final FlightNaturalKey getSelectedFlight() {
        return this.selectedFlight;
    }

    public final PropertyNaturalKey getSelectedProperty() {
        return this.selectedProperty;
    }

    public int hashCode() {
        PropertyNaturalKey propertyNaturalKey = this.selectedProperty;
        int iHashCode = (propertyNaturalKey == null ? 0 : propertyNaturalKey.hashCode()) * 31;
        FlightNaturalKey flightNaturalKey = this.selectedFlight;
        int iHashCode2 = (iHashCode + (flightNaturalKey == null ? 0 : flightNaturalKey.hashCode())) * 31;
        CarNaturalKey carNaturalKey = this.selectedCar;
        return iHashCode2 + (carNaturalKey != null ? carNaturalKey.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SelectedProducts(selectedProperty=" + this.selectedProperty + ", selectedFlight=" + this.selectedFlight + ", selectedCar=" + this.selectedCar + ")";
    }

    public /* synthetic */ SelectedProducts(PropertyNaturalKey propertyNaturalKey, FlightNaturalKey flightNaturalKey, CarNaturalKey carNaturalKey, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(propertyNaturalKey, flightNaturalKey, (i14 & 4) != 0 ? null : carNaturalKey);
    }
}
