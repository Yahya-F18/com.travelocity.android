package com.expedia.trips.template.block.catalog;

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
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expedia.trips.template.block.TripsTemplateContentKt;
import java.util.List;
import java.util.Set;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import tw2.C74316g;
import tw2.C74317h;
import uz2.EnumC76865f;
import vq1.C78237t;
import wz2.EnumC81214a;

/* compiled from: TripListTabsBlock.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0016\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripListTabsBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "Lcom/expedia/bookings/data/template/TemplateComponent;", "children", "", "SelectedTab", "(ILjava/util/List;Landroidx/compose/runtime/a;I)V", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripListTabsBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripListTabsBlock INSTANCE = new TripListTabsBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripListTabsBlock() {
        super(TripsTemplateBlockType.TRIP_LIST_TABS_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SelectedTab(final int i14, final List<TemplateComponent> list, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2058284310);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2058284310, i16, -1, "com.expedia.trips.template.block.catalog.TripListTabsBlock.SelectedTab (TripListTabsBlock.kt:64)");
            }
            interfaceC3048aMo12172C.mo12271u(1725180141);
            boolean z14 = (i16 & 14) == 4;
            TemplateComponent templateComponentMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || templateComponentMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                templateComponentMo12199O = list.get(C41123b.m123974l(C41123b.m123969g(i14, 0), list.size() - 1));
                interfaceC3048aMo12172C.mo12187I(templateComponentMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsTemplateContentKt.TripsTemplateBlockContent((TemplateComponent) templateComponentMo12199O, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripListTabsBlock.SelectedTab$lambda$4(this.f55205d, i14, list, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectedTab$lambda$4(TripListTabsBlock tripListTabsBlock, int i14, List list, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        tripListTabsBlock.SelectedTab(i14, list, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$7$lambda$6(Function2 function2, String str, TemplateComponent templateComponent, Set it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$9$lambda$8(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull final TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-1673808607);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1673808607, i14, -1, "com.expedia.trips.template.block.catalog.TripListTabsBlock.compose (TripListTabsBlock.kt:34)");
        }
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        String screen = TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
        interfaceC3048a.mo12271u(-28205394);
        boolean zMo12268t = interfaceC3048a.mo12268t(screen);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getBlockId() + "_" + TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(C74317h.m234106f(str, null, interfaceC3048a, 0, 2).getState(), null, null, null, interfaceC3048a, 0, 7);
        interfaceC3048a.mo12271u(-28194154);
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
            C74316g.m234092e(C78237t.m245749c(companion), interfaceC53426d3M242495c, C76975c.m241308e(1060900856, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripListTabsBlock$compose$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1060900856, i15, -1, "com.expedia.trips.template.block.catalog.TripListTabsBlock.compose.<anonymous>.<anonymous> (TripListTabsBlock.kt:49)");
                    }
                    onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), str, component);
                    TripsTemplateContentKt.TripsTemplateBlockContent(list, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048a2, 0, 2);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), C76975c.m241308e(762490538, true, new Function3<Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripListTabsBlock$compose$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a2, Integer num2) {
                    invoke(num.intValue(), interfaceC3048a2, num2.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(int i15, InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 6) == 0) {
                        i16 |= interfaceC3048a2.mo12283y(i15) ? 4 : 2;
                    }
                    if ((i16 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(762490538, i16, -1, "com.expedia.trips.template.block.catalog.TripListTabsBlock.compose.<anonymous>.<anonymous> (TripListTabsBlock.kt:53)");
                    }
                    TripListTabsBlock.INSTANCE.SelectedTab(i15, list, interfaceC3048a2, (i16 & 14) | 384);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 3456, 0);
            interfaceC3048a.mo12244l();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        C74317h.m234102b(null, cacheStrategy, fetchStrategy, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()));
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-822508173);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-822508173, i14, -1, "com.expedia.trips.template.block.catalog.TripListTabsBlock.prefetch (TripListTabsBlock.kt:72)");
        }
        super.prefetch(component, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        Object screen = TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
        interfaceC3048a.mo12271u(-1891335139);
        boolean zMo12268t = interfaceC3048a.mo12268t(screen);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getBlockId() + "_" + TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(str);
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        final Function2<String, TemplateComponent, Unit> onLoadingComplete = tripsTemplateLoadingStateProvider.getOnLoadingComplete();
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        EnumC81214a enumC81214a = cacheStrategy;
        EnumC76865f enumC76865f = fetchStrategy;
        interfaceC3048a.mo12271u(-1891312506);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(onLoadingComplete) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.trips.template.block.catalog.c1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripListTabsBlock.prefetch$lambda$7$lambda$6(onLoadingComplete, str, component, (Set) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function1 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1891309381);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(str);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.d1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripListTabsBlock.prefetch$lambda$9$lambda$8(onError, component, str);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C74317h.m234101a(null, null, enumC81214a, enumC76865f, null, str, refreshKey, function1, (Function0) objMo12199O3, interfaceC3048a, 48, 17);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
