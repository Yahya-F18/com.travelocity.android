package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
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
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xw2.C84285f0;

/* compiled from: RequestToJoinTripBlock.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/RequestToJoinTripBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "screen", "viewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RequestToJoinTripBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final RequestToJoinTripBlock INSTANCE = new RequestToJoinTripBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private RequestToJoinTripBlock() {
        super(TripsTemplateBlockType.REQUEST_TO_JOIN_TRIP_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$2$lambda$1(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, TemplateComponent templateComponent) {
        tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(INSTANCE.getBlockId(), templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$4$lambda$3(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(INSTANCE.getBlockId());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$6$lambda$5(Function3 function3, Map map, TemplateComponent templateComponent, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(map)), INSTANCE.getBlockId(), templateComponent);
        return Unit.f159932a;
    }

    private final String viewModelKey(TripsViewArgs tripsViewArgs, String str) {
        return getBlockId() + "_" + TripsViewArgsExtensionsKt.getTripId(tripsViewArgs) + "_" + str;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(1501709471);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1501709471, i14, -1, "com.expedia.trips.template.block.catalog.RequestToJoinTripBlock.compose (RequestToJoinTripBlock.kt:34)");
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
        Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), "RequestToJoinBlock");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        String str = tripId == null ? "" : tripId;
        RequestToJoinTripBlock requestToJoinTripBlock = INSTANCE;
        String screen = TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
        C84285f0.m265242m(str, requestToJoinTripBlock.viewModelKey(tripsViewArgs, screen != null ? screen : ""), TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, AbstractC78634e.f322198a << 6, 0);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        ?? next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-2038606223);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2038606223, i14, -1, "com.expedia.trips.template.block.catalog.RequestToJoinTripBlock.prefetch (RequestToJoinTripBlock.kt:50)");
        }
        super.prefetch(component, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        interfaceC3048a.mo12271u(1725836851);
        Iterator it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs) {
                    break;
                }
            }
        }
        TripsViewArgs tripsViewArgs = next instanceof TripsViewArgs ? next : null;
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        final Map<String, String> config = component.getConfig();
        final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        if (tripId == null) {
            tripId = "";
        }
        String screen = TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
        String screen2 = TripsTemplateConfigExtensionsKt.getScreen(component.getConfig());
        String strViewModelKey = viewModelKey(tripsViewArgs, screen2 != null ? screen2 : "");
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        String str = tripId;
        EnumC81214a enumC81214a = cacheStrategy;
        EnumC76865f enumC76865f = fetchStrategy;
        AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(config);
        interfaceC3048a.mo12271u(444729676);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.trips.template.block.catalog.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RequestToJoinTripBlock.prefetch$lambda$2$lambda$1(tripsTemplateLoadingStateProvider, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0 function0 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(444732412);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RequestToJoinTripBlock.prefetch$lambda$4$lambda$3(tripsTemplateLoadingStateProvider);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0 function02 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(444727262);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(config) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.trips.template.block.catalog.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RequestToJoinTripBlock.prefetch$lambda$6$lambda$5(onError, config, component, (Throwable) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C84285f0.m265240k(null, str, screen, strViewModelKey, refreshKey, enumC81214a, enumC76865f, batching, function0, function02, (Function1) objMo12199O3, interfaceC3048a, AbstractC78634e.f322198a << 21, 0, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
