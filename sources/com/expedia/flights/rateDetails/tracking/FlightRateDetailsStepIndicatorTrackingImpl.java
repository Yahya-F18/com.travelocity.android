package com.expedia.flights.rateDetails.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightRateDetailsStepIndicatorTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\"\u0010\u001b\u001a\u00020\u001a2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001e0\u001dH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R+\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTrackingImpl;", "Lcom/expedia/flights/rateDetails/tracking/FlightRateDetailsStepIndicatorTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)V", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "getExtensions", "()Ljava/util/Map;", "extensions$delegate", "Lkotlin/Lazy;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "setPageIdentity", "", "trackClick", "clientAnalyticsList", "", "Lkotlin/Pair;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightRateDetailsStepIndicatorTrackingImpl implements FlightRateDetailsStepIndicatorTracking {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;
    private UISPrimeData.PageIdentity pageIdentity;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    public FlightRateDetailsStepIndicatorTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.parentViewProvider = parentViewProvider;
        this.extensionProvider = extensionProvider;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.tracking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightRateDetailsStepIndicatorTrackingImpl.extensions_delegate$lambda$0(this.f52138d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.tracking.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightRateDetailsStepIndicatorTrackingImpl.parentView_delegate$lambda$1(this.f52139d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(FlightRateDetailsStepIndicatorTrackingImpl flightRateDetailsStepIndicatorTrackingImpl) {
        return flightRateDetailsStepIndicatorTrackingImpl.extensionProvider.getExtension(Component.StepIndicator.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    private final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(FlightRateDetailsStepIndicatorTrackingImpl flightRateDetailsStepIndicatorTrackingImpl) {
        return flightRateDetailsStepIndicatorTrackingImpl.parentViewProvider.getParentView(flightRateDetailsStepIndicatorTrackingImpl.getExtensions());
    }

    @Override // com.expedia.flights.rateDetails.tracking.FlightRateDetailsStepIndicatorTracking
    public void setPageIdentity(@NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        this.pageIdentity = pageIdentity;
    }

    @Override // com.expedia.analytics.tracking.stepIndicator.StepIndicatorTracking
    public void trackClick(@NotNull List<Pair<String, String>> clientAnalyticsList) {
        Intrinsics.checkNotNullParameter(clientAnalyticsList, "clientAnalyticsList");
        UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
        UISPrimeData.PageIdentity pageIdentity = this.pageIdentity;
        if (pageIdentity == null) {
            Intrinsics.m123828w(CarConstants.KEY_PAGE_IDENTITY);
            pageIdentity = null;
        }
        uISPrimeTracking.trackReferrer(clientAnalyticsList, pageIdentity, getParentView(), EventType.Click.INSTANCE);
    }
}
