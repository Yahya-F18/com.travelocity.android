package al2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PriceAffirmMessaging.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al2.a */
/* loaded from: classes2.dex */
public final class C1322a {

    /* renamed from: a */
    @NotNull
    public static final C1322a f6637a = new C1322a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f6638b = C76975c.m241306c(1978805795, false, a.f6639d);

    /* compiled from: PriceAffirmMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: al2.a$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f6639d = new a();

        /* renamed from: a */
        public final void m4249a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1978805795, i14, -1, "com.eg.shareduicomponents.priceaffirm.ComposableSingletons$PriceAffirmMessagingKt.lambda-1.<anonymous> (PriceAffirmMessaging.kt:231)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m4249a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m4248a() {
        return f6638b;
    }
}
