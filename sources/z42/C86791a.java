package z42;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FlightsJourneySummaryLoadedContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z42.a */
/* loaded from: classes19.dex */
public final class C86791a {

    /* renamed from: a */
    @NotNull
    public static final C86791a f358336a = new C86791a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f358337b = C76975c.m241306c(565533582, false, a.f358338d);

    /* compiled from: FlightsJourneySummaryLoadedContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f358338d = new a();

        /* renamed from: a */
        public final void m272444a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(565533582, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.ComposableSingletons$FlightsJourneySummaryLoadedContainerKt.lambda-1.<anonymous> (FlightsJourneySummaryLoadedContainer.kt:341)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m272444a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m272443a() {
        return f358337b;
    }
}
