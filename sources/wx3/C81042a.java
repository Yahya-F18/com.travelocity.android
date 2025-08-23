package wx3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: VacDebugInfo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wx3.a */
/* loaded from: classes11.dex */
public final class C81042a {

    /* renamed from: a */
    @NotNull
    public static final C81042a f334786a = new C81042a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f334787b = C76975c.m241306c(756971102, false, a.f334788d);

    /* compiled from: VacDebugInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wx3.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f334788d = new a();

        /* renamed from: a */
        public final void m256337a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(756971102, i14, -1, "travelerchat.testtool.ComposableSingletons$VacDebugInfoKt.lambda-1.<anonymous> (VacDebugInfo.kt:54)");
            }
            C18465v0.m46468a("DEBUG INFO", new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, (AbstractC52073a.e.f208129f << 3) | 6, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256337a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m256336a() {
        return f334787b;
    }
}
