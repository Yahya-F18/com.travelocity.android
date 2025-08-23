package kotlin;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: AffiliateTravelShopCuratedViewCardLoadingView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.d8 */
/* loaded from: classes18.dex */
public final class C36751d8 {

    /* renamed from: a */
    @NotNull
    public static final C36751d8 f141219a = new C36751d8();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> f141220b = C76975c.m241306c(-2053685619, false, a.f141221d);

    /* compiled from: AffiliateTravelShopCuratedViewCardLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jj1.d8$a */
    public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f141221d = new a();

        /* renamed from: a */
        public final void m110076a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2053685619, i15, -1, "com.eg.shareduicomponents.affiliate.ComposableSingletons$AffiliateTravelShopCuratedViewCardLoadingViewKt.lambda-1.<anonymous> (AffiliateTravelShopCuratedViewCardLoadingView.kt:52)");
            }
            C36928t2.m110417m(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m110076a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> m110075a() {
        return f141220b;
    }
}
