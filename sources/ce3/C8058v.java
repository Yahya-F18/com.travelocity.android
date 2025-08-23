package ce3;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ce3.C8058v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.egds.components.lodging.C18500R;
import fe3.C27058d;
import fe3.EGDSTeamThemedRateTemplate;
import fe3.EnumC27057c;
import java.time.LocalDate;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ra3.EnumC63917a;
import ra3.EnumC63918b;
import ra3.EnumC63919c;
import ra3.EnumC63921e;

/* compiled from: EGDSTeamRatesDayTemplate.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ag\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u001b\u001a\u0004\u0018\u00010\u0019*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\"\u001a\u00020!*\u00020\u00102\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#\u001aC\u0010$\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010*\u001a\u00020)*\u00020&2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljava/time/LocalDate;", "currentDate", "", IdentifiersLandingPage.TEST_TAG_LOADING, "Lce3/a;", "dayRate", "Lfe3/e;", "ratesTemplate", "Lra3/b;", "dayTemplateTime", "Lra3/a;", "daySelectionState", "Lra3/c;", "dayTextStyle", "Lra3/e;", "dayTemplateTheme", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/time/LocalDate;ZLce3/a;Lfe3/e;Lra3/b;Lra3/a;Lra3/c;Lra3/e;Landroidx/compose/runtime/a;II)V", "n", "(Landroidx/compose/ui/Modifier;Lfe3/e;)Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "context", "", "rateLevel", "m", "(Ljava/time/LocalDate;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "selectionState", "Lfe3/c;", "priceTheme", "isToday", "Landroidx/compose/ui/graphics/Color;", "p", "(Lra3/e;Lra3/a;Lfe3/c;ZLandroidx/compose/runtime/a;I)J", "j", "(Landroidx/compose/ui/Modifier;Lce3/a;ZLra3/a;Lfe3/e;Lra3/e;Landroidx/compose/runtime/a;II)V", "Ll2/v;", "Ll2/d;", "density", "Ll2/h;", "q", "(JLl2/d;)F", "", "o", "(Landroidx/compose/runtime/a;I)F", "lodging_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ce3.v */
/* loaded from: classes8.dex */
public final class C8058v {

