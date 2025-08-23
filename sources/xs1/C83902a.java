package xs1;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: OneGraphConnectionCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xs1.a */
/* loaded from: classes18.dex */
public final class C83902a {

    /* renamed from: a */
    @NotNull
    public static final C83902a f346146a = new C83902a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f346147b = C76975c.m241306c(417099463, false, a.f346148d);

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs1.a$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f346148d = new a();

        /* renamed from: a */
        public final void m264112a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(417099463, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.ComposableSingletons$OneGraphConnectionCardKt.lambda-1.<anonymous> (OneGraphConnectionCard.kt:303)");
            }
            C83941t0.m264244b(null, null, null, null, null, false, null, null, null, interfaceC3048a, 0, 511);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m264112a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m264111a() {
        return f346147b;
    }
}
