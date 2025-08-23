package py1;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: DestinationGuidanceCarouselLoading.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py1.a */
/* loaded from: classes18.dex */
public final class C61649a {

    /* renamed from: a */
    @NotNull
    public static final C61649a f245214a = new C61649a();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f245215b = C76975c.m241306c(1832228502, false, a.f245216d);

    /* compiled from: DestinationGuidanceCarouselLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: py1.a$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f245216d = new a();

        /* renamed from: a */
        public final void m192361a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1832228502, i15, -1, "com.eg.shareduicomponents.destination.guidance.ComposableSingletons$DestinationGuidanceCarouselLoadingKt.lambda-1.<anonymous> (DestinationGuidanceCarouselLoading.kt:67)");
            }
            C61670s.m192402i(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m192361a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> m192360a() {
        return f245215b;
    }
}
