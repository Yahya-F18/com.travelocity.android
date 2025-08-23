package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2740g;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgsKt;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.offline.TripsOfflineActionType;
import com.expedia.offline.TripsOfflineFetchAction;
import com.expedia.offline.dagger.LegacyDependencyProvider;
import com.expedia.trips.legacy.LegacyTripsNavBarFragment;
import com.expedia.trips.legacy.LegacyTripsTemplateExtensionsKt;
import com.expedia.trips.legacy.TripTemplateBlockState;
import com.expedia.trips.legacy.TripsTemplateViewState;
import com.expedia.trips.legacy.TripsTemplateViewStateKt;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateScrollStateProvider;
import com.expedia.trips.provider.TripsTemplateScrollStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: LegacyTripsNavBarBlock.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/LegacyTripsNavBarBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LegacyTripsNavBarBlock extends LegacyTripBlock {
    public static final int $stable = 0;

    @NotNull
    public static final LegacyTripsNavBarBlock INSTANCE = new LegacyTripsNavBarBlock();

    private LegacyTripsNavBarBlock() {
        super(TripsTemplateBlockType.LEGACY_TRIP_NAV_BAR.getType(), null);
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull final TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(1626357791);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1626357791, i14, -1, "com.expedia.trips.template.block.catalog.LegacyTripsNavBarBlock.compose (LegacyTripsNavBarBlock.kt:36)");
        }
        TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider = (TripsTemplateScrollStateProvider) interfaceC3048a.mo12231e(TripsTemplateScrollStateProviderKt.getLocalTripsTemplateScrollStateProvider());
        interfaceC3048a.mo12271u(723803783);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new LegacyTripsNavBarFragment();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final LegacyTripsNavBarFragment legacyTripsNavBarFragment = (LegacyTripsNavBarFragment) objMo12199O;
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
        interfaceC3048a.mo12271u(723808301);
        boolean zMo12268t = interfaceC3048a.mo12268t(config) | interfaceC3048a.mo12268t(tripsTemplateViewState);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            Map<String, String> config2 = component.getConfig();
            if (config2 == null) {
                config2 = C41077t.m123590j();
            }
            boolean required = TripsTemplateConfigExtensionsKt.getRequired(config2);
            List<String> segments = LegacyTripsTemplateExtensionsKt.getSegments(config2);
            if (segments.isEmpty()) {
                segments = C41062e.m123518e("header");
            }
            objMo12199O2 = TripsTemplateViewStateKt.toBlockState$default(tripsTemplateViewState, required, null, segments, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final TripTemplateBlockState tripTemplateBlockState = (TripTemplateBlockState) objMo12199O2;
        interfaceC3048a.mo12262r();
        Modifier.Companion companion = Modifier.INSTANCE;
        float f14 = 0;
        float fM134762p = C42759h.m134762p(f14);
        Color.Companion companion2 = Color.INSTANCE;
        C2740g.m10821b(C3519q2.m15206a(C3274k.m13892a(BorderKt.m6646h(companion, fM134762p, companion2.m13137g(), null, 4, null), 1.0f), getBlockId() + "TopAppBar"), companion2.m13137g(), 0L, LegacyTripsNavBarBlockKt.getElevation(tripsTemplateScrollStateProvider.getScrollState()), C1998d1.m7338a(C42759h.m134762p(f14)), C76975c.m241308e(-1972149874, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.LegacyTripsNavBarBlock.compose.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC2035o1, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2035o1 TopAppBar, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
                if ((i15 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1972149874, i15, -1, "com.expedia.trips.template.block.catalog.LegacyTripsNavBarBlock.compose.<anonymous> (LegacyTripsNavBarBlock.kt:57)");
                }
                final LegacyTripsNavBarFragment legacyTripsNavBarFragment2 = legacyTripsNavBarFragment;
                final TripTemplateBlockState tripTemplateBlockState2 = tripTemplateBlockState;
                final TemplateComponent templateComponent = component;
                C2774l3.m10993a(null, null, 0L, 0L, null, 0.0f, C76975c.m241308e(-1912548662, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.LegacyTripsNavBarBlock.compose.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                        invoke(interfaceC3048a3, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                            interfaceC3048a3.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1912548662, i16, -1, "com.expedia.trips.template.block.catalog.LegacyTripsNavBarBlock.compose.<anonymous>.<anonymous> (LegacyTripsNavBarBlock.kt:58)");
                        }
                        LegacyTripsNavBarBlock.INSTANCE.ComposeLegacyView(null, legacyTripsNavBarFragment2, tripTemplateBlockState2, templateComponent, interfaceC3048a3, 24576, 1);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a2, 54), interfaceC3048a2, 1572864, 63);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 221232, 4);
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
        Object objFetchViews = LegacyDependencyProvider.INSTANCE.getSduiRepository().fetchViews(new TripsOfflineFetchAction(TripsOfflineActionType.TRIP_ITEM_DETAILS, TripsViewArgsKt.copyWithSegments(tripsViewArgs, LegacyTripsTemplateExtensionsKt.getSegments(config))), continuation);
        return objFetchViews == C23268a.m68194g() ? objFetchViews : Unit.f159932a;
    }
}