    /* compiled from: EGDSTeamRatesDayTemplate.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ce3.v$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamThemedRateTemplate f41406d;

        public a(EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate) {
            this.f41406d = eGDSTeamThemedRateTemplate;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m33142h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSTeamRatesDayTemplate_BACKGROUND_THEME_SHOWN");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m33143g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1534793615);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1534793615, i14, -1, "com.expediagroup.egds.components.lodging.composables.addThemedBackground.<anonymous> (EGDSTeamRatesDayTemplate.kt:142)");
            }
            Modifier modifierM6777c = C1882e.m6777c(Modifier.INSTANCE, this.f41406d.getPriceTheme().m80315b(interfaceC3048a, 0), this.f41406d.getBackgroundShape().m80312b(interfaceC3048a, 0));
            interfaceC3048a.mo12271u(798031095);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ce3.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8058v.a.m33142h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierThen = composed.then(C77028m.m241498f(modifierM6777c, false, (Function1) objMo12199O, 1, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m33143g(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m33129f(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final java.time.LocalDate r25, boolean r26, ce3.DayRate r27, @org.jetbrains.annotations.NotNull final fe3.EGDSTeamThemedRateTemplate r28, ra3.EnumC63918b r29, ra3.EnumC63917a r30, ra3.EnumC63919c r31, ra3.EnumC63921e r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1131
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ce3.C8058v.m33129f(androidx.compose.ui.Modifier, java.time.LocalDate, boolean, ce3.a, fe3.e, ra3.b, ra3.a, ra3.c, ra3.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m33130g(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "EGDSTeamRatesDayTemplate_SHOWN");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m33131h(Modifier modifier, LocalDate localDate, boolean z14, DayRate dayRate, EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate, EnumC63918b enumC63918b, EnumC63917a enumC63917a, EnumC63919c enumC63919c, EnumC63921e enumC63921e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33129f(modifier, localDate, z14, dayRate, eGDSTeamThemedRateTemplate, enumC63918b, enumC63917a, enumC63919c, enumC63921e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m33132i(Modifier modifier, LocalDate localDate, boolean z14, DayRate dayRate, EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate, EnumC63918b enumC63918b, EnumC63917a enumC63917a, EnumC63919c enumC63919c, EnumC63921e enumC63921e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33129f(modifier, localDate, z14, dayRate, eGDSTeamThemedRateTemplate, enumC63918b, enumC63917a, enumC63919c, enumC63921e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m33133j(androidx.compose.p019ui.Modifier r33, final ce3.DayRate r34, final boolean r35, final ra3.EnumC63917a r36, final fe3.EGDSTeamThemedRateTemplate r37, ra3.EnumC63921e r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ce3.C8058v.m33133j(androidx.compose.ui.Modifier, ce3.a, boolean, ra3.a, fe3.e, ra3.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m33134k(Modifier modifier, DayRate dayRate, boolean z14, EnumC63917a enumC63917a, EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate, EnumC63921e enumC63921e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33133j(modifier, dayRate, z14, enumC63917a, eGDSTeamThemedRateTemplate, enumC63921e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m33135l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "EGDSTeamRatesDayTemplate_PRICE_SHOWN");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final String m33136m(LocalDate localDate, Context context, String str) {
        String string;
        try {
            string = C37921a.m113651c(context, C18500R.string.team_calendar_rate_day_accessibility_label_TEMPLATE).m113662l("month", localDate.getMonth().name()).m113661k("day", localDate.getDayOfMonth()).m113657b().toString();
        } catch (IllegalArgumentException unused) {
            string = null;
        }
        if (str == null) {
            return string;
        }
        return ((Object) string) + ", " + str;
    }

    /* renamed from: n */
    public static final Modifier m33137n(Modifier modifier, EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate) {
        return C3093f.m12880c(modifier, null, new a(eGDSTeamThemedRateTemplate), 1, null);
    }

    /* renamed from: o */
    public static final float m33138o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1166629480);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1166629480, i14, -1, "com.expediagroup.egds.components.lodging.composables.getSystemFontScale (EGDSTeamRatesDayTemplate.kt:264)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    /* renamed from: p */
    public static final long m33139p(@NotNull EnumC63921e enumC63921e, @NotNull EnumC63917a selectionState, @NotNull EnumC27057c priceTheme, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        long jM198803b;
        Intrinsics.checkNotNullParameter(enumC63921e, "<this>");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        Intrinsics.checkNotNullParameter(priceTheme, "priceTheme");
        interfaceC3048a.mo12271u(-12524058);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-12524058, i14, -1, "com.expediagroup.egds.components.lodging.composables.priceTextColor (EGDSTeamRatesDayTemplate.kt:196)");
        }
        boolean z15 = selectionState == EnumC63917a.f254859f;
        boolean z16 = selectionState == EnumC63917a.f254858e;
        if (priceTheme != EnumC27057c.f99202d) {
            interfaceC3048a.mo12271u(-364336802);
            jM198803b = priceTheme.m80316i(interfaceC3048a, (i14 >> 6) & 14);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-364285249);
            jM198803b = enumC63921e.m198803b(interfaceC3048a, i14 & 14);
            interfaceC3048a.mo12262r();
        }
        if (z14 && z15) {
            interfaceC3048a.mo12271u(126802472);
            jM198803b = C27058d.f99209a.m80317a(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (z14) {
            interfaceC3048a.mo12271u(126804622);
            jM198803b = C27058d.f99209a.m80318b(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(126807240);
            jM198803b = C27058d.f99209a.m80317a(interfaceC3048a, 6);
            interfaceC3048a.mo12262r();
        } else if (z16) {
            interfaceC3048a.mo12271u(126808741);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(126809701);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM198803b;
    }

    /* renamed from: q */
    public static final float m33140q(long j14, InterfaceC42755d interfaceC42755d) {
        return interfaceC42755d.mo6761o(j14);
    }
}
