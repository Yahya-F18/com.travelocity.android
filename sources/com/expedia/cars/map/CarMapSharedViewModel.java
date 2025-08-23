package com.expedia.cars.map;

import com.expedia.cars.components.CarMapView;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarMapSharedViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/cars/map/CarMapSharedViewModel;", "", "Lcom/expedia/cars/map/CarMapData;", "mapData", "", "updateMapData", "(Lcom/expedia/cars/map/CarMapData;)V", "Lcom/expedia/cars/components/CarMapView$CardState;", "state", "updateFloatingButtonPositionState", "(Lcom/expedia/cars/components/CarMapView$CardState;)V", "", "updateProgressBarState", "(Z)V", "isMapEnabled", "()Z", "Ln0/d3;", "getMapData", "()Ln0/d3;", "getFilterButtonPaddingState", "filterButtonPaddingState", "Ln0/i1;", "getProgressBarState", "()Ln0/i1;", "progressBarState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarMapSharedViewModel {
    @NotNull
    InterfaceC53426d3<CarMapView.CardState> getFilterButtonPaddingState();

    @NotNull
    InterfaceC53426d3<CarMapData> getMapData();

    @NotNull
    InterfaceC53449i1<Boolean> getProgressBarState();

    boolean isMapEnabled();

    void updateFloatingButtonPositionState(@NotNull CarMapView.CardState state);

    void updateMapData(@NotNull CarMapData mapData);

    void updateProgressBarState(boolean state);
}
