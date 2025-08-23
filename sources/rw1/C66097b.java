package rw1;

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

/* compiled from: SettingsBasePage.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw1.b */
/* loaded from: classes18.dex */
public final class C66097b {

    /* renamed from: a */
    @NotNull
    public static final C66097b f265451a = new C66097b();

    /* renamed from: b */
    @NotNull
    public static Function3<C2749h3, InterfaceC3048a, Integer, Unit> f265452b = C76975c.m241306c(-42001289, false, a.f265453d);

    /* compiled from: SettingsBasePage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw1.b$a */
    public static final class a implements Function3<C2749h3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f265453d = new a();

        /* renamed from: a */
        public final void m207318a(C2749h3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-42001289, i14, -1, "com.eg.shareduicomponents.customerprofile.settings.ComposableSingletons$SettingsBasePageKt.lambda-1.<anonymous> (SettingsBasePage.kt:164)");
            }
            C18467w0.m46480b(null, it, EnumC68193r.f272842d, interfaceC3048a, ((i14 << 3) & 112) | 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            m207318a(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<C2749h3, InterfaceC3048a, Integer, Unit> m207317a() {
        return f265452b;
    }
}
