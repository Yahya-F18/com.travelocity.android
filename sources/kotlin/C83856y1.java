package kotlin;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ConversationDetailShimmerEffect.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr1.y1 */
/* loaded from: classes18.dex */
public final class C83856y1 {

    /* renamed from: a */
    @NotNull
    public static final C83856y1 f345990a = new C83856y1();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f345991b = C76975c.m241306c(24855154, false, a.f345992d);

    /* compiled from: ConversationDetailShimmerEffect.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.y1$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f345992d = new a();

        /* renamed from: a */
        public final void m264008a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(24855154, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.ComposableSingletons$ConversationDetailShimmerEffectKt.lambda-1.<anonymous> (ConversationDetailShimmerEffect.kt:62)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m264008a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m264007a() {
        return f345991b;
    }
}
