package hf3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FooterElementsHolder.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf3.b */
/* loaded from: classes6.dex */
public final class C32042b {

    /* renamed from: a */
    @NotNull
    public static final C32042b f120448a = new C32042b();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f120449b = C76975c.m241306c(1393968548, false, a.f120450d);

    /* compiled from: FooterElementsHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf3.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f120450d = new a();

        /* renamed from: a */
        public final void m94897a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1393968548, i14, -1, "com.expediagroup.egds.components.sponsored_content.composables.video.layouts.footer.ComposableSingletons$FooterElementsHolderKt.lambda-1.<anonymous> (FooterElementsHolder.kt:149)");
            }
            BoxKt.m7200a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94897a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m94896a() {
        return f120449b;
    }
}
