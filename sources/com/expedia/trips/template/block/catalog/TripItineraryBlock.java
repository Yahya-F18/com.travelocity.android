package com.expedia.trips.template.block.catalog;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import av2.TripsItineraryTemplateChangedPayload;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.offline.TripsOfflineDataFetchHandler;
import com.expedia.offline.dagger.LegacyDependencyProvider;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.local.itinbuilder.TripItinBuilderPreferences;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw2.C61366d3;
import tv2.C74255o0;
import tv2.C74270w;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.C84086k;

/* compiled from: TripItineraryBlock.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u00020 *\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripItineraryBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/catalog/TripItineraryBlock$ItinBuilderPrefetcherViewModel;", "viewModel", "", "ItinBuilderView", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/catalog/TripItineraryBlock$ItinBuilderPrefetcherViewModel;Landroidx/compose/runtime/a;II)V", "ItinBuilderPrefetcher", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "args", "SubscribeSignal", "(Lcom/expedia/trips/template/block/catalog/TripItineraryBlock$ItinBuilderPrefetcherViewModel;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;)Ljava/lang/String;", "viewModelKey", "ItinBuilderPrefetcherViewModel", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripItineraryBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripItineraryBlock INSTANCE = new TripItineraryBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    /* compiled from: TripItineraryBlock.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripItineraryBlock$ItinBuilderPrefetcherViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;", "preferences", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "<init>", "(Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "", "tripId", "Law3/i;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "getPreferences", "(Ljava/lang/String;)Law3/i;", "", "clearPreferences", "(Ljava/lang/String;)V", "itinPreferences", "updatePreferences", "(Ljava/lang/String;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;)V", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ItinBuilderPrefetcherViewModel extends AbstractC4086d1 {
        public static final int $stable = 8;

        @NotNull
        private final TripItinBuilderUserPreferencesDataSource preferences;

        @NotNull
        private final UserState userState;

        public ItinBuilderPrefetcherViewModel(@NotNull TripItinBuilderUserPreferencesDataSource preferences, @NotNull UserState userState) {
            Intrinsics.checkNotNullParameter(preferences, "preferences");
            Intrinsics.checkNotNullParameter(userState, "userState");
            this.preferences = preferences;
            this.userState = userState;
        }

        public final void clearPreferences(@NotNull String tripId) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            String expediaUserId = this.userState.getExpediaUserId();
            if (expediaUserId != null) {
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new C18136xe2df3697(this, expediaUserId, tripId, null), 3, null);
            }
        }

        @NotNull
        public final InterfaceC5604i<TripItinBuilderPreferences> getPreferences(@NotNull String tripId) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            TripItinBuilderUserPreferencesDataSource tripItinBuilderUserPreferencesDataSource = this.preferences;
            String expediaUserId = this.userState.getExpediaUserId();
            if (expediaUserId == null) {
                expediaUserId = "";
            }
            return tripItinBuilderUserPreferencesDataSource.tripItinBuilderUserPreferences(expediaUserId, tripId);
        }

        public final void updatePreferences(@NotNull String tripId, @NotNull TripItinBuilderPreferences itinPreferences) {
            Intrinsics.checkNotNullParameter(tripId, "tripId");
            Intrinsics.checkNotNullParameter(itinPreferences, "itinPreferences");
            String expediaUserId = this.userState.getExpediaUserId();
            if (expediaUserId != null) {
                C84086k.m264625d(C4089e1.m18680a(this), null, null, new C18137x8c446f37(this, expediaUserId, tripId, itinPreferences, null), 3, null);
            }
        }
    }

    private TripItineraryBlock() {
        super(TripsTemplateBlockType.TRIP_OVERVIEW_ITINERARY_BUILDER_BLOCK.getType());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void ItinBuilderPrefetcher(final com.expedia.bookings.data.template.TemplateComponent r22, com.expedia.trips.template.block.catalog.TripItineraryBlock.ItinBuilderPrefetcherViewModel r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.TripItineraryBlock.ItinBuilderPrefetcher(com.expedia.bookings.data.template.TemplateComponent, com.expedia.trips.template.block.catalog.TripItineraryBlock$ItinBuilderPrefetcherViewModel, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItinBuilderPrefetcher$lambda$10$lambda$9(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItinBuilderPrefetcher$lambda$11(TripItineraryBlock tripItineraryBlock, TemplateComponent templateComponent, ItinBuilderPrefetcherViewModel itinBuilderPrefetcherViewModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripItineraryBlock.ItinBuilderPrefetcher(templateComponent, itinBuilderPrefetcherViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItinBuilderPrefetcher$lambda$6$lambda$5(Function2 function2, String str, TemplateComponent templateComponent) {
        function2.invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItinBuilderPrefetcher$lambda$8$lambda$7(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(str);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void ItinBuilderView(final com.expedia.bookings.data.template.TemplateComponent r19, com.expedia.trips.template.block.catalog.TripItineraryBlock.ItinBuilderPrefetcherViewModel r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.TripItineraryBlock.ItinBuilderView(com.expedia.bookings.data.template.TemplateComponent, com.expedia.trips.template.block.catalog.TripItineraryBlock$ItinBuilderPrefetcherViewModel, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItinBuilderView$lambda$2(TripItineraryBlock tripItineraryBlock, TemplateComponent templateComponent, ItinBuilderPrefetcherViewModel itinBuilderPrefetcherViewModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripItineraryBlock.ItinBuilderView(templateComponent, itinBuilderPrefetcherViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc  */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void SubscribeSignal(final com.expedia.trips.template.block.catalog.TripItineraryBlock.ItinBuilderPrefetcherViewModel r18, com.expedia.bookings.androidcommon.navigation.TripsViewArgs.Overview r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.template.block.catalog.TripItineraryBlock.SubscribeSignal(com.expedia.trips.template.block.catalog.TripItineraryBlock$ItinBuilderPrefetcherViewModel, com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Overview, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$13$lambda$12(ItinBuilderPrefetcherViewModel itinBuilderPrefetcherViewModel, TripsViewArgs.Overview overview, C74270w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TripsItineraryTemplateChangedPayload c5465fM234040a = it.getPayload();
        if (c5465fM234040a == null) {
            return Unit.f159932a;
        }
        itinBuilderPrefetcherViewModel.updatePreferences(overview.getTripViewId(), new TripItinBuilderPreferences(c5465fM234040a.getAiEnhancementDisabled()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$15$lambda$14(ItinBuilderPrefetcherViewModel itinBuilderPrefetcherViewModel, TripsViewArgs.Overview overview, C74255o0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        itinBuilderPrefetcherViewModel.clearPreferences(overview.getTripViewId());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubscribeSignal$lambda$16(TripItineraryBlock tripItineraryBlock, ItinBuilderPrefetcherViewModel itinBuilderPrefetcherViewModel, TripsViewArgs.Overview overview, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripItineraryBlock.SubscribeSignal(itinBuilderPrefetcherViewModel, overview, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private final String getViewModelKey(TripsViewArgs.Overview overview) {
        return getBlockId() + "_" + overview.getTripViewId();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(525955391);
        if (C3049b.m12463J()) {
            C3049b.m12472S(525955391, i14, -1, "com.expedia.trips.template.block.catalog.TripItineraryBlock.compose (TripItineraryBlock.kt:51)");
        }
        ItinBuilderView(component, null, interfaceC3048a, i14 & 910, 2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        TripsOfflineDataFetchHandler sduiRepository = LegacyDependencyProvider.INSTANCE.getSduiRepository();
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        if (tripId == null) {
            tripId = "";
        }
        TripItinBuilderPreferences tripItinBuilderPreferences = sduiRepository.readTripItinBuilderPreferences(tripId);
        boolean aiEnhancementDisabled = tripItinBuilderPreferences != null ? tripItinBuilderPreferences.getAiEnhancementDisabled() : true;
        String tripId2 = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        C61366d3.m191772M(tripId2 == null ? "" : tripId2, Boxing.m123669a(aiEnhancementDisabled), null, null, null, 28, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-1713081071);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1713081071, i14, -1, "com.expedia.trips.template.block.catalog.TripItineraryBlock.prefetch (TripItineraryBlock.kt:56)");
        }
        ItinBuilderPrefetcher(component, null, interfaceC3048a, (i14 & 14) | ((i14 << 3) & 896), 2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
