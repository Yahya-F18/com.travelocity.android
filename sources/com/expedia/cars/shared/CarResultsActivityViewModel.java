package com.expedia.cars.shared;

import androidx.view.AbstractC4086d1;
import androidx.view.C4135s0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.telemetry.CarsDetailDeeplink;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarResultsActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/cars/shared/CarResultsActivityViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "carsTelemetryLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/cars/telemetry/CarsTelemetryLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "getMinimumZoomLevel", "()F", "Landroidx/lifecycle/s0;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarResultsActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final CarsTelemetryLogger carsTelemetryLogger;

    @NotNull
    private final C4135s0 savedStateHandle;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CarResultsActivityViewModel(@NotNull C4135s0 savedStateHandle, @NotNull CarsTelemetryLogger carsTelemetryLogger, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "carsTelemetryLogger");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.savedStateHandle = savedStateHandle;
        this.carsTelemetryLogger = carsTelemetryLogger;
        this.tnLEvaluator = tnLEvaluator;
        if (StringExtensionsKt.isDetailUrl((String) savedStateHandle.m18773g("carSearchPageUrl"))) {
            carsTelemetryLogger.log(new CarsDetailDeeplink(), C41076s.m123584f(new Pair(CarConstants.DETAIL_DEEPLINK, CarConstants.DETAIL_DEEPLINK)));
        }
    }

    public final float getMinimumZoomLevel() {
        return EvaluationDataExtensionsKt.isVariant(this.tnLEvaluator.evaluateAndLog(TnLMVTValue.CARS_APP_HYGIENE_ISSUES_MAPVIEW_ZOOM_LEVEL.getExperimentId())) ? 10.0f : 0.0f;
    }
}
