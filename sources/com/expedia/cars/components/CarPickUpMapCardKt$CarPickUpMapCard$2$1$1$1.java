package com.expedia.cars.components;

import androidx.compose.foundation.C2258n;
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
import com.expedia.cars.data.details.Location;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.utils.MapsOnPDPTags;
import com.expediagroup.egds.components.core.composables.C18465v0;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import tl.CarAnalytics;

/* compiled from: CarPickUpMapCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarPickUpMapCardKt$CarPickUpMapCard$2$1$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<CarDetailEvents, Unit> $handleAction;
    final /* synthetic */ Location $location;

    /* JADX WARN: Multi-variable type inference failed */
    public CarPickUpMapCardKt$CarPickUpMapCard$2$1$1$1(Location location, Function1<? super CarDetailEvents, Unit> function1) {
        this.$location = location;
        this.$handleAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(Location location, Function1 function1) {
        CarAnalytics addressClickedAnalytics = location.getAddressClickedAnalytics();
        if (addressClickedAnalytics != null) {
            function1.invoke(new CarDetailEvents.SendAnalytics(addressClickedAnalytics));
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
        if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
            interfaceC3048a2.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1849560088, i14, -1, "com.expedia.cars.components.CarPickUpMapCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CarPickUpMapCard.kt:71)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, MapsOnPDPTags.MAPS_ON_PDP_ADDRESS_CONTAINER_TAG);
        interfaceC3048a2.mo12271u(452763715);
        boolean zMo12203Q = interfaceC3048a2.mo12203Q(this.$location) | interfaceC3048a2.mo12268t(this.$handleAction);
        final Location location = this.$location;
        final Function1<CarDetailEvents, Unit> function1 = this.$handleAction;
        Object objMo12199O = interfaceC3048a2.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.cars.components.k3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CarPickUpMapCardKt$CarPickUpMapCard$2$1$1$1.invoke$lambda$2$lambda$1(location, function1);
                }
            };
            interfaceC3048a2.mo12187I(objMo12199O);
        }
        interfaceC3048a2.mo12262r();
        Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null);
        Location location2 = this.$location;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM8471d);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048a2.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a2.mo12250n();
        if (interfaceC3048a2.getInserting()) {
            interfaceC3048a2.mo12213V(function0M14357a);
        } else {
            interfaceC3048a2.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048a2.mo12271u(-1756354251);
        if (!StringsKt.m130339n0(location2.getAddress().getText())) {
            C18465v0.m46468a(location2.getAddress().getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
        }
        interfaceC3048a2.mo12262r();
        List<String> locationSubInfo = location2.getAddress().getLocationSubInfo();
        interfaceC3048a2.mo12271u(-1756343674);
        if (locationSubInfo != null) {
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            interfaceC3048a2.mo12271u(-1756340321);
            Iterator<String> it = locationSubInfo.iterator();
            while (it.hasNext()) {
                C18465v0.m46468a(it.next(), cVar, null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
