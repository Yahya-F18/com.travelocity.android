package fq1;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: AppGrowthSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.l0 */
/* loaded from: classes18.dex */
public final class C27856l0 {

    /* renamed from: a */
    @NotNull
    public static final C27856l0 f103125a = new C27856l0();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f103126b = C76975c.m241306c(-543052925, false, a.f103127d);

    /* compiled from: AppGrowthSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fq1.l0$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f103127d = new a();

        /* renamed from: a */
        public final void m83046a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-543052925, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.ComposableSingletons$AppGrowthSheetKt.lambda-1.<anonymous> (AppGrowthSheet.kt:492)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m83046a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m83045a() {
        return f103126b;
    }
}
