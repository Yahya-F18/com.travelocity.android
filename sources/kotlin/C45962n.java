package kotlin;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5597e0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.p063eg.universal_login.p068ui.C9492R;
import d23.C21199a;
import f23.InterfaceC26302c;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md3.AbstractC52073a;
import o03.ClientSideAnalytics;
import o03.IdentityResendButton;
import o03.UiTertiaryButton;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import r03.C63528a;
import v03.C76996b;
import v03.InterfaceC76995a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ResendButton.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Lo03/z3;", "Lf23/c;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/z3;Lf23/c;Landroidx/compose/runtime/a;I)V", "", "countDown", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.n */
/* loaded from: classes3.dex */
public final class C45962n {

    /* compiled from: ResendButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.n$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184660d;

        /* renamed from: e */
        public final /* synthetic */ IdentityResendButton f184661e;

        /* renamed from: f */
        public final /* synthetic */ int f184662f;

        /* renamed from: g */
        public final /* synthetic */ ClientSideAnalytics f184663g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC76995a f184664h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26302c interfaceC26302c, IdentityResendButton identityResendButton, int i14, ClientSideAnalytics clientSideAnalytics, InterfaceC76995a interfaceC76995a) {
            super(0);
            this.f184660d = interfaceC26302c;
            this.f184661e = identityResendButton;
            this.f184662f = i14;
            this.f184663g = clientSideAnalytics;
            this.f184664h = interfaceC76995a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f184660d.getPageState().m241894f().getValue() == null) {
                IdentityResendButton identityResendButton = this.f184661e;
                InterfaceC26302c interfaceC26302c = this.f184660d;
                int i14 = this.f184662f;
                ClientSideAnalytics clientSideAnalytics = this.f184663g;
                InterfaceC76995a interfaceC76995a = this.f184664h;
                interfaceC26302c.mo78075c0(identityResendButton, i14, identityResendButton.getAction().getIdentitySubmitAction());
                if (clientSideAnalytics == null || interfaceC76995a == null) {
                    return;
                }
                C76996b.m241365b(interfaceC76995a, C63528a.m197810a(clientSideAnalytics));
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* compiled from: ResendButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.n$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityResendButton f184665d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184666e;

        /* renamed from: f */
        public final /* synthetic */ int f184667f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(IdentityResendButton identityResendButton, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184665d = identityResendButton;
            this.f184666e = interfaceC26302c;
            this.f184667f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45962n.m144778a(this.f184665d, this.f184666e, interfaceC3048a, C53512x1.m167679a(this.f184667f | 1));
        }
    }

    /* renamed from: a */
    public static final void m144778a(@NotNull IdentityResendButton identityResendButton, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        UiTertiaryButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(identityResendButton, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(140861525);
        if (C3049b.m12463J()) {
            C3049b.m12472S(140861525, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToResendButton (ResendButton.kt:24)");
        }
        interfaceC3048aMo12172C.mo12197N(1872319815);
        boolean z14 = (((i14 & 112) ^ 48) > 32 && interfaceC3048aMo12172C.mo12268t(viewModel)) || (i14 & 48) == 32;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = viewModel.mo78162Y();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b((InterfaceC5597e0) objMo12199O, null, interfaceC3048aMo12172C, 8, 1);
        Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048aMo12172C.mo12231e(C21199a.m62288a());
        int maxTimerInSeconds = identityResendButton.getMaxTimerInSeconds();
        boolean z15 = m144779b(interfaceC53426d3M167615b) == 0 && !viewModel.getPageState().m241896h().getValue().booleanValue();
        UiTertiaryButton uiTertiaryButton = identityResendButton.getButtonElement().getUiTertiaryButton();
        ClientSideAnalytics clientSideAnalytics = (uiTertiaryButton == null || (analytics = uiTertiaryButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (z15) {
            interfaceC3048aMo12172C.mo12197N(1872320246);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null);
            UiTertiaryButton uiTertiaryButton2 = identityResendButton.getButtonElement().getUiTertiaryButton();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(tertiary, null, uiTertiaryButton2 != null ? uiTertiaryButton2.getPrimary() : null, false, false, false, null, 122, null), new a(viewModel, identityResendButton, maxTimerInSeconds, clientSideAnalytics, interfaceC76995a), null, null, interfaceC3048a2, 0, 12);
            interfaceC3048a2.mo12221Z();
            i15 = 1;
        } else {
            interfaceC3048aMo12172C.mo12197N(1872320979);
            String string = context.getString(C9492R.string.ul_resend_button_countdown_placeholder);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String infoText = identityResendButton.getInfoText();
            if (infoText == null) {
                infoText = "";
            }
            String strM130405H = C41405k.m130405H(identityResendButton.getTimerText(), string, String.valueOf(m144779b(interfaceC53426d3M167615b)), false);
            i15 = 1;
            C18465v0.m46468a(infoText + "\n" + strM130405H, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
        }
        viewModel.mo78206y2(maxTimerInSeconds, i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(identityResendButton, viewModel, i14));
        }
    }

    /* renamed from: b */
    public static final int m144779b(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }
}
