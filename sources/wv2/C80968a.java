package wv2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TripsThirdPartyConsentSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wv2.a */
/* loaded from: classes2.dex */
public final class C80968a {

    /* renamed from: a */
    @NotNull
    public static final C80968a f334473a = new C80968a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f334474b = C76975c.m241306c(-269111497, false, a.f334475d);

    /* compiled from: TripsThirdPartyConsentSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wv2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f334475d = new a();

        /* renamed from: a */
        public final void m256148a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-269111497, i14, -1, "com.eg.shareduicomponents.trips.thirdPartyConsentSheet.ComposableSingletons$TripsThirdPartyConsentSheetKt.lambda-1.<anonymous> (TripsThirdPartyConsentSheet.kt:119)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256148a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m256147a() {
        return f334474b;
    }
}
