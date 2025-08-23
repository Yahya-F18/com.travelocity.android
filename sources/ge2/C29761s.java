package ge2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingPropertyCompare.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge2.s */
/* loaded from: classes19.dex */
public final class C29761s {

    /* renamed from: a */
    @NotNull
    public static final C29761s f111034a = new C29761s();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f111035b = C76975c.m241306c(-1930209954, false, a.f111036d);

    /* compiled from: LodgingPropertyCompare.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge2.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f111036d = new a();

        /* renamed from: a */
        public final void m88782a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1930209954, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.ComposableSingletons$LodgingPropertyCompareKt.lambda-1.<anonymous> (LodgingPropertyCompare.kt:28)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m88782a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m88781a() {
        return f111035b;
    }
}
