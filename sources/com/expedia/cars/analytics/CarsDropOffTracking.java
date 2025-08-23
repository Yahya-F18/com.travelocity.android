package com.expedia.cars.analytics;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.cars.common.CarsPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsDropOffTracking.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/analytics/CarsDropOffTracking;", "Lcom/expedia/cars/analytics/CarsBaseTrackingImpl;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "pageIdentityProvider", "Lcom/expedia/cars/common/CarsPageIdentityProvider;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "appAnalytics", "Lcom/expedia/analytics/legacy/AppAnalytics;", "carsPageLoadOmnitureTracking", "Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTracking;", "firebaseCrashlyticsLogger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "<init>", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/cars/common/CarsPageIdentityProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTracking;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "getExtensions", "()Ljava/util/Map;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsDropOffTracking extends CarsBaseTrackingImpl {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarsDropOffTracking(@NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull CarsPageIdentityProvider pageIdentityProvider, @NotNull ExtensionProvider extensionProvider, @NotNull AppAnalytics appAnalytics, @NotNull CarsPageLoadOmnitureTracking carsPageLoadOmnitureTracking, @NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        super(parentViewProvider, uisPrimeTracking, pageIdentityProvider, appAnalytics, carsPageLoadOmnitureTracking, firebaseCrashlyticsLogger);
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(carsPageLoadOmnitureTracking, "carsPageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "firebaseCrashlyticsLogger");
        this.extensionProvider = extensionProvider;
    }

    @Override // com.expedia.cars.analytics.CarsBaseTrackingImpl
    public Map<String, Object> getExtensions() {
        return this.extensionProvider.getExtension(Component.CarDropOffResults.INSTANCE);
    }
}
