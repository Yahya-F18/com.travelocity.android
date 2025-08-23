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
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import du3.C23268a;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyTripSegmentsBlock.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0017¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0001\u0001\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/LegacyTripSegmentsBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock;", "", "blockId", "<init>", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/trips/template/block/catalog/LegacyTripOverviewSegmentsBlock;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public abstract class LegacyTripSegmentsBlock extends LegacyTripBlock {
    public static final int $stable = 0;

    public /* synthetic */ LegacyTripSegmentsBlock(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static /* synthetic */ Object fetchBlockData$suspendImpl(LegacyTripSegmentsBlock legacyTripSegmentsBlock, TemplateComponent templateComponent, TripsViewArgs tripsViewArgs, Continuation<? super Unit> continuation) {
        Map<String, String> config = templateComponent.getConfig();
        if (config == null) {
            config = C41077t.m123590j();
        }
        Object objFetchViews = LegacyDependencyProvider.INSTANCE.getSduiRepository().fetchViews(new TripsOfflineFetchAction(TripsOfflineActionType.TRIP_OVERVIEW, TripsViewArgsKt.copyWithSegments(tripsViewArgs, LegacyTripsTemplateExtensionsKt.getSegments(config))), continuation);
        return objFetchViews == C23268a.m68194g() ? objFetchViews : Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(1849757755);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1849757755, i14, -1, "com.expedia.trips.template.block.catalog.LegacyTripSegmentsBlock.compose (LegacyTripSegmentsBlock.kt:21)");
        }
        interfaceC3048a.mo12271u(-878933918);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new LegacyTripsFragment();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        LegacyTripsFragment legacyTripsFragment = (LegacyTripsFragment) objMo12199O;
        interfaceC3048a.mo12262r();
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
        TripsTemplateViewState tripsTemplateViewState = (TripsTemplateViewState) (next instanceof TripsTemplateViewState ? next : null);
        if (tripsTemplateViewState == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsTemplateViewState.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        Object config = component.getConfig();
        interfaceC3048a.mo12271u(-878929615);
        boolean zMo12268t = interfaceC3048a.mo12268t(config) | interfaceC3048a.mo12268t(tripsTemplateViewState);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            Map<String, String> config2 = component.getConfig();
            if (config2 == null) {
                config2 = C41077t.m123590j();
            }
            objMo12199O2 = TripsTemplateViewStateKt.toBlockState$default(tripsTemplateViewState, TripsTemplateConfigExtensionsKt.getRequired(config2), null, LegacyTripsTemplateExtensionsKt.getSegments(config2), 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        ComposeLegacyView(null, legacyTripsFragment, (TripTemplateBlockState) objMo12199O2, component, interfaceC3048a, ((i14 << 9) & 7168) | ((i14 << 6) & 57344), 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        return fetchBlockData$suspendImpl(this, templateComponent, tripsViewArgs, continuation);
    }

    private LegacyTripSegmentsBlock(String str) {
        super(str, null);
    }
}
