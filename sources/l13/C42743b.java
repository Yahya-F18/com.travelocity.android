package l13;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.google.accompanist.flowlayout.EnumC18766c;
import com.google.accompanist.flowlayout.FlowKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d23.C21206h;
import f23.InterfaceC26302c;
import kotlin.C45949a;
import kotlin.C45951c;
import kotlin.C45953e;
import kotlin.C45957i;
import kotlin.C45958j;
import kotlin.C45959k;
import kotlin.C45960l;
import kotlin.C45961m;
import kotlin.C45962n;
import kotlin.C45964p;
import kotlin.C45967s;
import kotlin.C45968t;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import n13.C53610c;
import o03.BasicBlock;
import o03.CheckBox;
import o03.ConsentNestedCheckBox;
import o03.EgdsNumberInputField;
import o03.EmailInput;
import o03.ErrorStandardMessageCard;
import o03.Heading;
import o03.IdentityButton;
import o03.IdentityImage;
import o03.IdentityImageGallery;
import o03.IdentityInfoLinkComponent;
import o03.IdentityLegalConsentPopupComponent;
import o03.IdentityResendButton;
import o03.IdentitySocialButton;
import o03.IdentityText;
import o03.PasswordInput;
import o03.PasswordStrengthInput;
import o03.SpannableText;
import o03.StandardLink;
import o03.TextInput;
import o13.C56824a;
import org.jetbrains.annotations.NotNull;
import p13.C59322b;
import p166d2.C21173r;
import p658v0.C76975c;
import v03.EnumC77014t;
import v03.InterfaceC77015u;

/* compiled from: ElementMapper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aB\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Lo03/c$a;", "Lf23/c;", "viewModel", "Ll2/h;", "bottomSpace", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Ld2/r;", "imeAction", "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "", PhoneLaunchActivity.TAG, "(Lo03/c$a;Lf23/c;FLandroidx/compose/foundation/text/v;IILandroidx/compose/runtime/a;II)Z", "Lo03/w4;", "socialButton", "", "b", "(Lo03/w4;Lf23/c;Landroidx/compose/runtime/a;I)V", "e", "(Landroidx/compose/runtime/a;I)Z", "Lo03/r2;", "identityInfoLinkComponent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/r2;Lf23/c;Landroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l13.b */
/* loaded from: classes3.dex */
public final class C42743b {

