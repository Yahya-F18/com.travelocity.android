package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.common.navigation.TripsNavigationActionExtensionsKt;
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
import d90.SharedUIAndroid_TripAssistGoalQuery;
import java.util.Iterator;
import java.util.Locale;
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
import md0.aq3;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vq1.C78237t;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import zv2.C88724i;

/* compiled from: TripAssistGoalBlock.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripAssistGoalBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "", "viewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$TripAssist;Lcom/expedia/bookings/data/template/TemplateComponent;)Ljava/lang/String;", "Lmd0/aq3;", "getTripAssistGoalType", "(Lcom/expedia/bookings/data/template/TemplateComponent;)Lmd0/aq3;", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripAssistGoalBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripAssistGoalBlock INSTANCE = new TripAssistGoalBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripAssistGoalBlock() {
        super(TripsTemplateBlockType.TRIP_ASSIST_GOAL_BLOCK.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compose$lambda$3$lambda$2$lambda$1(Context context, InterfaceC80868c tripsNavigationAction) {
        Intrinsics.checkNotNullParameter(tripsNavigationAction, "tripsNavigationAction");
        TripsNavigationActionExtensionsKt.performNavigation$default(tripsNavigationAction, context, null, false, null, 12, null);
        return Unit.f159932a;
    }

    private final aq3 getTripAssistGoalType(TemplateComponent templateComponent) {
        Map<String, String>[] tripItemGroups;
        Map<String, String> map;
        String orDefault;
        Map<String, String> config = templateComponent.getConfig();
        String str = "";
        if (config != null && (tripItemGroups = TripsTemplateConfigExtensionsKt.getTripItemGroups(config)) != null && (map = tripItemGroups[0]) != null && (orDefault = map.getOrDefault("value", "")) != null) {
            str = orDefault;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.m123810e(upperCase, "BOOK") ? aq3.f188028g : Intrinsics.m123810e(upperCase, "PLAN") ? aq3.f188029h : aq3.f188028g;
    }

    private final String viewModelKey(TripsViewArgs.TripAssist tripAssist, TemplateComponent templateComponent) {
        return getBlockId() + "_" + tripAssist.getTripViewId() + "_" + getTripAssistGoalType(templateComponent) + "}";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        ?? next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(894906273);
        if (C3049b.m12463J()) {
            C3049b.m12472S(894906273, i14, -1, "com.expedia.trips.template.block.catalog.TripAssistGoalBlock.compose (TripAssistGoalBlock.kt:45)");
        }
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(1725836851);
        Iterator it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.TripAssist) {
                    break;
                }
            }
        }
        boolean z14 = next instanceof TripsViewArgs.TripAssist;
        TripsViewArgs.TripAssist tripAssist = next;
        if (!z14) {
            tripAssist = null;
        }
        TripsViewArgs.TripAssist tripAssist2 = tripAssist;
        if (tripAssist2 == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.TripAssist.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1052049904);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripAssist2);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = INSTANCE.viewModelKey(tripAssist2, component);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087nM278717h = C88724i.m278717h((String) objMo12199O, null, interfaceC3048a, 0, 2);
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripAssist2);
        if (tripId == null) {
            tripId = "";
        }
        SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQueryM278716g = C88724i.m278716g(null, tripId, getTripAssistGoalType(component), interfaceC3048a, 0, 1);
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM245749c = C78237t.m245749c(companion);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM7352o = C1998d1.m7352o(modifierM245749c, 0.0f, c18518c.m48152F5(interfaceC3048a, i15), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 5, null);
        Modifier modifierM15206a = C3519q2.m15206a(companion, viewModelKey(tripAssist2, component));
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        EnumC81214a enumC81214a = cacheStrategy;
        EnumC76865f enumC76865f = fetchStrategy;
        interfaceC3048a.mo12271u(2041900870);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(context);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.trips.template.block.catalog.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripAssistGoalBlock.compose$lambda$3$lambda$2$lambda$1(context, (InterfaceC80868c) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C88724i.m278712c(modifierM7352o, interfaceC0087nM278717h, sharedUIAndroid_TripAssistGoalQueryM278716g, enumC81214a, enumC76865f, (Function1) objMo12199O2, interfaceC3048a, (SharedUIAndroid_TripAssistGoalQuery.f73704e << 6) | 27648, 0);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(959481587);
        if (C3049b.m12463J()) {
            C3049b.m12472S(959481587, i14, -1, "com.expedia.trips.template.block.catalog.TripAssistGoalBlock.prefetch (TripAssistGoalBlock.kt:80)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.TripAssist) {
                    break;
                }
            }
        }
        if (!(next instanceof TripsViewArgs.TripAssist)) {
            next = null;
        }
        TripsViewArgs.TripAssist tripAssist = (TripsViewArgs.TripAssist) next;
        if (tripAssist == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.TripAssist.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1531206798);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripAssist);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = TripsViewArgsExtensionsKt.getTripId(tripAssist);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        String str = (String) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1531209343);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripAssist);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = INSTANCE.viewModelKey(tripAssist, component);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        String str2 = (String) objMo12199O2;
        interfaceC3048a.mo12262r();
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(str2);
        InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087nM278717h = C88724i.m278717h(str2, null, interfaceC3048a, 0, 2);
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        Function2<String, TemplateComponent, Unit> onLoadingComplete = tripsTemplateLoadingStateProvider.getOnLoadingComplete();
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(interfaceC0087nM278717h.getState(), null, null, null, interfaceC3048a, 0, 7).getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.FALSE, str2, component);
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onLoadingComplete.invoke(str2, component);
        }
        if (str == null) {
            str = "";
        }
        C88724i.m278715f(null, str, getTripAssistGoalType(component), cacheStrategy, fetchStrategy, TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), str2, refreshKey, interfaceC3048a, AbstractC78634e.f322198a << 15, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
