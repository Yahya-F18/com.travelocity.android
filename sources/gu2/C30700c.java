package gu2;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import gu2.C30700c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;

/* compiled from: TripsUIExternalRestaurantRecommendationCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gu2.c */
/* loaded from: classes2.dex */
public final class C30700c {

    /* renamed from: a */
    @NotNull
    public static final C30700c f114804a = new C30700c();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> f114805b = C76975c.m241306c(1440289399, false, a.f114806d);

    /* compiled from: TripsUIExternalRestaurantRecommendationCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gu2.c$a */
    public static final class a implements Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f114806d = new a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m91643h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m91644g(InterfaceC2035o1 EGDSGraphicText, String text, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSGraphicText, "$this$EGDSGraphicText");
            Intrinsics.checkNotNullParameter(text, "text");
            if ((i14 & 48) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(text) ? 32 : 16);
            } else {
                i15 = i14;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440289399, i15, -1, "com.eg.shareduicomponents.trips.externalRecommendation.ComposableSingletons$TripsUIExternalRestaurantRecommendationCardKt.lambda-1.<anonymous> (TripsUIExternalRestaurantRecommendationCard.kt:254)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Description");
            interfaceC3048a.mo12271u(-1024280508);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gu2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30700c.a.m91643h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text, new AbstractC52073a.b(null, null, 0, null, 15, null), C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a, ((i15 >> 3) & 14) | 27648 | (AbstractC52073a.b.f208126f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m91644g(interfaceC2035o1, str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> m91641a() {
        return f114805b;
    }
}
