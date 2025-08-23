package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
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
import dt2.C23140q;
import java.util.Iterator;
import k40.SharedUIAndroid_TripsMultiItemPurchaseQuery;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripHotMipBlock.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripHotMipBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripHotMipBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripHotMipBlock INSTANCE = new TripHotMipBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripHotMipBlock() {
        super(TripsTemplateBlockType.TRIP_HOT_MIP_BLOCK.getType());
    }

    private final String getViewModelKey(TripsViewArgs.Overview overview) {
        return getBlockId() + "_" + overview.getTripViewId();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(639623351);
        if (C3049b.m12463J()) {
            C3049b.m12472S(639623351, i14, -1, "com.expedia.trips.template.block.catalog.TripHotMipBlock.compose (TripHotMipBlock.kt:36)");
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
        if (!(next instanceof TripsViewArgs.Overview)) {
            next = null;
        }
        TripsViewArgs.Overview overview = (TripsViewArgs.Overview) next;
        if (overview == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Overview.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        interfaceC3048a.mo12271u(1655581146);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC0087n<SharedUIAndroid_TripsMultiItemPurchaseQuery.Data> interfaceC0087nM67810h = C23140q.m67810h(str, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, AbstractC78634e.f322198a << 3, 0);
        SharedUIAndroid_TripsMultiItemPurchaseQuery sharedUIAndroid_TripsMultiItemPurchaseQueryM67809g = C23140q.m67809g(null, overview.getTripViewId(), interfaceC3048a, 0, 1);
        if (C53493s2.m167615b(interfaceC0087nM67810h.getState(), null, interfaceC3048a, 0, 1).getValue() instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), str, component);
        }
        C23140q.m67804b(C78237t.m245749c(Modifier.INSTANCE), interfaceC0087nM67810h, sharedUIAndroid_TripsMultiItemPurchaseQueryM67809g, cacheStrategy, fetchStrategy, interfaceC3048a, SharedUIAndroid_TripsMultiItemPurchaseQuery.f149594d << 6, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        TripsViewArgs.Overview overview = tripsViewArgs instanceof TripsViewArgs.Overview ? (TripsViewArgs.Overview) tripsViewArgs : null;
        if (overview != null) {
            C23140q.m67808f(overview.getTripViewId(), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 6, null);
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(384215561);
        if (C3049b.m12463J()) {
            C3049b.m12472S(384215561, i14, -1, "com.expedia.trips.template.block.catalog.TripHotMipBlock.prefetch (TripHotMipBlock.kt:64)");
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
        interfaceC3048a.mo12271u(-1233624673);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C23140q.m67806d(null, overview.getTripViewId(), cacheStrategy, fetchStrategy, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), (String) objMo12199O, ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getRefreshKey(), interfaceC3048a, AbstractC78634e.f322198a << 12, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
