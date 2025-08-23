package h92;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: InsurtechRadioRightCTAWrapper.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h92.a */
/* loaded from: classes19.dex */
public final class C31576a {

    /* renamed from: a */
    @NotNull
    public static final C31576a f118614a = new C31576a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f118615b = C76975c.m241306c(2084375511, false, a.f118616d);

    /* compiled from: InsurtechRadioRightCTAWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h92.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f118616d = new a();

        /* renamed from: a */
        public final void m93806a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2084375511, i14, -1, "com.eg.shareduicomponents.insurtech.common.ComposableSingletons$InsurtechRadioRightCTAWrapperKt.lambda-1.<anonymous> (InsurtechRadioRightCTAWrapper.kt:237)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93806a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m93805a() {
        return f118615b;
    }
}
