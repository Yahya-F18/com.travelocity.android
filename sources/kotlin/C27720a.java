package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18522g;
import ip2.C35298b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;

/* compiled from: SearchLocation.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.a */
/* loaded from: classes2.dex */
public final class C27720a {

    /* renamed from: a */
    @NotNull
    public static final C27720a f102457a = new C27720a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f102458b = C76975c.m241306c(-816565560, false, a.f102459d);

    /* compiled from: SearchLocation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f102459d = new a();

        /* renamed from: a */
        public final void m82619a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-816565560, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.location.ComposableSingletons$SearchLocationKt.lambda-1.<anonymous> (SearchLocation.kt:868)");
            }
            C18470y.m46502c(C18522g.f60324a.m48568p(interfaceC3048a, C18522g.f60325b), EnumC59867a.f237976g, C35298b.f134843a.m105522b(interfaceC3048a, 6), null, C71330i.m223057b(C18376R.string.clear_text_input_cont_desc, interfaceC3048a, 0), interfaceC3048a, 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82619a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m82618a() {
        return f102458b;
    }
}
