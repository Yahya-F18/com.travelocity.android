package ii2;

import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import db3.EGDSColorTheme;
import ke.EgdsThemeProvider;
import ke.EgdsThemeProviderConfig;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.wq0;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.LoyaltyAccountSummaryQuery;
import re.TravelerProfileSummaryResponse;
import s72.C68039o;
import tz2.InterfaceC74590v;

/* compiled from: AccountSummary.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a}\u0010\u0013\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001ak\u0010\u0017\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0019\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwb/k0$e;", "loyaltyAccountSummary", "Lre/wd0;", "travelerProfile", "Lkotlin/Function1;", "", "", "linkClick", "Ltz2/v;", "tracking", "Landroidx/compose/ui/Modifier;", "modifier", "", "isAccountSummaryLoading", "Lkotlin/Function0;", "onAvatarClick", "Lii2/q0;", "variant", "onError", PhoneLaunchActivity.TAG, "(Lwb/k0$e;Lre/wd0;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lii2/q0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lwb/k0$h;", "traveler", "j", "(Lwb/k0$e;Lkotlin/jvm/functions/Function1;Ltz2/v;Lwb/k0$h;Lre/wd0;Lkotlin/jvm/functions/Function0;ZLii2/q0;Landroidx/compose/runtime/a;II)V", "darkMode", "Ldb3/c;", "m", "(Lwb/k0$e;ZLandroidx/compose/runtime/a;II)Ldb3/c;", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.q */
/* loaded from: classes18.dex */
public final class C34680q {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103387f(final p699wb.LoyaltyAccountSummaryQuery.LoyaltyAccountSummary r21, final re.TravelerProfileSummaryResponse r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r24, androidx.compose.p019ui.Modifier r25, boolean r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, ii2.EnumC34681q0 r28, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34680q.m103387f(wb.k0$e, re.wd0, kotlin.jvm.functions.Function1, tz2.v, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, ii2.q0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m103388g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m103389h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m103390i(LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function1 function1, InterfaceC74590v interfaceC74590v, Modifier modifier, boolean z14, Function0 function0, EnumC34681q0 enumC34681q0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103387f(loyaltyAccountSummary, travelerProfileSummaryResponse, function1, interfaceC74590v, modifier, z14, function0, enumC34681q0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103391j(final p699wb.LoyaltyAccountSummaryQuery.LoyaltyAccountSummary r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r22, final p699wb.LoyaltyAccountSummaryQuery.Traveler r23, final re.TravelerProfileSummaryResponse r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, boolean r26, @org.jetbrains.annotations.NotNull final ii2.EnumC34681q0 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34680q.m103391j(wb.k0$e, kotlin.jvm.functions.Function1, tz2.v, wb.k0$h, re.wd0, kotlin.jvm.functions.Function0, boolean, ii2.q0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m103392k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m103393l(LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, Function1 function1, InterfaceC74590v interfaceC74590v, LoyaltyAccountSummaryQuery.Traveler traveler, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function0 function0, boolean z14, EnumC34681q0 enumC34681q0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103391j(loyaltyAccountSummary, function1, interfaceC74590v, traveler, travelerProfileSummaryResponse, function0, z14, enumC34681q0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final EGDSColorTheme m103394m(LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EGDSColorTheme eGDSColorThemeM213528h;
        LoyaltyAccountSummaryQuery.Theme theme;
        EgdsThemeProvider egdsThemeProvider;
        EgdsThemeProvider.DarkMode darkMode;
        EgdsThemeProviderConfig egdsThemeProviderConfig;
        LoyaltyAccountSummaryQuery.Theme theme2;
        EgdsThemeProvider egdsThemeProvider2;
        EgdsThemeProvider.LightMode lightMode;
        EgdsThemeProviderConfig egdsThemeProviderConfig2;
        interfaceC3048a.mo12271u(365233407);
        if ((i15 & 2) != 0) {
            z14 = C2654u.m10476a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(365233407, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.extractThemeFromLoyaltyAccountSummary (AccountSummary.kt:112)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(1931743745);
            wq0 themeProviderColor = (loyaltyAccountSummary == null || (theme = loyaltyAccountSummary.getTheme()) == null || (egdsThemeProvider = theme.getEgdsThemeProvider()) == null || (darkMode = egdsThemeProvider.getDarkMode()) == null || (egdsThemeProviderConfig = darkMode.getEgdsThemeProviderConfig()) == null) ? null : egdsThemeProviderConfig.getThemeProviderColor();
            eGDSColorThemeM213528h = themeProviderColor != null ? C68039o.m213528h(themeProviderColor, interfaceC3048a, 0) : null;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1931575136);
            wq0 themeProviderColor2 = (loyaltyAccountSummary == null || (theme2 = loyaltyAccountSummary.getTheme()) == null || (egdsThemeProvider2 = theme2.getEgdsThemeProvider()) == null || (lightMode = egdsThemeProvider2.getLightMode()) == null || (egdsThemeProviderConfig2 = lightMode.getEgdsThemeProviderConfig()) == null) ? null : egdsThemeProviderConfig2.getThemeProviderColor();
            eGDSColorThemeM213528h = themeProviderColor2 != null ? C68039o.m213528h(themeProviderColor2, interfaceC3048a, 0) : null;
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM213528h;
    }
}
