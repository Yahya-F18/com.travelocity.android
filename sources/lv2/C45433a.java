package lv2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsPrimerDestinationGuide.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lv2.a */
/* loaded from: classes2.dex */
public final class C45433a {

    /* renamed from: a */
    @NotNull
    public static final C45433a f182537a = new C45433a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f182538b = C76975c.m241306c(-2112070745, false, a.f182539d);

    /* compiled from: TripsPrimerDestinationGuide.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lv2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f182539d = new a();

        /* renamed from: a */
        public final void m143247a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2112070745, i14, -1, "com.eg.shareduicomponents.trips.primers.destinationGuide.ComposableSingletons$TripsPrimerDestinationGuideKt.lambda-1.<anonymous> (TripsPrimerDestinationGuide.kt:260)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m143247a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m143246a() {
        return f182538b;
    }
}
