package ze2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingStayOptionsSegmentedControls.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ze2.b */
/* loaded from: classes19.dex */
public final class C87159b {

    /* renamed from: a */
    @NotNull
    public static final C87159b f360796a = new C87159b();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f360797b = C76975c.m241306c(1007388345, false, a.f360798d);

    /* compiled from: LodgingStayOptionsSegmentedControls.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ze2.b$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f360798d = new a();

        /* renamed from: a */
        public final void m273852a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1007388345, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.stayOptionsSegmentedControls.ComposableSingletons$LodgingStayOptionsSegmentedControlsKt.lambda-1.<anonymous> (LodgingStayOptionsSegmentedControls.kt:92)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m273852a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m273851a() {
        return f360797b;
    }
}
