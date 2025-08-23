package com.expedia.trips.template.block.catalog;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import oa2.C57240w;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripOverviewInsureTechBlock.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripOverviewInsureTechBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripOverviewInsureTechBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripOverviewInsureTechBlock INSTANCE = new TripOverviewInsureTechBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripOverviewInsureTechBlock() {
        super(TripsTemplateBlockType.TRIP_OVERVIEW_INSURE_TECH_BLOCK.getType());
    }

    private final String getViewModelKey(TripsViewArgs.Overview overview) {
        return getBlockId() + "_" + overview.getTripViewId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$3$lambda$2(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$5$lambda$4(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str, TemplateComponent templateComponent) {
        tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$7$lambda$6(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(277205307);
        if (C3049b.m12463J()) {
            C3049b.m12472S(277205307, i14, -1, "com.expedia.trips.template.block.catalog.TripOverviewInsureTechBlock.compose (TripOverviewInsureTechBlock.kt:33)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.Overview) {
                    break;
                }
            }
        }
        TripsViewArgs.Overview overview = (TripsViewArgs.Overview) (next instanceof TripsViewArgs.Overview ? next : null);
        if (overview == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Overview.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-918977224);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C57240w.m178452l(C78237t.m245749c(Modifier.INSTANCE), (String) objMo12199O, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), TripsTemplateConfigExtensionsKt.getReferredSource(component.getConfig()), interfaceC3048a, AbstractC78634e.f322198a << 6, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        TripsViewArgs.Overview overview = tripsViewArgs instanceof TripsViewArgs.Overview ? (TripsViewArgs.Overview) tripsViewArgs : null;
        if (overview != null) {
            C57240w.m178458r(overview.getTripViewId(), TripsTemplateConfigExtensionsKt.getReferredSource(templateComponent.getConfig()), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 12, null);
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-751156083);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-751156083, i14, -1, "com.expedia.trips.template.block.catalog.TripOverviewInsureTechBlock.prefetch (TripOverviewInsureTechBlock.kt:48)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.Overview) {
                    break;
                }
            }
        }
        TripsViewArgs.Overview overview = (TripsViewArgs.Overview) (next instanceof TripsViewArgs.Overview ? next : null);
        if (overview == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Overview.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(559618049);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        String tripViewId = overview.getTripViewId();
        String referredSource = TripsTemplateConfigExtensionsKt.getReferredSource(component.getConfig());
        EnumC81214a enumC81214a = cacheStrategy;
        EnumC76865f enumC76865f = fetchStrategy;
        AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(component.getConfig());
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        interfaceC3048a.mo12271u(559635415);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(str);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.f1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripOverviewInsureTechBlock.prefetch$lambda$3$lambda$2(tripsTemplateLoadingStateProvider, str);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0 function0 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(559642471);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.g1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripOverviewInsureTechBlock.prefetch$lambda$5$lambda$4(tripsTemplateLoadingStateProvider, str, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function0 function02 = (Function0) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(559639592);
        boolean zMo12268t4 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(str);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function0() { // from class: com.expedia.trips.template.block.catalog.h1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripOverviewInsureTechBlock.prefetch$lambda$7$lambda$6(onError, component, str);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C57240w.m178447g(tripViewId, referredSource, null, enumC81214a, enumC76865f, batching, str, refreshKey, function0, function02, (Function0) objMo12199O4, interfaceC3048a, AbstractC78634e.f322198a << 15, 0, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
