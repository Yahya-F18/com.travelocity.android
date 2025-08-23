package com.expedia.hotels.infosite.details;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import it2.C35550b0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HotelDetailView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.hotels.infosite.details.ComposableSingletons$HotelDetailViewKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class ComposableSingletons$HotelDetailViewKt$lambda1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    public static final ComposableSingletons$HotelDetailViewKt$lambda1$1 INSTANCE = new ComposableSingletons$HotelDetailViewKt$lambda1$1();

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1548583583, i14, -1, "com.expedia.hotels.infosite.details.ComposableSingletons$HotelDetailViewKt.lambda-1.<anonymous> (HotelDetailView.kt:398)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.mo12169B()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
        interfaceC3048a.mo12271u(53997720);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion3.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.hotels.infosite.details.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0 function0 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(53998521);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion3.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.hotels.infosite.details.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C35550b0.m106130G(modifierM7352o, "LODGING_PDP", null, function0, (Function0) objMo12199O2, interfaceC3048a, 27648, 4);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
