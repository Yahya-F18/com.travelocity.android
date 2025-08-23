package in1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pc3.EnumC59868b;

/* compiled from: GoodChoiceComponent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: in1.a */
/* loaded from: classes18.dex */
public final class C34972a {

    /* renamed from: a */
    @NotNull
    public static final C34972a f133327a = new C34972a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f133328b = C76975c.m241306c(931599116, false, a.f133330d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f133329c = C76975c.m241306c(-279979660, false, b.f133331d);

    /* compiled from: GoodChoiceComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: in1.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f133330d = new a();

        /* renamed from: a */
        public final void m104544a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(931599116, i14, -1, "com.eg.shareduicomponents.checkout.goodChoice.ComposableSingletons$GoodChoiceComponentKt.lambda-1.<anonymous> (GoodChoiceComponent.kt:43)");
            }
            C34975d.m104548c(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104544a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GoodChoiceComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: in1.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f133331d = new b();

        /* renamed from: a */
        public final void m104545a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-279979660, i14, -1, "com.eg.shareduicomponents.checkout.goodChoice.ComposableSingletons$GoodChoiceComponentKt.lambda-2.<anonymous> (GoodChoiceComponent.kt:57)");
            }
            int i15 = C18515R.drawable.icon__thumb_up;
            EnumC59868b enumC59868b = EnumC59868b.f237985g;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18472z.m46563a(i15, C3519q2.m15206a(C2043r1.m7571f(C2043r1.m7587v(C1998d1.m7348k(companion, c18518c.m48388j4(interfaceC3048a, i16)), c18518c.m48444q4(interfaceC3048a, i16)), 0.0f, 1, null), "GoodChoiceSpotlightIcon"), false, enumC59868b, null, interfaceC3048a, 3072, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104545a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m104542a() {
        return f133328b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m104543b() {
        return f133329c;
    }
}
