package q13;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import o03.PasswordStrengthInput;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import r13.ValidationsListViewModel;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import z13.C86531i;

/* compiled from: ExcludedValidations.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lr13/b;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr13/b;Landroidx/compose/runtime/a;I)V", "Lo03/y7$a;", "b", "(Lo03/y7$a;)Lr13/b;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: q13.a */
/* loaded from: classes3.dex */
public final class C61845a {

    /* compiled from: ExcludedValidations.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: q13.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ValidationsListViewModel f245922d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ValidationsListViewModel validationsListViewModel) {
            super(2);
            this.f245922d = validationsListViewModel;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-502779567, i14, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.excluded_validations.IdentityExcludedPasswordValidations.<anonymous> (ExcludedValidations.kt:45)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(C2043r1.m7561E(companion2, null, false, 3, null), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 1, null);
            ValidationsListViewModel validationsListViewModel = this.f245922d;
            interfaceC3048a.mo12197N(693286680);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7350m);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3070c interfaceC3070cM12802e = companion.m12802e();
            Modifier modifierMo7513c = c2038p1.mo7513c(companion2, companion.m12806i());
            interfaceC3048a.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12802e, false, interfaceC3048a, 6);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierMo7513c);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7209j, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2024l c2024l = C2024l.f10204a;
            C18472z.m46564b(new EGDSIconSpotlightAttributes(C18376R.drawable.icon__info_outline, false, "Error: ...", null, 8, null), null, interfaceC3048a, 0, 2);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(validationsListViewModel.m197947a().getValue(), null, true, null, null, 0, 58, null);
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            C18400a1.m45685a(C1998d1.m7352o(companion2, 0.0f, C71327f.m223050a(C18376R.dimen.sizing__0x__half, interfaceC3048a, 0), 0.0f, 0.0f, 13, null), eGDSTypographyAttributes, pVar, interfaceC3048a, (AbstractC52077e.p.f208309k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ExcludedValidations.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: q13.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ValidationsListViewModel f245923d;

        /* renamed from: e */
        public final /* synthetic */ int f245924e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ValidationsListViewModel validationsListViewModel, int i14) {
            super(2);
            this.f245923d = validationsListViewModel;
            this.f245924e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C61845a.m192973a(this.f245923d, interfaceC3048a, C53512x1.m167679a(this.f245924e | 1));
        }
    }

    /* renamed from: a */
    public static final void m192973a(@NotNull ValidationsListViewModel viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1705106910);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1705106910, i15, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.excluded_validations.IdentityExcludedPasswordValidations (ExcludedValidations.kt:32)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241305b(interfaceC3048aMo12172C, -502779567, true, new a(viewModel))), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "EXCLUDED_VALIDATION_LIST"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(viewModel, i14));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final ValidationsListViewModel m192974b(@NotNull PasswordStrengthInput.ExcludeValidationsList excludeValidationsList) {
        Intrinsics.checkNotNullParameter(excludeValidationsList, "<this>");
        return new ValidationsListViewModel(excludeValidationsList.getValidationsListItems().getIcon(), C53513x2.m167685f(excludeValidationsList.getValidationsListItems().getTitle(), null, 2, null), C53513x2.m167685f(C86531i.m271558d(excludeValidationsList.getValidationsListItems().m176216c()), null, 2, null));
    }
}
