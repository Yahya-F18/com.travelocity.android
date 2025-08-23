package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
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
import com.expedia.trips.template.block.TripsTemplateContentKt;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mv2.C53246a;
import mv2.C53248c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.EnumC76865f;
import vw2.C78486i;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripOverviewTabsBlock.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u00020\u0013*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripOverviewTabsBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripOverviewTabsBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripOverviewTabsBlock INSTANCE = new TripOverviewTabsBlock();

    private TripOverviewTabsBlock() {
        super(TripsTemplateBlockType.TRIP_OVERVIEW_TABS_BLOCK.getType());
    }

    private final String getViewModelKey(TripsViewArgs.Overview overview) {
        return getBlockId() + "_" + overview.getTripViewId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$5$lambda$4(C53246a c53246a, Function2 function2, String str, TemplateComponent templateComponent, Set tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        c53246a.m167037b(tabIds);
        function2.invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$7$lambda$6(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull final TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-559267753);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-559267753, i14, -1, "com.expedia.trips.template.block.catalog.TripOverviewTabsBlock.compose (TripOverviewTabsBlock.kt:40)");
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
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        interfaceC3048a.mo12271u(-887743606);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(C66892f0.m209701z(TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), false, false, str, interfaceC3048a, AbstractC78634e.f322198a, 6).getState(), null, null, null, interfaceC3048a, 0, 7);
        interfaceC3048a.mo12271u(-887731569);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = component.getChildren();
            if (objMo12199O2 == null) {
                objMo12199O2 = C41063f.m123527n();
            }
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final List list = (List) objMo12199O2;
        interfaceC3048a.mo12262r();
        if (!list.isEmpty()) {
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
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C78486i.m246387i(C1998d1.m7350m(companion, c18518c.m48461s5(interfaceC3048a, i15), 0.0f, 2, null), interfaceC53426d3M242495c, C76975c.m241308e(139722190, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripOverviewTabsBlock$compose$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it4, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(it4, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(139722190, i16, -1, "com.expedia.trips.template.block.catalog.TripOverviewTabsBlock.compose.<anonymous>.<anonymous> (TripOverviewTabsBlock.kt:61)");
                    }
                    onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), str, component);
                    TripsTemplateContentKt.TripsTemplateBlockContent(list, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048a2, 0, 2);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), C76975c.m241308e(-575938488, true, new Function3<String, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripOverviewTabsBlock$compose$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str2, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(str2, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(String selectedTabId, InterfaceC3048a interfaceC3048a2, int i16) {
                    Object next2;
                    Intrinsics.checkNotNullParameter(selectedTabId, "selectedTabId");
                    if ((i16 & 6) == 0) {
                        i16 |= interfaceC3048a2.mo12268t(selectedTabId) ? 4 : 2;
                    }
                    if ((i16 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-575938488, i16, -1, "com.expedia.trips.template.block.catalog.TripOverviewTabsBlock.compose.<anonymous>.<anonymous> (TripOverviewTabsBlock.kt:65)");
                    }
                    interfaceC3048a2.mo12271u(-353829252);
                    boolean z14 = (i16 & 14) == 4;
                    List<TemplateComponent> list2 = list;
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        Iterator<T> it4 = list2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it4.next();
                            Map<String, String> config = ((TemplateComponent) next2).getConfig();
                            if (config != null && config.containsValue(selectedTabId)) {
                                break;
                            }
                        }
                        objMo12199O3 = (TemplateComponent) next2;
                        if (objMo12199O3 == null) {
                            objMo12199O3 = (TemplateComponent) CollectionsKt.m123361v0(list2);
                        }
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    TripsTemplateContentKt.TripsTemplateBlockContent((TemplateComponent) objMo12199O3, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048a2, 0, 2);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), null, interfaceC3048a, 3456, 16);
            C18452r.m46347a(C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "TabDivider"), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        TripsViewArgs.Overview overview = tripsViewArgs instanceof TripsViewArgs.Overview ? (TripsViewArgs.Overview) tripsViewArgs : null;
        if (overview != null) {
            C78486i.m246399u(overview.getTripViewId(), ((TripsViewArgs.Overview) tripsViewArgs).getDeepLinkQueryParams().get("defaultTabId"), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 12, null);
        }
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(478387881);
        if (C3049b.m12463J()) {
            C3049b.m12472S(478387881, i14, -1, "com.expedia.trips.template.block.catalog.TripOverviewTabsBlock.prefetch (TripOverviewTabsBlock.kt:83)");
        }
        super.prefetch(component, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        final C53246a c53246a = (C53246a) interfaceC3048a.mo12231e(C53248c.m167040c());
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
        interfaceC3048a.mo12271u(1527381103);
        boolean zMo12268t = interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(overview);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(str);
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        final Function2<String, TemplateComponent, Unit> onLoadingComplete = tripsTemplateLoadingStateProvider.getOnLoadingComplete();
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        String tripViewId = overview.getTripViewId();
        String str2 = overview.getDeepLinkQueryParams().get("defaultTabId");
        EnumC81214a enumC81214a = EnumC81214a.f335356f;
        EnumC76865f enumC76865f = EnumC76865f.f311916h;
        AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(component.getConfig());
        interfaceC3048a.mo12271u(1527407838);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c53246a) | interfaceC3048a.mo12268t(onLoadingComplete) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.trips.template.block.catalog.i1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripOverviewTabsBlock.prefetch$lambda$5$lambda$4(c53246a, onLoadingComplete, str, component, (Set) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function1 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1527412170);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(str);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.j1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripOverviewTabsBlock.prefetch$lambda$7$lambda$6(onError, component, str);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C78486i.m246385g(tripViewId, str2, null, str, refreshKey, enumC81214a, enumC76865f, batching, function1, (Function0) objMo12199O3, interfaceC3048a, (AbstractC78634e.f322198a << 21) | 1769472, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
