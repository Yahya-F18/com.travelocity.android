package com.expedia.cars.map;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.components.CarMapView;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsMapSharedViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/map/CarsMapSharedViewModelImpl;", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "state", "", "updateProgressBarState", "(Z)V", "Lcom/expedia/cars/map/CarMapData;", "mapData", "updateMapData", "(Lcom/expedia/cars/map/CarMapData;)V", "Lcom/expedia/cars/components/CarMapView$CardState;", "updateFloatingButtonPositionState", "(Lcom/expedia/cars/components/CarMapView$CardState;)V", "isMapEnabled", "()Z", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ln0/i1;", "progressBarState", "Ln0/i1;", "getProgressBarState", "()Ln0/i1;", "getMapData", "filterButtonPaddingState", "getFilterButtonPaddingState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsMapSharedViewModelImpl implements CarMapSharedViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53449i1<CarMapView.CardState> filterButtonPaddingState;

    @NotNull
    private final InterfaceC53449i1<CarMapData> mapData;

    @NotNull
    private final InterfaceC53449i1<Boolean> progressBarState;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CarsMapSharedViewModelImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.progressBarState = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.mapData = C53513x2.m167685f(new CarMapData(null), null, 2, null);
        this.filterButtonPaddingState = C53513x2.m167685f(CarMapView.CardState.CLOSED, null, 2, null);
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    @NotNull
    public InterfaceC53449i1<Boolean> getProgressBarState() {
        return this.progressBarState;
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    public boolean isMapEnabled() {
        return getMapData().getValue().getMapData() != null && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.CAR_CSR_ENABLE_MAP_FEATURE, false, 2, null);
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    public void updateFloatingButtonPositionState(@NotNull CarMapView.CardState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        getFilterButtonPaddingState().setValue(state);
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    public void updateMapData(@NotNull CarMapData mapData) {
        Intrinsics.checkNotNullParameter(mapData, "mapData");
        getMapData().setValue(mapData);
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    public void updateProgressBarState(boolean state) {
        getProgressBarState().setValue(Boolean.valueOf(state));
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    @NotNull
    public InterfaceC53449i1<CarMapView.CardState> getFilterButtonPaddingState() {
        return this.filterButtonPaddingState;
    }

    @Override // com.expedia.cars.map.CarMapSharedViewModel
    @NotNull
    public InterfaceC53449i1<CarMapData> getMapData() {
        return this.mapData;
    }
}
