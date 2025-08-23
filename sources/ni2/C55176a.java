package ni2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sy.LodgingPolicyDialog;

/* compiled from: RatePlanMessages.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ni2.a */
/* loaded from: classes18.dex */
public final class C55176a {

    /* renamed from: a */
    @NotNull
    public static final C55176a f218439a = new C55176a();

    /* renamed from: b */
    @NotNull
    public static Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f218440b = C76975c.m241306c(-1541767418, false, a.f218441d);

    /* compiled from: RatePlanMessages.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni2.a$a */
    public static final class a implements Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f218441d = new a();

        /* renamed from: a */
        public final void m171729a(LodgingPolicyDialog it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1541767418, i14, -1, "com.eg.shareduicomponents.messages.ComposableSingletons$RatePlanMessagesKt.lambda-1.<anonymous> (RatePlanMessages.kt:22)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPolicyDialog lodgingPolicyDialog, InterfaceC3048a interfaceC3048a, Integer num) {
            m171729a(lodgingPolicyDialog, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> m171728a() {
        return f218440b;
    }
}
