package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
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
import com.expedia.trips.template.TripsScreen;
import com.expedia.trips.template.TripsScreenKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expediagroup.egds.tokens.C18518c;
import hc0.SharedUIAndroid_TripsPrimersCustomerNotificationQuery;
import java.util.Iterator;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kv2.C42213h;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripsCustomerNotificationBlock.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripsCustomerNotificationBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "viewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/lang/String;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsCustomerNotificationBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripsCustomerNotificationBlock INSTANCE = new TripsCustomerNotificationBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripsCustomerNotificationBlock() {
        super(TripsTemplateBlockType.TRIP_CUSTOMER_NOTIFICATION_BLOCK.getType());
    }

    private final String viewModelKey(TripsViewArgs tripsViewArgs) {
        String str;
        String blockId = getBlockId();
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        if (tripId != null) {
            str = "_" + tripId;
        } else {
            str = null;
        }
        return blockId + str;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-910598305);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-910598305, i14, -1, "com.expedia.trips.template.block.catalog.TripsCustomerNotificationBlock.compose (TripsCustomerNotificationBlock.kt:40)");
        }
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
        if (!(next instanceof TripsViewArgs)) {
            next = null;
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) next;
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it4 = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it4.next();
                if (next2 instanceof TripsScreen) {
                    break;
                }
            }
        }
        TripsScreen tripsScreen = (TripsScreen) (next2 instanceof TripsScreen ? next2 : null);
        if (tripsScreen != null) {
            interfaceC3048a.mo12262r();
            C42213h.m132953g(C1998d1.m7352o(C78237t.m245749c(Modifier.INSTANCE), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), C42213h.m132965s(TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), viewModelKey(tripsViewArgs), interfaceC3048a, AbstractC78634e.f322198a), C42213h.m132964r(null, TripsScreenKt.toGraphTripsScreen(tripsScreen), AbstractC46506w0.INSTANCE.m146519c(TripsViewArgsExtensionsKt.getTripId(tripsViewArgs)), interfaceC3048a, 0, 1), cacheStrategy, fetchStrategy, null, interfaceC3048a, SharedUIAndroid_TripsPrimersCustomerNotificationQuery.f119595e << 6, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return;
        }
        throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsScreen.class) + " found.").toString());
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        C42213h.m132963q(TripsScreenKt.toGraphTripsScreen(TripsScreenKt.getScreen(tripsViewArgs)), TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 12, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(332041521);
        if (C3049b.m12463J()) {
            C3049b.m12472S(332041521, i14, -1, "com.expedia.trips.template.block.catalog.TripsCustomerNotificationBlock.prefetch (TripsCustomerNotificationBlock.kt:66)");
        }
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
        if (!(next instanceof TripsViewArgs)) {
            next = null;
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) next;
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it4 = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it4.next();
                if (next2 instanceof TripsScreen) {
                    break;
                }
            }
        }
        if (!(next2 instanceof TripsScreen)) {
            next2 = null;
        }
        TripsScreen tripsScreen = (TripsScreen) next2;
        if (tripsScreen == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsScreen.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        String strViewModelKey = viewModelKey(tripsViewArgs);
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(strViewModelKey);
        String refreshKey = ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getRefreshKey();
        SharedUIAndroid_TripsPrimersCustomerNotificationQuery sharedUIAndroid_TripsPrimersCustomerNotificationQueryM132964r = C42213h.m132964r(null, TripsScreenKt.toGraphTripsScreen(tripsScreen), AbstractC46506w0.INSTANCE.m146519c(TripsViewArgsExtensionsKt.getTripId(tripsViewArgs)), interfaceC3048a, 0, 1);
        InterfaceC0087n<SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> interfaceC0087nM132965s = C42213h.m132965s(TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), strViewModelKey, interfaceC3048a, AbstractC78634e.f322198a);
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM132965s.getState(), null, null, null, interfaceC3048a, 0, 7);
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        Function2<String, TemplateComponent, Unit> onLoadingComplete = ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getOnLoadingComplete();
        AbstractC76863d abstractC76863d = (AbstractC76863d) interfaceC53426d3M242495c.getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), strViewModelKey, component);
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onLoadingComplete.invoke(strViewModelKey, component);
        }
        interfaceC3048a.mo12271u(919817056);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM132965s) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripsPrimersCustomerNotificationQueryM132964r);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new TripsCustomerNotificationBlock$prefetch$1$1(interfaceC0087nM132965s, sharedUIAndroid_TripsPrimersCustomerNotificationQueryM132964r, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(refreshKey, (Function2) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
