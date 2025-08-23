package uk0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ConfirmationScreenPreviewActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk0.k */
/* loaded from: classes17.dex */
public final class C75874k {

    /* renamed from: a */
    @NotNull
    public static final C75874k f307319a = new C75874k();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f307320b = C76975c.m241306c(-576410273, false, a.f307321d);

    /* compiled from: ConfirmationScreenPreviewActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uk0.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f307321d = new a();

        /* renamed from: a */
        public final void m237686a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-576410273, i14, -1, "com.eg.checkout.presentation.confirmation.ComposableSingletons$ConfirmationScreenPreviewActivityKt.lambda-1.<anonymous> (ConfirmationScreenPreviewActivity.kt:33)");
            }
            C75871h.m237665h("-9223371999746141692", null, null, interfaceC3048a, 6, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237686a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m237685a() {
        return f307320b;
    }
}
