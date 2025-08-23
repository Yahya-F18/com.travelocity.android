package sj1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: AffiliatesTravelerCollectionItem.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sj1.p2 */
/* loaded from: classes18.dex */
public final class C68856p2 {

    /* renamed from: a */
    @NotNull
    public static final C68856p2 f275855a = new C68856p2();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f275856b = C76975c.m241306c(-535359050, false, a.f275857d);

    /* compiled from: AffiliatesTravelerCollectionItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sj1.p2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f275857d = new a();

        /* renamed from: a */
        public final void m215226a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-535359050, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.ComposableSingletons$AffiliatesTravelerCollectionItemKt.lambda-1.<anonymous> (AffiliatesTravelerCollectionItem.kt:182)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215226a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m215225a() {
        return f275856b;
    }
}
