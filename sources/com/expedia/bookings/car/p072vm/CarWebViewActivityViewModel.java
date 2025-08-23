package com.expedia.bookings.car.p072vm;

import com.expedia.bookings.car.dependency.CarDependencySource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarWebViewActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/car/vm/CarWebViewActivityViewModel;", "", "carDependencySource", "Lcom/expedia/bookings/car/dependency/CarDependencySource;", "<init>", "(Lcom/expedia/bookings/car/dependency/CarDependencySource;)V", "getCarDependencySource", "()Lcom/expedia/bookings/car/dependency/CarDependencySource;", "carWebViewViewModel", "Lcom/expedia/bookings/car/vm/CarWebViewViewModelImpl;", "getCarWebViewViewModel", "()Lcom/expedia/bookings/car/vm/CarWebViewViewModelImpl;", "onDestroy", "", "trackCarWebViewBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarWebViewActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CarDependencySource carDependencySource;

    @NotNull
    private final CarWebViewViewModelImpl carWebViewViewModel;

    public CarWebViewActivityViewModel(@NotNull CarDependencySource carDependencySource) {
        Intrinsics.checkNotNullParameter(carDependencySource, "carDependencySource");
        this.carDependencySource = carDependencySource;
        this.carWebViewViewModel = new CarWebViewViewModelImpl(carDependencySource.getNoOpAccountRefresher(), carDependencySource.getUserStateManager(), carDependencySource.getPointOfSale(), carDependencySource.getItinConfirmationActivityLauncher(), carDependencySource.getWebViewConfirmationUtils(), carDependencySource.getUserLoginStateChangeListener(), carDependencySource.getEndpointProviderInterface(), carDependencySource.getAppTestingStateSource(), carDependencySource.getWebViewHeaderProvider(), carDependencySource.getRemoteLogger(), carDependencySource.getWebCheckoutCookieManager());
    }

    @NotNull
    public final CarDependencySource getCarDependencySource() {
        return this.carDependencySource;
    }

    @NotNull
    public final CarWebViewViewModelImpl getCarWebViewViewModel() {
        return this.carWebViewViewModel;
    }

    public final void onDestroy() {
        this.carDependencySource.getCarTracking().trackAppCarWebViewClose();
        this.carWebViewViewModel.onDestroy();
    }

    public final void trackCarWebViewBack() {
        this.carDependencySource.getCarTracking().trackAppCarWebViewBack();
    }
}
