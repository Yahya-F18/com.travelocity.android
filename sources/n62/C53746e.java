package n62;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_FlightsPostAncillaryLoadedCall.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n62.e */
/* loaded from: classes19.dex */
public final class C53746e {

    /* renamed from: a */
    @NotNull
    public static final C53746e f215359a = new C53746e();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f215360b = C76975c.m241306c(-1731267085, false, a.f215362d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f215361c = C76975c.m241306c(2075561144, false, b.f215363d);

    /* compiled from: QueryComponents_FlightsPostAncillaryLoadedCall.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n62.e$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f215362d = new a();

        /* renamed from: a */
        public final void m168466a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1731267085, i14, -1, "com.eg.shareduicomponents.flights.postancillary.ComposableSingletons$QueryComponents_FlightsPostAncillaryLoadedCallKt.lambda-1.<anonymous> (QueryComponents_FlightsPostAncillaryLoadedCall.kt:46)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m168466a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_FlightsPostAncillaryLoadedCall.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n62.e$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f215363d = new b();

        /* renamed from: a */
        public final void m168467a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(2075561144, i14, -1, "com.eg.shareduicomponents.flights.postancillary.ComposableSingletons$QueryComponents_FlightsPostAncillaryLoadedCallKt.lambda-2.<anonymous> (QueryComponents_FlightsPostAncillaryLoadedCall.kt:127)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m168467a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m168465a() {
        return f215360b;
    }
}
