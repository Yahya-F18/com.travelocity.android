package e52;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FlightsDetailMessagingCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.b */
/* loaded from: classes19.dex */
public final class C24045b {

    /* renamed from: a */
    @NotNull
    public static final C24045b f84797a = new C24045b();

    /* renamed from: b */
    @NotNull
    public static Function3<String, InterfaceC3048a, Integer, Unit> f84798b = C76975c.m241306c(-1114199832, false, a.f84799d);

    /* compiled from: FlightsDetailMessagingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.b$a */
    public static final class a implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f84799d = new a();

        /* renamed from: a */
        public final void m70797a(String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(it) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1114199832, i14, -1, "com.eg.shareduicomponents.flights.internal.ComposableSingletons$FlightsDetailMessagingCardKt.lambda-1.<anonymous> (FlightsDetailMessagingCard.kt:50)");
            }
            C24106v.m71018i(it, interfaceC3048a, i14 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m70797a(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<String, InterfaceC3048a, Integer, Unit> m70796a() {
        return f84798b;
    }
}
