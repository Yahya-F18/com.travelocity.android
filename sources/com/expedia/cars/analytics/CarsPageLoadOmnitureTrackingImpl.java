package com.expedia.cars.analytics;

import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsPageLoadOmnitureTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTrackingImpl;", "Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTracking;", "carsOmnitureTracking", "Lcom/expedia/cars/analytics/CarsOmnitureTracking;", "<init>", "(Lcom/expedia/cars/analytics/CarsOmnitureTracking;)V", "getCarsOmnitureTracking", "()Lcom/expedia/cars/analytics/CarsOmnitureTracking;", "trackBEXAPIResults", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsPageLoadOmnitureTrackingImpl implements CarsPageLoadOmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    private final CarsOmnitureTracking carsOmnitureTracking;

    public CarsPageLoadOmnitureTrackingImpl(@NotNull CarsOmnitureTracking carsOmnitureTracking) {
        Intrinsics.checkNotNullParameter(carsOmnitureTracking, "carsOmnitureTracking");
        this.carsOmnitureTracking = carsOmnitureTracking;
    }

    @NotNull
    public final CarsOmnitureTracking getCarsOmnitureTracking() {
        return this.carsOmnitureTracking;
    }

    @Override // com.expedia.cars.analytics.CarsPageLoadOmnitureTracking
    public void trackBEXAPIResults(@NotNull Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.carsOmnitureTracking.trackBEXAPIResults(extensions);
    }
}
