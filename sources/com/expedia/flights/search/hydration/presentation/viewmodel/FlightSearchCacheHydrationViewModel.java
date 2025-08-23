package com.expedia.flights.search.hydration.presentation.viewmodel;

import androidx.view.AbstractC4086d1;
import com.expedia.analytics.RemoteLoggerExtensionsKt;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.search.hydration.domain.useCases.HydrateCacheUseCase;
import com.expedia.flights.search.hydration.presentation.viewmodel.FlightSearchCacheHydrationViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;

/* compiled from: FlightSearchCacheHydrationViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/flights/search/hydration/presentation/viewmodel/FlightSearchCacheHydrationViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "bexApiContextInputProvider", "Lcom/expedia/flights/search/hydration/domain/useCases/HydrateCacheUseCase;", "hydrateCacheUseCase", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/search/hydration/domain/useCases/HydrateCacheUseCase;)V", "", "makeHydrationCall", "()V", "onCleared", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/search/hydration/domain/useCases/HydrateCacheUseCase;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "", "flightCacheHydrationEnabled$delegate", "Lkotlin/Lazy;", "getFlightCacheHydrationEnabled", "()Z", "flightCacheHydrationEnabled", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchCacheHydrationViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider bexApiContextInputProvider;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: flightCacheHydrationEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightCacheHydrationEnabled;

    @NotNull
    private final HydrateCacheUseCase hydrateCacheUseCase;

    public FlightSearchCacheHydrationViewModel(@NotNull final TnLEvaluator tnLEvaluator, @NotNull RemoteLogger remoteLogger, @NotNull BexApiContextInputProvider bexApiContextInputProvider, @NotNull HydrateCacheUseCase hydrateCacheUseCase) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(bexApiContextInputProvider, "bexApiContextInputProvider");
        Intrinsics.checkNotNullParameter(hydrateCacheUseCase, "hydrateCacheUseCase");
        this.bexApiContextInputProvider = bexApiContextInputProvider;
        this.hydrateCacheUseCase = hydrateCacheUseCase;
        this.compositeDisposable = new C83961b();
        this.flightCacheHydrationEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: o73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightSearchCacheHydrationViewModel.flightCacheHydrationEnabled_delegate$lambda$0(tnLEvaluator));
            }
        });
        TnLMVTValue tnLMVTValue = TnLMVTValue.FLIGHTS_CACHE_HYDRATION;
        tnLEvaluator.report(tnLMVTValue);
        RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(remoteLogger, tnLEvaluator, tnLMVTValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flightCacheHydrationEnabled_delegate$lambda$0(TnLEvaluator tnLEvaluator) {
        return TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.FLIGHTS_CACHE_HYDRATION, false, 2, null);
    }

    private final boolean getFlightCacheHydrationEnabled() {
        return ((Boolean) this.flightCacheHydrationEnabled.getValue()).booleanValue();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void makeHydrationCall() {
        if (getFlightCacheHydrationEnabled()) {
            this.compositeDisposable.mo25118a(this.hydrateCacheUseCase.execute(this.bexApiContextInputProvider.getContextInput()));
        }
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}
