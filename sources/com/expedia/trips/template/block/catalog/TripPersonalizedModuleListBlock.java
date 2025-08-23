package com.expedia.trips.template.block.catalog;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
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
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45814u1;
import m02.C45819v2;
import ma.AbstractC46506w0;
import md0.DiscoveryPersonalizedModuleListContextInput;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p02.InterfaceC59147a;
import p396l2.C42759h;
import p658v0.C76975c;
import qc3.EnumC62199a;
import sb3.EnumC68178c;
import uz2.EnumC76865f;
import vq1.C78237t;
import wt2.C80866a;
import wz2.EnumC81214a;
import xz1.C84417a;
import zz1.DiscoveryCardsProperties;

/* compiled from: TripPersonalizedModuleListBlock.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripPersonalizedModuleListBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "USE_CASE_ID_KEY", "Ljava/lang/String;", "CONTENT_SIZE_KEY", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripPersonalizedModuleListBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    private static final String CONTENT_SIZE_KEY = "contentSize";

    @NotNull
    public static final TripPersonalizedModuleListBlock INSTANCE = new TripPersonalizedModuleListBlock();

    @NotNull
    private static final String USE_CASE_ID_KEY = "useCaseId";

    private TripPersonalizedModuleListBlock() {
        super(TripsTemplateBlockType.TRIP_PERSONALIZED_MODULE_LIST.getType());
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull final TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(2074618013);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2074618013, i14, -1, "com.expedia.trips.template.block.catalog.TripPersonalizedModuleListBlock.compose (TripPersonalizedModuleListBlock.kt:41)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(1879905135);
        boolean zMo12268t = interfaceC3048a.mo12268t(context);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C84417a(context);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C84417a c84417a = (C84417a) objMo12199O;
        interfaceC3048a.mo12262r();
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
        Map<String, String> config = component.getConfig();
        if (config == null || (str = config.get(USE_CASE_ID_KEY)) == null) {
            str = "ATTACH_TRIP_OVERVIEW";
        }
        Map<String, String> config2 = component.getConfig();
        if (config2 == null || (str2 = config2.get(CONTENT_SIZE_KEY)) == null) {
            str2 = "ABBREVIATED";
        }
        nh0 nh0VarM154415a = nh0.INSTANCE.m154415a(str2);
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        C80866a c80866a = C80866a.f334067a;
        DiscoveryCardsProperties discoveryCardsProperties = new DiscoveryCardsProperties(nh0.f196373g, null, EnumC68178c.f272728e, null, EnumC62199a.f247569f, false, null, false, null, false, null, null, null, false, 16362, null);
        DiscoveryModuleProperties discoveryModuleProperties = new DiscoveryModuleProperties(null, null, null, false, null, C42759h.m134760k(C78237t.m245748b(interfaceC3048a, 0)), InterfaceC59147a.a.f235200a, 31, null);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        DiscoveryPersonalizedModuleListContextInput discoveryPersonalizedModuleListContextInput = new DiscoveryPersonalizedModuleListContextInput(companion3.m146518b(c84417a.m265618a(overview.getTripViewId())), str);
        AbstractC46506w0.Present presentM146518b = companion3.m146518b(overview.getTripViewId());
        EnumC81214a enumC81214a = EnumC81214a.f335356f;
        EnumC76865f enumC76865f = EnumC76865f.f311916h;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        C45819v2.m144341b(nh0VarM154415a, null, discoveryPersonalizedModuleListContextInput, null, presentM146518b, enumC81214a, enumC76865f, null, false, C76975c.m241308e(-386670007, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.trips.template.block.catalog.TripPersonalizedModuleListBlock$compose$1$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(th4, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(Throwable it4, InterfaceC3048a interfaceC3048a2, int i16) {
                Intrinsics.checkNotNullParameter(it4, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-386670007, i16, -1, "com.expedia.trips.template.block.catalog.TripPersonalizedModuleListBlock.compose.<anonymous>.<anonymous> (TripPersonalizedModuleListBlock.kt:70)");
                }
                onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), TripPersonalizedModuleListBlock.INSTANCE.getBlockId(), component);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), null, null, C1998d1.m7352o(companion, 0.0f, c18518c.m48247R4(interfaceC3048a, i15), 0.0f, c18518c.m48380i4(interfaceC3048a, i15), 5, null), c80866a, discoveryCardsProperties, discoveryModuleProperties, interfaceC3048a, 807075840, (C80866a.f334068b << 9) | (DiscoveryCardsProperties.f368057o << 12) | (DiscoveryModuleProperties.f235206h << 15), 3466);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        String str;
        TripsViewArgs.Overview overview = tripsViewArgs instanceof TripsViewArgs.Overview ? (TripsViewArgs.Overview) tripsViewArgs : null;
        if (overview != null) {
            String tripViewId = overview.getTripViewId();
            DiscoveryCardsProperties discoveryCardsProperties = new DiscoveryCardsProperties(nh0.f196373g, null, EnumC68178c.f272728e, null, EnumC62199a.f247569f, false, null, false, null, false, null, null, null, false, 16362, null);
            Map<String, String> config = templateComponent.getConfig();
            if (config == null || (str = config.get(USE_CASE_ID_KEY)) == null) {
                str = "ATTACH_TRIP_OVERVIEW";
            }
            C45814u1.m144310S(discoveryCardsProperties, new DiscoveryPersonalizedModuleListContextInput(null, str, 1, null), null, tripViewId, null, null, null, 112, null);
        }
        return Unit.f159932a;
    }
}
