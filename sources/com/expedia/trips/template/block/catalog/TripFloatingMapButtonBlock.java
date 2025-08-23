package com.expedia.trips.template.block.catalog;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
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
import ld3.C43635d;
import ld3.EnumC43634c;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import zw2.C88823w;

/* compiled from: TripFloatingMapButtonBlock.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\tH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripFloatingMapButtonBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "", "shouldDisplayFloatingButton", "(Landroidx/compose/runtime/a;I)Z", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripFloatingMapButtonBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripFloatingMapButtonBlock INSTANCE = new TripFloatingMapButtonBlock();

    private TripFloatingMapButtonBlock() {
        super(TripsTemplateBlockType.TRIP_FLOATING_MAP_BUTTON_BLOCK.getType());
    }

    private final String getViewModelKey(TripsViewArgs tripsViewArgs) {
        return getBlockId() + "_" + TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$3$lambda$2(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str, TemplateComponent templateComponent) {
        tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$5$lambda$4(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$7$lambda$6(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    private final boolean shouldDisplayFloatingButton(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-885353744);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-885353744, i14, -1, "com.expedia.trips.template.block.catalog.TripFloatingMapButtonBlock.shouldDisplayFloatingButton (TripFloatingMapButtonBlock.kt:89)");
        }
        boolean z14 = C43635d.m137068a(interfaceC3048a, 0).ordinal() < EnumC43634c.f174740f.ordinal();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-459534241);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-459534241, i14, -1, "com.expedia.trips.template.block.catalog.TripFloatingMapButtonBlock.compose (TripFloatingMapButtonBlock.kt:37)");
        }
        if (shouldDisplayFloatingButton(interfaceC3048a, (i14 >> 6) & 14)) {
            interfaceC3048a.mo12271u(1725836851);
            Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next instanceof TripsViewArgs) {
                        break;
                    }
                }
            }
            TripsViewArgs tripsViewArgs = (TripsViewArgs) (next instanceof TripsViewArgs ? next : null);
            if (tripsViewArgs == null) {
                throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1022257137);
            boolean zMo12268t = interfaceC3048a.mo12268t(tripsViewArgs);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = INSTANCE.getViewModelKey(tripsViewArgs);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            String str = (String) objMo12199O;
            interfaceC3048a.mo12262r();
            String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
            if (tripId == null) {
                tripId = "";
            }
            C88823w.m279110A(null, null, tripId, TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs), TripsViewArgsExtensionsKt.getTags(tripsViewArgs), str, EnumC81214a.f335356f, EnumC76865f.f311916h, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, (AbstractC78634e.f322198a << 24) | 14155776, 3);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        if (tripId == null) {
            tripId = "";
        }
        C88823w.m279116G(tripId, TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs), null, null, null, 28, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(303640625);
        if (C3049b.m12463J()) {
            C3049b.m12472S(303640625, i14, -1, "com.expedia.trips.template.block.catalog.TripFloatingMapButtonBlock.prefetch (TripFloatingMapButtonBlock.kt:56)");
        }
        if (shouldDisplayFloatingButton(interfaceC3048a, (i14 >> 3) & 14)) {
            interfaceC3048a.mo12271u(1725836851);
            Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next instanceof TripsViewArgs) {
                        break;
                    }
                }
            }
            TripsViewArgs tripsViewArgs = (TripsViewArgs) (next instanceof TripsViewArgs ? next : null);
            if (tripsViewArgs == null) {
                throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(607998808);
            boolean zMo12268t = interfaceC3048a.mo12268t(tripsViewArgs);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = INSTANCE.getViewModelKey(tripsViewArgs);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final String str = (String) objMo12199O;
            interfaceC3048a.mo12262r();
            final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
            final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
            String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
            if (tripId == null) {
                tripId = "";
            }
            String tripItemId = TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs);
            String str2 = tripId;
            String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
            EnumC81214a enumC81214a = EnumC81214a.f335356f;
            EnumC76865f enumC76865f = EnumC76865f.f311916h;
            AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(component.getConfig());
            interfaceC3048a.mo12271u(608027990);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(component);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripFloatingMapButtonBlock.prefetch$lambda$3$lambda$2(tripsTemplateLoadingStateProvider, str, component);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(608022598);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(str);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripFloatingMapButtonBlock.prefetch$lambda$5$lambda$4(tripsTemplateLoadingStateProvider, str);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(608024983);
            boolean zMo12268t4 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(str);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.trips.template.block.catalog.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripFloatingMapButtonBlock.prefetch$lambda$7$lambda$6(onError, component, str);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C88823w.m279140s(null, str2, tripItemId, null, refreshKey, str, enumC81214a, enumC76865f, batching, function0, function02, (Function0) objMo12199O4, interfaceC3048a, (AbstractC78634e.f322198a << 24) | 14155776, 0, 9);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
