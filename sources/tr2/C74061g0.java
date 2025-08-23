package tr2;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: BrandResultsListingLodgingAd.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tr2.g0 */
/* loaded from: classes2.dex */
public final class C74061g0 {

    /* renamed from: a */
    @NotNull
    public static final C74061g0 f299237a = new C74061g0();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f299238b = C76975c.m241306c(-947108400, false, a.f299239d);

    /* compiled from: BrandResultsListingLodgingAd.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tr2.g0$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f299239d = new a();

        /* renamed from: a */
        public final void m233528a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-947108400, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.brl.lodging.ComposableSingletons$BrandResultsListingLodgingAdKt.lambda-1.<anonymous> (BrandResultsListingLodgingAd.kt:192)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m233528a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m233527a() {
        return f299238b;
    }
}
