package k62;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: NearbyAirportsSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k62.a */
/* loaded from: classes19.dex */
public final class C38777a {

    /* renamed from: a */
    @NotNull
    public static final C38777a f150031a = new C38777a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f150032b = C76975c.m241306c(-573335406, false, a.f150033d);

    /* compiled from: NearbyAirportsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k62.a$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f150033d = new a();

        /* renamed from: a */
        public final void m115945a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-573335406, i14, -1, "com.eg.shareduicomponents.flights.nearbyAirports.sheet.ComposableSingletons$NearbyAirportsSheetKt.lambda-1.<anonymous> (NearbyAirportsSheet.kt:80)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48215N4(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m115945a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m115944a() {
        return f150032b;
    }
}