    /* compiled from: ElementMapper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: l13.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityInfoLinkComponent f170377d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170378e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(IdentityInfoLinkComponent identityInfoLinkComponent, InterfaceC26302c interfaceC26302c) {
            super(2);
            this.f170377d = identityInfoLinkComponent;
            this.f170378e = interfaceC26302c;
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
                C3049b.m12472S(1776014743, i14, -1, "com.eg.universal_login.ui.common.component.composition.InfoLinks.<anonymous> (ElementMapper.kt:144)");
            }
            C45960l.m144747c(this.f170377d.getContactUs().getStandardLink(), this.f170378e, interfaceC3048a, 8);
            C45960l.m144745a(this.f170377d.getTraderInformation().getIdentityTraderInfoLink(), this.f170378e, interfaceC3048a, 8);
            C45960l.m144747c(this.f170377d.getDeleteData().getStandardLink(), this.f170378e, interfaceC3048a, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ElementMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityInfoLinkComponent f170379d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170380e;

        /* renamed from: f */
        public final /* synthetic */ int f170381f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(IdentityInfoLinkComponent identityInfoLinkComponent, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f170379d = identityInfoLinkComponent;
            this.f170380e = interfaceC26302c;
            this.f170381f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C42743b.m134689a(this.f170379d, this.f170380e, interfaceC3048a, C53512x1.m167679a(this.f170381f | 1));
        }
    }

    /* compiled from: ElementMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentitySocialButton f170382d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170383e;

        /* renamed from: f */
        public final /* synthetic */ int f170384f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IdentitySocialButton identitySocialButton, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f170382d = identitySocialButton;
            this.f170383e = interfaceC26302c;
            this.f170384f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C42743b.m134690b(this.f170382d, this.f170383e, interfaceC3048a, C53512x1.m167679a(this.f170384f | 1));
        }
    }

    /* renamed from: a */
    public static final void m134689a(IdentityInfoLinkComponent identityInfoLinkComponent, InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1400389533);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1400389533, i14, -1, "com.eg.universal_login.ui.common.component.composition.InfoLinks (ElementMapper.kt:138)");
        }
        FlowKt.m49506c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, EnumC18766c.f61134e, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), null, 0.0f, null, C76975c.m241305b(interfaceC3048aMo12172C, 1776014743, true, new a(identityInfoLinkComponent, interfaceC26302c)), interfaceC3048aMo12172C, 12583302, 114);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(identityInfoLinkComponent, interfaceC26302c, i14));
        }
    }

    /* renamed from: b */
    public static final void m134690b(IdentitySocialButton identitySocialButton, InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-234116599);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-234116599, i14, -1, "com.eg.universal_login.ui.common.component.composition.SocialButton (ElementMapper.kt:122)");
        }
        if (m134693e(interfaceC3048aMo12172C, 0)) {
            interfaceC3048aMo12172C.mo12197N(-1862923061);
            C45949a.m144698a(interfaceC26302c, identitySocialButton, interfaceC3048aMo12172C, ((i14 >> 3) & 14) | 64);
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(-1862922994);
            C45961m.m144755b(identitySocialButton, interfaceC26302c, interfaceC3048aMo12172C, (i14 & 112) | 8);
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(identitySocialButton, interfaceC26302c, i14));
        }
    }

    /* renamed from: e */
    public static final boolean m134693e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-49717206);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-49717206, i14, -1, "com.eg.universal_login.ui.common.component.composition.isAppShellEnabledForSocialLogin (ElementMapper.kt:132)");
        }
        InterfaceC77015u interfaceC77015u = (InterfaceC77015u) interfaceC3048a.mo12231e(C21206h.m62314a());
        boolean z14 = false;
        if (interfaceC77015u != null && InterfaceC77015u.a.m241402b(interfaceC77015u, EnumC77014t.f312788k, false, 2, null)) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return z14;
    }

    /* renamed from: f */
    public static final boolean m134694f(@NotNull BasicBlock.Element toView, @NotNull InterfaceC26302c viewModel, float f14, C2644v c2644v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        InterfaceC26302c interfaceC26302c;
        boolean z14;
        InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
        Intrinsics.checkNotNullParameter(toView, "$this$toView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        interfaceC3048a2.mo12197N(-1184389750);
        C2644v c2644vM10427a = (i17 & 4) != 0 ? C2644v.INSTANCE.m10427a() : c2644v;
        int iM62152a = (i17 & 8) != 0 ? C21173r.INSTANCE.m62152a() : i14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1184389750, i16, -1, "com.eg.universal_login.ui.common.component.composition.toView (ElementMapper.kt:45)");
        }
        Heading heading = toView.getHeading();
        interfaceC3048a2.mo12197N(649937234);
        if (heading != null) {
            C45957i.m144729a(heading, i15, interfaceC3048a2, ((i16 >> 12) & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        IdentityButton identityButton = toView.getIdentityButton();
        interfaceC3048a2.mo12197N(649937303);
        if (identityButton != null) {
            C45951c.m144707a(identityButton, viewModel, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        TextInput textInput = toView.getTextInput();
        interfaceC3048a2.mo12197N(649937359);
        if (textInput != null) {
            int i18 = i16 >> 3;
            C45967s.m144813e(textInput, viewModel, c2644vM10427a, iM62152a, interfaceC3048a2, (i16 & 112) | 8 | (i18 & 896) | (i18 & 7168), 0);
        }
        interfaceC3048a2.mo12221Z();
        EmailInput emailInput = toView.getEmailInput();
        interfaceC3048a2.mo12197N(649937527);
        if (emailInput != null) {
            int i19 = i16 >> 3;
            C45967s.m144810b(emailInput, viewModel, c2644vM10427a, iM62152a, interfaceC3048a2, (i19 & 7168) | (i16 & 112) | 8 | (i19 & 896), 0);
        }
        interfaceC3048a2.mo12221Z();
        PasswordInput passwordInput = toView.getPasswordInput();
        interfaceC3048a2.mo12197N(649937696);
        if (passwordInput != null) {
            int i24 = i16 >> 3;
            C45967s.m144812d(passwordInput, viewModel, c2644vM10427a, iM62152a, interfaceC3048a2, (i24 & 7168) | (i16 & 112) | 8 | (i24 & 896), 0);
        }
        interfaceC3048a2.mo12221Z();
        PasswordStrengthInput passwordStrengthInput = toView.getPasswordStrengthInput();
        interfaceC3048a2.mo12197N(649937875);
        if (passwordStrengthInput == null) {
            interfaceC26302c = viewModel;
        } else {
            interfaceC26302c = viewModel;
            C59322b.m185540b(passwordStrengthInput, interfaceC26302c, iM62152a, c2644vM10427a, interfaceC3048a2, (i16 & 7168) | (i16 & 112) | 8 | ((i16 >> 6) & 896));
        }
        interfaceC3048a2.mo12221Z();
        CheckBox checkBox = toView.getCheckBox();
        interfaceC3048a2.mo12197N(649938049);
        if (checkBox != null) {
            C45953e.m144718b(checkBox, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        SpannableText spannableText = toView.getSpannableText();
        interfaceC3048a2.mo12197N(649938111);
        if (spannableText != null) {
            C45960l.m144746b(spannableText, interfaceC26302c, null, interfaceC3048a, (i16 & 112) | 8, 2);
            interfaceC3048a2 = interfaceC3048a;
        }
        interfaceC3048a2.mo12221Z();
        IdentitySocialButton identitySocialButton = toView.getIdentitySocialButton();
        interfaceC3048a2.mo12197N(649938176);
        if (identitySocialButton != null) {
            m134690b(identitySocialButton, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        ErrorStandardMessageCard errorStandardMessageCard = toView.getErrorStandardMessageCard();
        interfaceC3048a2.mo12197N(649938320);
        if (errorStandardMessageCard == null) {
            z14 = true;
        } else {
            InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
            C45964p.m144790f(errorStandardMessageCard, interfaceC26302c, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f14, 7, null), interfaceC3048a3, (i16 & 112) | 8, 0);
            interfaceC3048a2 = interfaceC3048a3;
            z14 = false;
        }
        boolean z15 = z14;
        interfaceC3048a2.mo12221Z();
        ConsentNestedCheckBox consentNestedCheckBox = toView.getConsentNestedCheckBox();
        interfaceC3048a2.mo12197N(649938556);
        if (consentNestedCheckBox != null) {
            C56824a.m177200c(consentNestedCheckBox, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        IdentityInfoLinkComponent identityInfoLinkComponent = toView.getIdentityInfoLinkComponent();
        interfaceC3048a2.mo12197N(649938632);
        if (identityInfoLinkComponent != null) {
            m134689a(identityInfoLinkComponent, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        IdentityResendButton identityResendButton = toView.getIdentityResendButton();
        interfaceC3048a2.mo12197N(649938756);
        if (identityResendButton != null) {
            C45962n.m144778a(identityResendButton, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        EgdsNumberInputField egdsNumberInputField = toView.getEgdsNumberInputField();
        interfaceC3048a2.mo12197N(649938825);
        if (egdsNumberInputField != null) {
            C45967s.m144811c(egdsNumberInputField, interfaceC26302c, null, 0, interfaceC3048a2, (i16 & 112) | 8, 6);
        }
        interfaceC3048a2.mo12221Z();
        IdentityText identityText = toView.getIdentityText();
        interfaceC3048a2.mo12197N(649938889);
        if (identityText != null) {
            C45968t.m144821a(identityText, i15, interfaceC3048a2, ((i16 >> 12) & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        StandardLink standardLink = toView.getStandardLink();
        interfaceC3048a2.mo12197N(649938950);
        if (standardLink != null) {
            C45960l.m144747c(standardLink, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        IdentityImageGallery identityImageGallery = toView.getIdentityImageGallery();
        interfaceC3048a2.mo12197N(649939015);
        if (identityImageGallery != null) {
            C45959k.m144742c(identityImageGallery, interfaceC26302c.mo78067N2(), interfaceC3048a2, 8);
        }
        interfaceC3048a2.mo12221Z();
        IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent = toView.getIdentityLegalConsentPopupComponent();
        interfaceC3048a2.mo12197N(649939120);
        if (identityLegalConsentPopupComponent != null) {
            C53610c.m168057g(identityLegalConsentPopupComponent, interfaceC26302c, interfaceC3048a2, (i16 & 112) | 8);
        }
        interfaceC3048a2.mo12221Z();
        IdentityImage identityImage = toView.getIdentityImage();
        interfaceC3048a2.mo12197N(649939175);
        if (identityImage != null) {
            C45958j.m144731a(identityImage, interfaceC26302c, 0, 0.0f, interfaceC3048a2, (i16 & 112) | 8, 6);
        }
        interfaceC3048a.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return z15;
    }
}
