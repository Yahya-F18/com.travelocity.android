package h02;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p658v0.C76975c;

/* compiled from: FlightJourneyV2.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h02.a */
/* loaded from: classes19.dex */
public final class C31140a {

    /* renamed from: a */
    @NotNull
    public static final C31140a f116697a = new C31140a();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> f116698b = C76975c.m241306c(774001356, false, a.f116699d);

    /* compiled from: FlightJourneyV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h02.a$a */
    public static final class a implements Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f116699d = new a();

        /* renamed from: a */
        public final void m92871a(InterfaceC2035o1 EGDSGraphicText, String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSGraphicText, "$this$EGDSGraphicText");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(774001356, i14, -1, "com.eg.shareduicomponents.discovery.flightjourney.ComposableSingletons$FlightJourneyV2Kt.lambda-1.<anonymous> (FlightJourneyV2.kt:97)");
            }
            C18465v0.m46468a(it, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), null, C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a, ((i14 >> 3) & 14) | 27648 | (AbstractC52073a.b.f208126f << 3), 36);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m92871a(interfaceC2035o1, str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> m92870a() {
        return f116698b;
    }
}
