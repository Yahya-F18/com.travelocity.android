package oz1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.AbstractC68185j;

/* compiled from: LoadingSpinner.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oz1.a */
/* loaded from: classes18.dex */
public final class C59114a {

    /* renamed from: a */
    @NotNull
    public static final C59114a f235045a = new C59114a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f235046b = C76975c.m241306c(-789494850, false, a.f235047d);

    /* compiled from: LoadingSpinner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oz1.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f235047d = new a();

        /* renamed from: a */
        public final void m184976a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-789494850, i14, -1, "com.eg.shareduicomponents.directfeedback.composable.prompt.common.ComposableSingletons$LoadingSpinnerKt.lambda-1.<anonymous> (LoadingSpinner.kt:14)");
            }
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C1998d1.m7348k(C3519q2.m15206a(Modifier.INSTANCE, "LoadingSpinner"), C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), null, interfaceC3048a, AbstractC68185j.b.f272776n | 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m184976a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m184975a() {
        return f235046b;
    }
}
