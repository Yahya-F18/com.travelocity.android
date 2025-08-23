package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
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
import jv2.C38287j0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import ra0.SharedUIAndroid_TripManageParticipantsQuery;
import rz2.C66892f0;
import rz2.C66903q;
import tv2.C74234e;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import wz2.EnumC81214a;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: TripManageParticipantsBlock.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripManageParticipantsBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripManageParticipantsBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripManageParticipantsBlock INSTANCE = new TripManageParticipantsBlock();

    private TripManageParticipantsBlock() {
        super(TripsTemplateBlockType.TRIP_MANAGE_PARTICIPANTS_BLOCK.getType());
    }

    private final String getViewModelKey(TripsViewArgs.Overview overview) {
        return getBlockId() + "_" + overview.getTripViewId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$7$lambda$6(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripManageParticipantsQuery sharedUIAndroid_TripManageParticipantsQuery, C74234e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC0087n.mo241L2(sharedUIAndroid_TripManageParticipantsQuery, EnumC81214a.f335356f, EnumC76865f.f311916h, true);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull final TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(833543667);
        if (C3049b.m12463J()) {
            C3049b.m12472S(833543667, i14, -1, "com.expedia.trips.template.block.catalog.TripManageParticipantsBlock.compose (TripManageParticipantsBlock.kt:37)");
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
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        interfaceC3048a.mo12271u(-379783076);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(C66892f0.m209701z(null, false, false, str, interfaceC3048a, 0, 7).getState(), null, null, null, interfaceC3048a, 0, 7);
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.getInserting()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        C38287j0.m114606l(interfaceC53426d3M242495c, C76975c.m241308e(972539807, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripManageParticipantsBlock$compose$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(th4, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(Throwable it4, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(it4, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(972539807, i15, -1, "com.expedia.trips.template.block.catalog.TripManageParticipantsBlock.compose.<anonymous>.<anonymous> (TripManageParticipantsBlock.kt:50)");
                }
                onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), str, component);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 48, 0);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        Intrinsics.m123813h(tripsViewArgs, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.Overview");
        C38287j0.m114591F(((TripsViewArgs.Overview) tripsViewArgs).getTripViewId(), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 6, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-194817723);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-194817723, i14, -1, "com.expedia.trips.template.block.catalog.TripManageParticipantsBlock.prefetch (TripManageParticipantsBlock.kt:57)");
        }
        super.prefetch(component, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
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
        interfaceC3048a.mo12271u(94396349);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        Object tripViewId = overview.getTripViewId();
        interfaceC3048a.mo12271u(94398934);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripViewId) | interfaceC3048a.mo12268t(contextInputM209675E);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new SharedUIAndroid_TripManageParticipantsQuery(overview.getTripViewId(), contextInputM209675E);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final SharedUIAndroid_TripManageParticipantsQuery sharedUIAndroid_TripManageParticipantsQuery = (SharedUIAndroid_TripManageParticipantsQuery) objMo12199O2;
        interfaceC3048a.mo12262r();
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        Function2<String, TemplateComponent, Unit> onLoadingComplete = tripsTemplateLoadingStateProvider.getOnLoadingComplete();
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        final InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(null, false, false, str, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209701z.getState(), null, null, null, interfaceC3048a, 0, 7);
        Object value = interfaceC53426d3M242495c.getValue();
        interfaceC3048a.mo12271u(94421368);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(interfaceC53426d3M242495c) | interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12268t(onLoadingComplete);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            Object tripManageParticipantsBlock$prefetch$1$1 = new TripManageParticipantsBlock$prefetch$1$1(interfaceC53426d3M242495c, onError, component, str, onLoadingComplete, null);
            interfaceC3048a.mo12187I(tripManageParticipantsBlock$prefetch$1$1);
            objMo12199O3 = tripManageParticipantsBlock$prefetch$1$1;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(value, (Function2) objMo12199O3, interfaceC3048a, AbstractC76863d.f311893d);
        interfaceC3048a.mo12271u(94431244);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripManageParticipantsQuery);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new TripManageParticipantsBlock$prefetch$2$1(interfaceC0087nM209701z, sharedUIAndroid_TripManageParticipantsQuery, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(refreshKey, (Function2) objMo12199O4, interfaceC3048a, 0);
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(94440396);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripManageParticipantsQuery);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O5 = new Function1() { // from class: com.expedia.trips.template.block.catalog.e1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripManageParticipantsBlock.prefetch$lambda$7$lambda$6(interfaceC0087nM209701z, sharedUIAndroid_TripManageParticipantsQuery, (C74234e) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        Function1 function1 = (Function1) objMo12199O5;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12197N(-780939221);
        Unit unit = Unit.f159932a;
        AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
        interfaceC3048a.mo12197N(-1623276805);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(abstractC84089k2M264496c) | interfaceC3048a.mo12268t(null) | interfaceC3048a.mo12268t(function1);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
            Object c18139x84f4f4b3 = new C18139x84f4f4b3(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
            interfaceC3048a.mo12187I(c18139x84f4f4b3);
            objMo12199O6 = c18139x84f4f4b3;
        }
        interfaceC3048a.mo12221Z();
        C90423g0.m167427g(unit, (Function2) objMo12199O6, interfaceC3048a, 0);
        interfaceC3048a.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
