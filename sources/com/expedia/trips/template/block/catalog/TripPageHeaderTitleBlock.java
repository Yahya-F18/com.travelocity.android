package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ax2.C5697w;
import cc0.SharedUIAndroid_TripsPageHeaderQuery;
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
import com.expedia.trips.provider.TripsTemplateScrollStateProvider;
import com.expedia.trips.provider.TripsTemplateScrollStateProviderKt;
import com.expedia.trips.template.TripsScreen;
import com.expedia.trips.template.TripsScreenKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripPageHeaderTitleBlock.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u00020\u0006*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripPageHeaderTitleBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lmd0/u40;", "context", "", "tripId", "tripItemId", "Lcom/expedia/trips/template/TripsScreen;", "screen", "Lcc0/a;", "getTripPageHeaderQuery", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/trips/template/TripsScreen;Landroidx/compose/runtime/a;II)Lcc0/a;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripPageHeaderTitleBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripPageHeaderTitleBlock INSTANCE = new TripPageHeaderTitleBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripPageHeaderTitleBlock() {
        super(TripsTemplateBlockType.TRIPS_PAGE_HEADER_TITLE_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compose$lambda$3$lambda$2(TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        tripsTemplateScrollStateProvider.isElevationThresholdMet().setValue(Boolean.valueOf(!CommonBlockExtensionsKt.isVisible(it, tripsTemplateScrollStateProvider.getScrollState())));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compose$lambda$5$lambda$4(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripsPageHeaderQuery sharedUIAndroid_TripsPageHeaderQuery) {
        interfaceC0087n.mo241L2(sharedUIAndroid_TripsPageHeaderQuery, cacheStrategy, fetchStrategy, true);
        return Unit.f159932a;
    }

    private final SharedUIAndroid_TripsPageHeaderQuery getTripPageHeaderQuery(ContextInput contextInput, String str, String str2, TripsScreen tripsScreen, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(991302272);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(991302272, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderTitleBlock.getTripPageHeaderQuery (TripPageHeaderTitleBlock.kt:148)");
        }
        interfaceC3048a.mo12271u(589262923);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            objMo12199O = new SharedUIAndroid_TripsPageHeaderQuery(contextInput, companion.m146519c(str), companion.m146519c(str2), TripsScreenKt.toGraphTripsScreen(tripsScreen));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripsPageHeaderQuery sharedUIAndroid_TripsPageHeaderQuery = (SharedUIAndroid_TripsPageHeaderQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripsPageHeaderQuery;
    }

    private final String getViewModelKey(TripsViewArgs tripsViewArgs) {
        return getBlockId() + "_" + TripsViewArgsExtensionsKt.getTripId(tripsViewArgs) + "}";
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(1369043359);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1369043359, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderTitleBlock.compose (TripPageHeaderTitleBlock.kt:53)");
        }
        interfaceC3048a.mo12271u(-40768609);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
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
        final TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider = (TripsTemplateScrollStateProvider) interfaceC3048a.mo12231e(TripsTemplateScrollStateProviderKt.getLocalTripsTemplateScrollStateProvider());
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        interfaceC3048a.mo12271u(-40759939);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripsViewArgs);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = INSTANCE.getViewModelKey(tripsViewArgs);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        String str = (String) objMo12199O2;
        interfaceC3048a.mo12262r();
        final InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), false, false, str, interfaceC3048a, AbstractC78634e.f322198a, 6);
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(interfaceC0087nM209701z.getState(), null, interfaceC3048a, 0, 1);
        if (interfaceC53426d3M167615b.getValue() instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), str, component);
        }
        Modifier modifierM245749c = C78237t.m245749c(Modifier.INSTANCE);
        interfaceC3048a.mo12271u(-40741820);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateScrollStateProvider);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.trips.template.block.catalog.k1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripPageHeaderTitleBlock.compose$lambda$3$lambda$2(tripsTemplateScrollStateProvider, (InterfaceC3348w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C5697w.m25920P(C3343t0.m14150a(modifierM245749c, (Function1) objMo12199O3), interfaceC53426d3M167615b, new InterfaceC35841c() { // from class: com.expedia.trips.template.block.catalog.TripPageHeaderTitleBlock.compose.2
            @Override // iz2.InterfaceC35841c
            public void invoke() {
                interfaceC53449i1.setValue(Boolean.TRUE);
            }

            @Override // iz2.InterfaceC35841c
            public void invoke(EnumC76865f fetchStrategy2) {
                Intrinsics.checkNotNullParameter(fetchStrategy2, "fetchStrategy");
                interfaceC53449i1.setValue(Boolean.TRUE);
            }
        }, null, interfaceC3048a, 0, 8);
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            interfaceC3048a2 = interfaceC3048a;
            final SharedUIAndroid_TripsPageHeaderQuery tripPageHeaderQuery = getTripPageHeaderQuery(null, TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), null, TripsScreenKt.getScreen(tripsViewArgs), interfaceC3048a2, ((i14 << 6) & 57344) | 384, 1);
            interfaceC3048a2.mo12271u(-40717575);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a2.mo12203Q(tripPageHeaderQuery);
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.trips.template.block.catalog.l1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TripPageHeaderTitleBlock.compose$lambda$5$lambda$4(interfaceC0087nM209701z, tripPageHeaderQuery);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O4, interfaceC3048a2, 0);
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else {
            interfaceC3048a2 = interfaceC3048a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        C5697w.m25928X(TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs), TripsScreenKt.toGraphTripsScreen(TripsScreenKt.getScreen(tripsViewArgs)), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 24, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-2076980623);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2076980623, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderTitleBlock.prefetch (TripPageHeaderTitleBlock.kt:106)");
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
        interfaceC3048a.mo12271u(2013396460);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripsViewArgs);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.getViewModelKey(tripsViewArgs);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        SharedUIAndroid_TripsPageHeaderQuery tripPageHeaderQuery = getTripPageHeaderQuery(null, TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), null, TripsScreenKt.getScreen(tripsViewArgs), interfaceC3048a, ((i14 << 9) & 57344) | 384, 1);
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(str);
        InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), false, false, str, interfaceC3048a, AbstractC78634e.f322198a, 6);
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        Function2<String, TemplateComponent, Unit> onLoadingComplete = tripsTemplateLoadingStateProvider.getOnLoadingComplete();
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(interfaceC0087nM209701z.getState(), null, null, null, interfaceC3048a, 0, 7).getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), str, component);
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onLoadingComplete.invoke(str, component);
        }
        interfaceC3048a.mo12271u(2013431616);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a.mo12203Q(tripPageHeaderQuery);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new TripPageHeaderTitleBlock$prefetch$1$1(interfaceC0087nM209701z, tripPageHeaderQuery, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(refreshKey, (Function2) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
