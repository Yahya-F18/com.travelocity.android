package p13;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import f23.InterfaceC26302c;
import kotlin.C45967s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.PasswordStrengthInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import q13.C61845a;
import r13.C63571a;
import s13.C67049a;
import t13.C71360a;
import y13.C84662a;
import z13.C86531i;

/* compiled from: PasswordStrength.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lo03/y7;", "Lf23/c;", "viewModel", "Ld2/r;", "imeAction", "Landroidx/compose/foundation/text/v;", "keyboardActions", "", "b", "(Lo03/y7;Lf23/c;ILandroidx/compose/foundation/text/v;Landroidx/compose/runtime/a;I)V", "", "readOnly", "Lp13/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLp13/c;ILandroidx/compose/foundation/text/v;Landroidx/compose/runtime/a;I)V", "Lp13/a;", "vm", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p13.b */
/* loaded from: classes3.dex */
public final class C59322b {

    /* compiled from: PasswordStrength.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p13.b$a */
    public static final class a extends Lambda implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59323c f235688d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C59323c c59323c) {
            super(1);
            this.f235688d = c59323c;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f235688d.m185555r(it);
        }
    }

    /* compiled from: PasswordStrength.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p13.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f235689d;

        /* renamed from: e */
        public final /* synthetic */ C59323c f235690e;

        /* renamed from: f */
        public final /* synthetic */ int f235691f;

        /* renamed from: g */
        public final /* synthetic */ C2644v f235692g;

        /* renamed from: h */
        public final /* synthetic */ int f235693h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, C59323c c59323c, int i14, C2644v c2644v, int i15) {
            super(2);
            this.f235689d = z14;
            this.f235690e = c59323c;
            this.f235691f = i14;
            this.f235692g = c2644v;
            this.f235693h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59322b.m185539a(this.f235689d, this.f235690e, this.f235691f, this.f235692g, interfaceC3048a, C53512x1.m167679a(this.f235693h | 1));
        }
    }

    /* compiled from: PasswordStrength.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p13.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f235694d;

        /* renamed from: e */
        public final /* synthetic */ C59323c f235695e;

        /* renamed from: f */
        public final /* synthetic */ int f235696f;

        /* renamed from: g */
        public final /* synthetic */ C2644v f235697g;

        /* renamed from: h */
        public final /* synthetic */ int f235698h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, C59323c c59323c, int i14, C2644v c2644v, int i15) {
            super(2);
            this.f235694d = z14;
            this.f235695e = c59323c;
            this.f235696f = i14;
            this.f235697g = c2644v;
            this.f235698h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59322b.m185539a(this.f235694d, this.f235695e, this.f235696f, this.f235697g, interfaceC3048a, C53512x1.m167679a(this.f235698h | 1));
        }
    }

    /* compiled from: PasswordStrength.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: p13.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PasswordStrengthInput f235699d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f235700e;

        /* renamed from: f */
        public final /* synthetic */ int f235701f;

        /* renamed from: g */
        public final /* synthetic */ C2644v f235702g;

        /* renamed from: h */
        public final /* synthetic */ int f235703h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PasswordStrengthInput passwordStrengthInput, InterfaceC26302c interfaceC26302c, int i14, C2644v c2644v, int i15) {
            super(2);
            this.f235699d = passwordStrengthInput;
            this.f235700e = interfaceC26302c;
            this.f235701f = i14;
            this.f235702g = c2644v;
            this.f235703h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59322b.m185540b(this.f235699d, this.f235700e, this.f235701f, this.f235702g, interfaceC3048a, C53512x1.m167679a(this.f235703h | 1));
        }
    }

    /* renamed from: a */
    public static final void m185539a(boolean z14, @NotNull C59323c viewModel, int i14, @NotNull C2644v keyboardActions, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(keyboardActions, "keyboardActions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1396814897);
        int iMo12223a = interfaceC3048aMo12172C.mo12223a();
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1396814897, i15, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.PasswordStrength (PasswordStrength.kt:71)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(C45967s.m144817i(interfaceC3048aMo12172C, 0), "PASSWORD_STRENGTH");
        interfaceC3048aMo12172C.mo12197N(-483455358);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12197N(-354010079);
        interfaceC3048aMo12172C.mo12197N(1871525642);
        C67049a.m210201a(z14, viewModel, keyboardActions, i14, viewModel.m185554q(), new a(viewModel), interfaceC3048aMo12172C, (i15 & 14) | 64 | ((i15 >> 3) & 896) | ((i15 << 3) & 7168), 0);
        if (C42759h.m134761m(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp), C42759h.m134762p(600)) < 0 && !viewModel.m185553p().getValue().booleanValue()) {
            interfaceC3048aMo12172C.mo12237h(iMo12223a);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new b(z14, viewModel, i14, keyboardActions, i15));
                return;
            }
            return;
        }
        Modifier.Companion companion2 = Modifier.INSTANCE;
        C18518c c18518c = C18518c.f60317a;
        int i16 = C18518c.f60318b;
        C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
        C71360a.m223133a(viewModel.getProgressBar(), interfaceC3048aMo12172C, 8);
        C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
        C63571a.m197939a(viewModel.getIncludeValidationsList(), viewModel.m185554q(), interfaceC3048aMo12172C, 0);
        C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
        C61845a.m192973a(viewModel.getExcludeValidationsList(), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new c(z14, viewModel, i14, keyboardActions, i15));
        }
    }

    /* renamed from: b */
    public static final void m185540b(@NotNull PasswordStrengthInput ToEGDSPasswordStrengthInput, @NotNull InterfaceC26302c viewModel, int i14, @NotNull C2644v keyboardActions, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(ToEGDSPasswordStrengthInput, "$this$ToEGDSPasswordStrengthInput");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(keyboardActions, "keyboardActions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1722669787);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1722669787, i15, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.ToEGDSPasswordStrengthInput (PasswordStrength.kt:37)");
        }
        C59323c c59323c = new C59323c(new C84662a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())), viewModel.mo78177d3(), C71360a.m223135c(ToEGDSPasswordStrengthInput.getProgressBar()), C67049a.m210202b(ToEGDSPasswordStrengthInput.getPasswordInput(), ToEGDSPasswordStrengthInput.getDefaultAccessibilityMessage(), ToEGDSPasswordStrengthInput.getErrorAccessibilityMessage()), C63571a.m197945g(ToEGDSPasswordStrengthInput.getIncludeValidationsList()), C61845a.m192974b(ToEGDSPasswordStrengthInput.getExcludeValidationsList()), viewModel.getResourceHelper());
        interfaceC3048aMo12172C.mo12197N(-1391888408);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(c59323c, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048aMo12172C.mo12221Z();
        viewModel.mo78092z2(m185541c(interfaceC53449i1));
        viewModel.mo78174c2(C86531i.m271556b(ToEGDSPasswordStrengthInput.getPasswordInput()), null, null);
        boolean zBooleanValue = viewModel.getPageState().m241891c().getValue().booleanValue();
        InterfaceC59321a interfaceC59321aM185541c = m185541c(interfaceC53449i1);
        Intrinsics.m123813h(interfaceC59321aM185541c, "null cannot be cast to non-null type com.eg.universal_login.ui.common.component.creation.password_strength.PasswordStrengthViewModel");
        m185539a(zBooleanValue, (C59323c) interfaceC59321aM185541c, i14, keyboardActions, interfaceC3048aMo12172C, (i15 & 896) | 64 | (i15 & 7168));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(ToEGDSPasswordStrengthInput, viewModel, i14, keyboardActions, i15));
        }
    }

    /* renamed from: c */
    public static final InterfaceC59321a m185541c(InterfaceC53449i1<InterfaceC59321a> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}
