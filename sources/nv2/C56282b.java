package nv2;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import nv2.C56282b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;

/* compiled from: RideShareOfferCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nv2.b */
/* loaded from: classes2.dex */
public final class C56282b {

    /* renamed from: a */
    @NotNull
    public static final C56282b f223202a = new C56282b();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> f223203b = C76975c.m241306c(1775956409, false, a.f223204d);

    /* compiled from: RideShareOfferCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nv2.b$a */
    public static final class a implements Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f223204d = new a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m175402h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m175403g(InterfaceC2035o1 EGDSGraphicText, String text, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1775956409, i15, -1, "com.eg.shareduicomponents.trips.rideshare.ComposableSingletons$RideShareOfferCardKt.lambda-1.<anonymous> (RideShareOfferCard.kt:216)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1969337883);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: nv2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56282b.a.m175402h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text, new AbstractC52073a.b(null, null, 0, null, 15, null), C77028m.m241497e(companion, true, (Function1) objMo12199O), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a, ((i15 >> 3) & 14) | 27648 | (AbstractC52073a.b.f208126f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m175403g(interfaceC2035o1, str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> m175400a() {
        return f223203b;
    }
}
