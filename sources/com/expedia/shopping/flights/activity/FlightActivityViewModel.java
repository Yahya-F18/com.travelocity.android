package com.expedia.shopping.flights.activity;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.legacy.data.FlightResultsMapper;
import com.expedia.shopping.flights.activity.FlightActivityViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\fR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u001b\u0010\u0011\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\f¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/shopping/flights/activity/FlightActivityViewModel;", "", "flightResultsMapper", "Lcom/expedia/legacy/data/FlightResultsMapper;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/legacy/data/FlightResultsMapper;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getFlightResultsMapper", "()Lcom/expedia/legacy/data/FlightResultsMapper;", "isFISDeeplinkDirectLaunchTnlEnabled", "", "()Z", "isFISDeeplinkDirectLaunchTnlEnabled$delegate", "Lkotlin/Lazy;", "isFlightsInfoSiteTnLEnabled", "isFlightsInfoSiteTnLEnabled$delegate", "isFlightsInfoSiteFeatureGateEnabled", "isFlightsInfoSiteFeatureGateEnabled$delegate", "isFISDeeplinkDirectLaunchEnabled", "isNewFISEnabled", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final FlightResultsMapper flightResultsMapper;

    /* renamed from: isFISDeeplinkDirectLaunchTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFISDeeplinkDirectLaunchTnlEnabled;

    /* renamed from: isFlightsInfoSiteFeatureGateEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightsInfoSiteFeatureGateEnabled;

    /* renamed from: isFlightsInfoSiteTnLEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlightsInfoSiteTnLEnabled;

    @NotNull
    private TnLEvaluator tnLEvaluator;

    public FlightActivityViewModel(@NotNull FlightResultsMapper flightResultsMapper, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(flightResultsMapper, "flightResultsMapper");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.flightResultsMapper = flightResultsMapper;
        this.tnLEvaluator = tnLEvaluator;
        this.isFISDeeplinkDirectLaunchTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: b93.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightActivityViewModel.isFISDeeplinkDirectLaunchTnlEnabled_delegate$lambda$0(this.f32528d));
            }
        });
        this.isFlightsInfoSiteTnLEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: b93.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightActivityViewModel.isFlightsInfoSiteTnLEnabled_delegate$lambda$1(this.f32529d));
            }
        });
        this.isFlightsInfoSiteFeatureGateEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: b93.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightActivityViewModel.isFlightsInfoSiteFeatureGateEnabled_delegate$lambda$2(this.f32530d));
            }
        });
    }

    private final boolean isFISDeeplinkDirectLaunchTnlEnabled() {
        return ((Boolean) this.isFISDeeplinkDirectLaunchTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFISDeeplinkDirectLaunchTnlEnabled_delegate$lambda$0(FlightActivityViewModel flightActivityViewModel) {
        return flightActivityViewModel.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FIS_DEEPLINK_DIRECT_LAUNCH_TEST, true);
    }

    private final boolean isFlightsInfoSiteFeatureGateEnabled() {
        return ((Boolean) this.isFlightsInfoSiteFeatureGateEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightsInfoSiteFeatureGateEnabled_delegate$lambda$2(FlightActivityViewModel flightActivityViewModel) {
        return flightActivityViewModel.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_FEATURE_GATE, true);
    }

    private final boolean isFlightsInfoSiteTnLEnabled() {
        return ((Boolean) this.isFlightsInfoSiteTnLEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlightsInfoSiteTnLEnabled_delegate$lambda$1(FlightActivityViewModel flightActivityViewModel) {
        return flightActivityViewModel.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_TEST, true);
    }

    @NotNull
    public final FlightResultsMapper getFlightResultsMapper() {
        return this.flightResultsMapper;
    }

    public final boolean isFISDeeplinkDirectLaunchEnabled() {
        return isFISDeeplinkDirectLaunchTnlEnabled();
    }

    public final boolean isNewFISEnabled() {
        return isFlightsInfoSiteTnLEnabled() && isFlightsInfoSiteFeatureGateEnabled();
    }
}
