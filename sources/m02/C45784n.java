package m02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: DiscoveryPersonalizedModuleList.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m02.n */
/* loaded from: classes19.dex */
public final class C45784n {

    /* renamed from: a */
    @NotNull
    public static final C45784n f183851a = new C45784n();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f183852b = C76975c.m241306c(885393334, false, a.f183853d);

    /* compiled from: DiscoveryPersonalizedModuleList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f183853d = new a();

        /* renamed from: a */
        public final void m144261a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(885393334, i14, -1, "com.eg.shareduicomponents.discovery.modules.ComposableSingletons$DiscoveryPersonalizedModuleListKt.lambda-1.<anonymous> (DiscoveryPersonalizedModuleList.kt:96)");
            }
            nh0 nh0Var = nh0.f196373g;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C45775k2.m144181b(nh0Var, C1998d1.m7342e(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 4, null), null, null, interfaceC3048a, 6, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144261a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m144260a() {
        return f183852b;
    }
}
