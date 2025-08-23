package ax2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsUIPageHeaderView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax2.a */
/* loaded from: classes2.dex */
public final class C5674a {

    /* renamed from: a */
    @NotNull
    public static final C5674a f30214a = new C5674a();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f30215b = C76975c.m241306c(515442354, false, a.f30216d);

    /* compiled from: TripsUIPageHeaderView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ax2.a$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f30216d = new a();

        /* renamed from: a */
        public final void m25890a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(515442354, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.ComposableSingletons$TripsUIPageHeaderViewKt.lambda-1.<anonymous> (TripsUIPageHeaderView.kt:94)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m25890a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m25889a() {
        return f30215b;
    }
}
