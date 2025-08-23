package vb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.d */
/* loaded from: classes19.dex */
public final class C77547d {

    /* renamed from: a */
    @NotNull
    public static final C77547d f316209a = new C77547d();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f316210b = C76975c.m241306c(731855310, false, a.f316212d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f316211c = C76975c.m241306c(917421600, false, b.f316213d);

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f316212d = new a();

        /* renamed from: a */
        public final void m243294a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(731855310, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.ComposableSingletons$LodgingPriceAlertsIntroBottomSheetKt.lambda-1.<anonymous> (LodgingPriceAlertsIntroBottomSheet.kt:70)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m243294a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPriceAlertsIntroBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.d$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f316213d = new b();

        /* renamed from: a */
        public final void m243295a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(917421600, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.ComposableSingletons$LodgingPriceAlertsIntroBottomSheetKt.lambda-2.<anonymous> (LodgingPriceAlertsIntroBottomSheet.kt:119)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m243295a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m243292a() {
        return f316210b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m243293b() {
        return f316211c;
    }
}
