package com.expedia.flights.flightsInfoSite.p116di;

import androidx.view.AbstractC4086d1;
import c42.C7504d;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepositoryImpl;
import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepository;
import com.expedia.flights.flightsInfoSite.data.FlightsMetaDeeplinkResolveRepositoryImpl;
import com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteChangeFlightsHelper;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance;
import com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformanceImpl;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import e42.InterfaceC23942a;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import f42.AbstractC26353g0;
import f42.C26355h0;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;
import tz2.InterfaceC74575g;
import uz2.C76871l;
import uz2.C76874o;
import uz2.InterfaceC76870k;
import uz2.InterfaceC76873n;
import w32.C78818j;
import y32.InterfaceC84761b;
import z32.AbstractC86722e;
import z32.C86724f;

/* compiled from: FlightsInfoSiteModule.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/di/FlightsInfoSiteModule;", "", "<init>", "()V", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModelImpl;", "impl", "Landroidx/lifecycle/d1;", "provideFlightsInfoSiteViewModel", "(Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepositoryImpl;", "flightsInfoSiteRepositoryImpl", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "flightsInfoSiteRepository", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepositoryImpl;)Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteChangeFlightsHelper;", "provideFlightsInfoSiteChangeFlightsHelper", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteChangeFlightsHelper;", "Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;", "flightsLinkLauncherImpl", "Le52/e1;", "flightsLinkLauncher", "(Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;)Le52/e1;", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "provideFlightsDialogStateProvider", "()Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepositoryImpl;", "flightsMetaDeeplinkResolveRepositoryImpl", "Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;", "provideFlightsMetaDeeplinkResolveRepository", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepositoryImpl;)Lcom/expedia/flights/flightsInfoSite/data/FlightsMetaDeeplinkResolveRepository;", "Lc42/d;", "seatDetailsRepositoryImpl", "Le42/a;", "provideSeatDetailsRepository", "(Lc42/d;)Le42/a;", "Lf42/h0;", "provideSeatDetailsViewModel", "(Lf42/h0;)Landroidx/lifecycle/d1;", "Lw32/j;", "bagsDetailsRepositoryImpl", "Ly32/b;", "provideBagDetailsRepository", "(Lw32/j;)Ly32/b;", "Lz32/f;", "bagDetailsViewModelImpl", "provideBagDetailsViewModel", "(Lz32/f;)Landroidx/lifecycle/d1;", "Luz2/o;", "repo", "Luz2/n;", "provideSharedUIRepo", "(Luz2/o;)Luz2/n;", "Luz2/l;", "dataSource", "Luz2/k;", "provideSharedUIRemoteDataSource", "(Luz2/l;)Luz2/k;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Ltz2/g;", "provideContextInputProvider", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)Ltz2/g;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "providePageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformanceImpl;", "flightsInfoSitePagePerformanceImpl", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;", "provideFlightsInfoSitePerformance", "(Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformanceImpl;)Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteModule {
    public static final int $stable = 0;

    @NotNull
    public final FlightsInfoSiteRepository flightsInfoSiteRepository(@NotNull FlightsInfoSiteRepositoryImpl flightsInfoSiteRepositoryImpl) {
        Intrinsics.checkNotNullParameter(flightsInfoSiteRepositoryImpl, "flightsInfoSiteRepositoryImpl");
        return flightsInfoSiteRepositoryImpl;
    }

    @NotNull
    public final InterfaceC24057e1 flightsLinkLauncher(@NotNull FlightsLinkLauncherImpl flightsLinkLauncherImpl) {
        Intrinsics.checkNotNullParameter(flightsLinkLauncherImpl, "flightsLinkLauncherImpl");
        return flightsLinkLauncherImpl;
    }

    @NotNull
    public final InterfaceC84761b provideBagDetailsRepository(@NotNull C78818j bagsDetailsRepositoryImpl) {
        Intrinsics.checkNotNullParameter(bagsDetailsRepositoryImpl, "bagsDetailsRepositoryImpl");
        return bagsDetailsRepositoryImpl;
    }

    @ViewModelKey(AbstractC86722e.class)
    @NotNull
    public final AbstractC4086d1 provideBagDetailsViewModel(@NotNull C86724f bagDetailsViewModelImpl) {
        Intrinsics.checkNotNullParameter(bagDetailsViewModelImpl, "bagDetailsViewModelImpl");
        return bagDetailsViewModelImpl;
    }

    @NotNull
    public final InterfaceC74575g provideContextInputProvider(@NotNull final BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        return new InterfaceC74575g() { // from class: com.expedia.flights.flightsInfoSite.di.FlightsInfoSiteModule.provideContextInputProvider.1
            @Override // tz2.InterfaceC74575g
            public ContextInput contextInput() {
                return contextInputProvider.createContextInput(C41063f.m123527n());
            }
        };
    }

    @NotNull
    public final FlightsDialogStateProvider provideFlightsDialogStateProvider() {
        return new FlightsDialogStateProvider() { // from class: com.expedia.flights.flightsInfoSite.di.FlightsInfoSiteModule.provideFlightsDialogStateProvider.1
            private final SnapshotStateMap<String, Boolean> dialogState = C24080m0.f85030a.m70969b();

            @Override // com.expedia.flights.shared.dialogState.FlightsDialogStateProvider
            public SnapshotStateMap<String, Boolean> getDialogState() {
                return this.dialogState;
            }
        };
    }

    @NotNull
    public final FlightsInfoSiteChangeFlightsHelper provideFlightsInfoSiteChangeFlightsHelper(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        return new FlightsInfoSiteChangeFlightsHelper(flightsSharedViewModel);
    }

    @NotNull
    public final FlightsInfoSitePagePerformance provideFlightsInfoSitePerformance(@NotNull FlightsInfoSitePagePerformanceImpl flightsInfoSitePagePerformanceImpl) {
        Intrinsics.checkNotNullParameter(flightsInfoSitePagePerformanceImpl, "flightsInfoSitePagePerformanceImpl");
        return flightsInfoSitePagePerformanceImpl;
    }

    @ViewModelKey(FlightsInfoSiteViewModel.class)
    @NotNull
    public final AbstractC4086d1 provideFlightsInfoSiteViewModel(@NotNull FlightsInfoSiteViewModelImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final FlightsMetaDeeplinkResolveRepository provideFlightsMetaDeeplinkResolveRepository(@NotNull FlightsMetaDeeplinkResolveRepositoryImpl flightsMetaDeeplinkResolveRepositoryImpl) {
        Intrinsics.checkNotNullParameter(flightsMetaDeeplinkResolveRepositoryImpl, "flightsMetaDeeplinkResolveRepositoryImpl");
        return flightsMetaDeeplinkResolveRepositoryImpl;
    }

    @NotNull
    public final PageUsableData providePageUsableData() {
        return new PageUsableData();
    }

    @NotNull
    public final InterfaceC23942a provideSeatDetailsRepository(@NotNull C7504d seatDetailsRepositoryImpl) {
        Intrinsics.checkNotNullParameter(seatDetailsRepositoryImpl, "seatDetailsRepositoryImpl");
        return seatDetailsRepositoryImpl;
    }

    @ViewModelKey(AbstractC26353g0.class)
    @NotNull
    public final AbstractC4086d1 provideSeatDetailsViewModel(@NotNull C26355h0 impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final InterfaceC76870k provideSharedUIRemoteDataSource(@NotNull C76871l dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return dataSource;
    }

    @NotNull
    public final InterfaceC76873n provideSharedUIRepo(@NotNull C76874o repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        return repo;
    }
}
