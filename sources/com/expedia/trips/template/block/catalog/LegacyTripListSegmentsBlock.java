package com.expedia.trips.template.block.catalog;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgsKt;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.offline.TripsOfflineActionType;
import com.expedia.offline.TripsOfflineFetchAction;
import com.expedia.offline.dagger.LegacyDependencyProvider;
import com.expedia.trips.legacy.LegacyTripsFragment;
import com.expedia.trips.legacy.LegacyTripsTemplateExtensionsKt;
import com.expedia.trips.legacy.TripTemplateBlockState;
import com.expedia.trips.legacy.TripsTemplateViewState;
import com.expedia.trips.legacy.TripsTemplateViewStateKt;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import du3.C23268a;
import java.util.Iterator;
import java.util.Map;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import vj0.InterfaceC77835d;

/* compiled from: LegacyTripListSegmentsBlock.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/LegacyTripListSegmentsBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripListSegmentsBlock extends LegacyTripBlock {
    public static final int $stable = 0;

    @NotNull
    public static final LegacyTripListSegmentsBlock INSTANCE = new LegacyTripListSegmentsBlock();

    private LegacyTripListSegmentsBlock() {
        super(TripsTemplateBlockType.LEGACY_TRIP_LIST_SEGMENTS_BLOCK.getType(), null);
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(1029839671);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1029839671, i14, -1, "com.expedia.trips.template.block.catalog.LegacyTripListSegmentsBlock.compose (LegacyTripListSegmentsBlock.kt:29)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsTemplateViewState) {
                    break;
                }
            }
        }
        if (!(next instanceof TripsTemplateViewState)) {
            next = null;
        }
        TripsTemplateViewState tripsTemplateViewState = (TripsTemplateViewState) next;
        if (tripsTemplateViewState == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsTemplateViewState.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        Object config = component.getConfig();
        interfaceC3048a.mo12271u(-269907949);
        boolean zMo12268t = interfaceC3048a.mo12268t(config) | interfaceC3048a.mo12268t(tripsTemplateViewState);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Map<String, String> config2 = component.getConfig();
            if (config2 == null) {
                config2 = C41077t.m123590j();
            }
            objMo12199O = TripsTemplateViewStateKt.toBlockState$default(tripsTemplateViewState, TripsTemplateConfigExtensionsKt.getRequired(config2), null, LegacyTripsTemplateExtensionsKt.getSegments(config2), 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        TripTemplateBlockState tripTemplateBlockState = (TripTemplateBlockState) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-269899644);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripTemplateBlockState);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new LegacyTripsFragment();
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        LegacyTripsFragment legacyTripsFragment = (LegacyTripsFragment) objMo12199O2;
        interfaceC3048a.mo12262r();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(-269892558);
        if (TripsTemplateConfigExtensionsKt.getTitleSegment(component.getConfig())) {
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(-269890398);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new LegacyTripListSegmentsBlock$compose$1$1(interfaceC77835d, tripsTemplateLoadingStateProvider, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 6);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12209T(-269881620, tripTemplateBlockState.getTripsViewArgs());
        INSTANCE.ComposeLegacyView(null, legacyTripsFragment, tripTemplateBlockState, component, interfaceC3048a, ((i14 << 9) & 7168) | 24576, 1);
        interfaceC3048a.mo12219Y();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        Map<String, String> config = templateComponent.getConfig();
        if (config == null) {
            config = C41077t.m123590j();
        }
        Object objFetchViews = LegacyDependencyProvider.INSTANCE.getSduiRepository().fetchViews(new TripsOfflineFetchAction(TripsOfflineActionType.TRIPS_LIST, TripsViewArgsKt.copyWithSegments(tripsViewArgs, LegacyTripsTemplateExtensionsKt.getSegments(config))), continuation);
        return objFetchViews == C23268a.m68194g() ? objFetchViews : Unit.f159932a;
    }
}
