package com.expedia.cars.shared;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsDetailSharedStateImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/shared/CarsDetailSharedStateImpl;", "Lcom/expedia/cars/shared/CarsDetailSharedState;", "<init>", "()V", "", "resetViewState", "Law3/e0;", "Lcom/expedia/cars/shared/SharedDetailViewState;", "_viewState", "Law3/e0;", "getViewState", "()Law3/e0;", "viewState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsDetailSharedStateImpl implements CarsDetailSharedState {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5597e0<SharedDetailViewState> _viewState = C5629u0.m25784a(new SharedDetailViewState(null, 1, 0 == true ? 1 : 0));

    @Override // com.expedia.cars.shared.CarsDetailSharedState
    @NotNull
    public InterfaceC5597e0<SharedDetailViewState> getViewState() {
        return this._viewState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.cars.shared.CarsDetailSharedState
    public void resetViewState() {
        getViewState().setValue(new SharedDetailViewState(null, 1, 0 == true ? 1 : 0));
    }
}
