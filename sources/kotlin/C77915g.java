package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ViewStats.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vk1.g */
/* loaded from: classes18.dex */
public final class C77915g {

    /* renamed from: a */
    @NotNull
    public static final C77915g f319142a = new C77915g();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f319143b = C76975c.m241306c(-637701669, false, a.f319144d);

    /* compiled from: ViewStats.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f319144d = new a();

        /* renamed from: a */
        public final void m244913a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-637701669, i14, -1, "com.eg.shareduicomponents.affiliate.viewstats.ComposableSingletons$ViewStatsKt.lambda-1.<anonymous> (ViewStats.kt:79)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m244913a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m244912a() {
        return f319143b;
    }
}
