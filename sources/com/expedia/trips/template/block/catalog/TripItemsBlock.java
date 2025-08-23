package com.expedia.trips.template.block.catalog;

import android.location.Location;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.C5521j0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.offline.dagger.LegacyDependencyProvider;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.provider.TripsLocationProvider;
import com.expedia.trips.provider.TripsLocationProviderKt;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CoordinatesInput;
import md0.TripsItemsGroupFilterInput;
import md0.TripsItemsGroupInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripItemsBlock.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0014\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripItemsBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "", "viewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Overview;Lcom/expedia/bookings/data/template/TemplateComponent;)Ljava/lang/String;", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripItemsBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripItemsBlock INSTANCE = new TripItemsBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripItemsBlock() {
        super(TripsTemplateBlockType.TRIP_ITEMS_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$11$lambda$10(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str, TemplateComponent templateComponent) {
        tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$13$lambda$12(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$9$lambda$8(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(str);
        return Unit.f159932a;
    }

    private final String viewModelKey(TripsViewArgs.Overview overview, TemplateComponent templateComponent) {
        String str;
        String blockId = getBlockId();
        String tripViewId = overview.getTripViewId();
        Map<String, String> config = templateComponent.getConfig();
        if (config != null) {
            str = "_" + ArraysKt___ArraysKt.m123285w0(TripsTemplateConfigExtensionsKt.getTripItemGroups(config), null, null, null, 0, null, null, 63, null);
        } else {
            str = null;
        }
        return blockId + "_" + tripViewId + str;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-1927153185);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1927153185, i14, -1, "com.expedia.trips.template.block.catalog.TripItemsBlock.compose (TripItemsBlock.kt:39)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof TripsViewArgs.Overview) {
                    break;
                }
            } else {
                next = null;
                break;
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
        interfaceC3048a.mo12271u(886265927);
        boolean zMo12268t = interfaceC3048a.mo12268t(component) | interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.viewModelKey(overview, component);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(886269441);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            Map<String, String>[] tripItemGroups = TripsTemplateConfigExtensionsKt.getTripItemGroups(component.getConfig());
            ArrayList arrayList = new ArrayList(tripItemGroups.length);
            for (Map<String, String> map : tripItemGroups) {
                String str2 = map.get("type");
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                String str4 = map.get("value");
                if (str4 != null) {
                    str3 = str4;
                }
                arrayList.add(new TripsItemsGroupFilterInput(str2, str3));
            }
            objMo12199O2 = C41062e.m123518e(new TripsItemsGroupInput(arrayList, null, 2, null));
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C5521j0.m25457u(C78237t.m245749c(Modifier.INSTANCE), str, overview.getTripViewId(), (List) objMo12199O2, TripsViewArgsExtensionsKt.getTags(overview), cacheStrategy, fetchStrategy, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, AbstractC78634e.f322198a << 21, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        Map<String, String>[] tripItemGroups = TripsTemplateConfigExtensionsKt.getTripItemGroups(templateComponent.getConfig());
        ArrayList arrayList = new ArrayList(tripItemGroups.length);
        for (Map<String, String> map : tripItemGroups) {
            String str = map.get("type");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = map.get("value");
            if (str3 != null) {
                str2 = str3;
            }
            arrayList.add(new TripsItemsGroupFilterInput(str, str2));
        }
        List listM123518e = C41062e.m123518e(new TripsItemsGroupInput(arrayList, null, 2, null));
        Intrinsics.m123813h(tripsViewArgs, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.Overview");
        String tripViewId = ((TripsViewArgs.Overview) tripsViewArgs).getTripViewId();
        List<String> tags = TripsViewArgsExtensionsKt.getTags(tripsViewArgs);
        Location value = LegacyDependencyProvider.INSTANCE.getLocationProvider().getLastLocation().getValue();
        C5521j0.m25434C(tripViewId, listM123518e, tags, value != null ? new CoordinatesInput(value.getLatitude(), value.getLongitude()) : null, null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 48, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        CoordinatesInput coordinatesInput;
        Object next;
        String str;
        List<String> list;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-716247119);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-716247119, i14, -1, "com.expedia.trips.template.block.catalog.TripItemsBlock.prefetch (TripItemsBlock.kt:70)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            coordinatesInput = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof TripsViewArgs.Overview) {
                    break;
                }
            } else {
                next = null;
                break;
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
        interfaceC3048a.mo12271u(687180126);
        boolean zMo12268t = interfaceC3048a.mo12268t(component) | interfaceC3048a.mo12268t(overview);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.viewModelKey(overview, component);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final String str2 = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(687183608);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            Map<String, String>[] tripItemGroups = TripsTemplateConfigExtensionsKt.getTripItemGroups(component.getConfig());
            ArrayList arrayList = new ArrayList(tripItemGroups.length);
            for (Map<String, String> map : tripItemGroups) {
                String str3 = map.get("type");
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = map.get("value");
                if (str5 != null) {
                    str4 = str5;
                }
                arrayList.add(new TripsItemsGroupFilterInput(str3, str4));
            }
            objMo12199O2 = C41062e.m123518e(new TripsItemsGroupInput(arrayList, null, 2, null));
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        List list2 = (List) objMo12199O2;
        interfaceC3048a.mo12262r();
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(((TripsLocationProvider) interfaceC3048a.mo12231e(TripsLocationProviderKt.getLocalTripsLocationProvider())).getLocationProvider().getLastLocation(), null, null, null, interfaceC3048a, 0, 7);
        String tripViewId = overview.getTripViewId();
        List<String> tags = TripsViewArgsExtensionsKt.getTags(overview);
        EnumC81214a enumC81214a = cacheStrategy;
        EnumC76865f enumC76865f = fetchStrategy;
        Location location = (Location) interfaceC53426d3M242495c.getValue();
        if (location != null) {
            str = tripViewId;
            list = tags;
            coordinatesInput = new CoordinatesInput(location.getLatitude(), location.getLongitude());
        } else {
            str = tripViewId;
            list = tags;
        }
        CoordinatesInput coordinatesInput2 = coordinatesInput;
        AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(component.getConfig());
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        interfaceC3048a.mo12271u(687224254);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(str2);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.n0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripItemsBlock.prefetch$lambda$9$lambda$8(tripsTemplateLoadingStateProvider, str2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function0 function0 = (Function0) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(687229390);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(str2) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function0() { // from class: com.expedia.trips.template.block.catalog.o0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripItemsBlock.prefetch$lambda$11$lambda$10(tripsTemplateLoadingStateProvider, str2, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        Function0 function02 = (Function0) objMo12199O4;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(687226511);
        boolean zMo12268t4 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(str2);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O5 = new Function0() { // from class: com.expedia.trips.template.block.catalog.p0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripItemsBlock.prefetch$lambda$13$lambda$12(onError, component, str2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        C5521j0.m25449m(null, str, list2, list, refreshKey, enumC81214a, enumC76865f, str2, batching, coordinatesInput2, function0, function02, (Function0) objMo12199O5, interfaceC3048a, AbstractC78634e.f322198a << 24, 0, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
