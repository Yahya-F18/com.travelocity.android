package kw1;

import androidx.compose.material.C2749h3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.EnumC68193r;

/* compiled from: UniversalProfileContactInfoForm.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kw1.a */
/* loaded from: classes18.dex */
public final class C42301a {

    /* renamed from: a */
    @NotNull
    public static final C42301a f167790a = new C42301a();

    /* renamed from: b */
    @NotNull
    public static Function3<C2749h3, InterfaceC3048a, Integer, Unit> f167791b = C76975c.m241306c(-1433926727, false, a.f167792d);

    /* compiled from: UniversalProfileContactInfoForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kw1.a$a */
    public static final class a implements Function3<C2749h3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f167792d = new a();

        /* renamed from: a */
        public final void m133253a(C2749h3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1433926727, i14, -1, "com.eg.shareduicomponents.customerprofile.forms.contactInfoForm.ComposableSingletons$UniversalProfileContactInfoFormKt.lambda-1.<anonymous> (UniversalProfileContactInfoForm.kt:308)");
            }
            C18467w0.m46480b(null, it, EnumC68193r.f272842d, interfaceC3048a, ((i14 << 3) & 112) | 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            m133253a(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<C2749h3, InterfaceC3048a, Integer, Unit> m133252a() {
        return f167791b;
    }
}
