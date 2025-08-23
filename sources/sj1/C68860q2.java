package sj1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xa3.C81911b;

/* compiled from: AffiliatesTravelerCollectionSplashScreen.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sj1.q2 */
/* loaded from: classes18.dex */
public final class C68860q2 {

    /* renamed from: a */
    @NotNull
    public static final C68860q2 f275877a = new C68860q2();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f275878b = C76975c.m241306c(-1390692178, false, a.f275879d);

    /* compiled from: AffiliatesTravelerCollectionSplashScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sj1.q2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f275879d = new a();

        /* renamed from: a */
        public final void m215228a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1390692178, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.ComposableSingletons$AffiliatesTravelerCollectionSplashScreenKt.lambda-1.<anonymous> (AffiliatesTravelerCollectionSplashScreen.kt:156)");
            }
            C81911b.m259384a(AbstractC6422c.c.f33429a, C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048a, AbstractC6422c.c.f33430b | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215228a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m215227a() {
        return f275878b;
    }
}
