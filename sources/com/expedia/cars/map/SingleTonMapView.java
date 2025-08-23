package com.expedia.cars.map;

import com.expedia.cars.components.CarMapView;
import com.expedia.cars.utils.CarMapTestTags;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleTonMapView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/cars/map/SingleTonMapView;", "", "<init>", "()V", CarMapTestTags.CAR_MAP_VIEW, "Lcom/expedia/cars/components/CarMapView;", "getCarMapView", "()Lcom/expedia/cars/components/CarMapView;", "setCarMapView", "(Lcom/expedia/cars/components/CarMapView;)V", "getCardState", "Lcom/expedia/cars/components/CarMapView$CardState;", "clearMemory", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SingleTonMapView {
    private static CarMapView carMapView;

    @NotNull
    public static final SingleTonMapView INSTANCE = new SingleTonMapView();
    public static final int $stable = 8;

    private SingleTonMapView() {
    }

    public final void clearMemory() {
        carMapView = null;
    }

    public final CarMapView getCarMapView() {
        return carMapView;
    }

    @NotNull
    public final CarMapView.CardState getCardState() {
        CarMapView.CardState cardState;
        CarMapView carMapView2 = carMapView;
        return (carMapView2 == null || (cardState = carMapView2.getCardState()) == null) ? CarMapView.CardState.CLOSED : cardState;
    }

    public final void setCarMapView(CarMapView carMapView2) {
        carMapView = carMapView2;
    }
}
