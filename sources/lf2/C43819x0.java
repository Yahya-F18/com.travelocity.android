package lf2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import hl2.C32368f;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.EnumC73855f;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf2.C43819x0;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sp1.C69530h;
import sp1.C69537o;
import sp1.EnumC69528f;
import sy.RatePlan;
import zb2.C87042g0;
import zb2.PricingCoachMarkTnlFields;

/* compiled from: BottomBarPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ao\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001ao\u0010\u0016\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aQ\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", AppsFlyerConstants.PRICE, "priceQualifier", "Lsy/qt;", "ratePlan", "secondaryPrice", "", "shouldShowCoachMark", "isFeeInclusive", "isDateless", "Lzb2/i0;", "tnlFields", "Ltp1/f;", "lodgingTemplate", "", "j", "(Landroidx/compose/foundation/layout/o1;Ljava/lang/String;Ljava/lang/String;Lsy/qt;Ljava/lang/String;ZZZLzb2/i0;Ltp1/f;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "strikeOutAmount", "disclaimerText", "p", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZZZLtp1/f;Ljava/lang/String;Ljava/lang/String;Lzb2/i0;Landroidx/compose/runtime/a;II)V", "m", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "strikeOutPrice", "strikeOutAccessibilityLabel", "useAlternativeTextStyle", "Lkotlin/Function0;", "onClick", "s", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf2.x0 */
/* loaded from: classes19.dex */
public final class C43819x0 {

    /* compiled from: BottomBarPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.x0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C69530h f175682d;

        /* renamed from: e */
        public final /* synthetic */ PricingCoachMarkTnlFields f175683e;

        /* compiled from: BottomBarPriceSummary.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: lf2.x0$a$a, reason: collision with other inner class name */
        public static final class C89935a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PricingCoachMarkTnlFields f175684d;

            /* renamed from: e */
            public final /* synthetic */ C69530h f175685e;

            public C89935a(PricingCoachMarkTnlFields pricingCoachMarkTnlFields, C69530h c69530h) {
                this.f175684d = pricingCoachMarkTnlFields;
                this.f175685e = c69530h;
            }

            /* renamed from: h */
            public static final Unit m137660h(C69530h c69530h) {
                c69530h.m217153c();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m137661g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2136168188, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.PriceLabel.<anonymous>.<anonymous>.<anonymous> (BottomBarPriceSummary.kt:178)");
                }
                PricingCoachMarkTnlFields pricingCoachMarkTnlFields = this.f175684d;
                interfaceC3048a.mo12271u(-160144539);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f175685e);
                final C69530h c69530h = this.f175685e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: lf2.w0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43819x0.a.C89935a.m137660h(c69530h);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C43788m0.m137591e(null, pricingCoachMarkTnlFields, (Function0) objMo12199O, interfaceC3048a, 0, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m137661g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(C69530h c69530h, PricingCoachMarkTnlFields pricingCoachMarkTnlFields) {
            this.f175682d = c69530h;
            this.f175683e = pricingCoachMarkTnlFields;
        }

        /* renamed from: a */
        public final void m137658a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1285328613, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.PriceLabel.<anonymous>.<anonymous> (BottomBarPriceSummary.kt:177)");
            }
            C69537o.m217169g(null, this.f175682d.getPosition(), C76975c.m241308e(-2136168188, true, new C89935a(this.f175683e, this.f175682d), interfaceC3048a, 54), interfaceC3048a, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m137658a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137645j(@org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2035o1 r28, final java.lang.String r29, final java.lang.String r30, final sy.RatePlan r31, java.lang.String r32, boolean r33, boolean r34, boolean r35, zb2.PricingCoachMarkTnlFields r36, @org.jetbrains.annotations.NotNull final kotlin.EnumC73855f r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43819x0.m137645j(androidx.compose.foundation.layout.o1, java.lang.String, java.lang.String, sy.qt, java.lang.String, boolean, boolean, boolean, zb2.i0, tp1.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m137646k(InterfaceC2035o1 interfaceC2035o1, String str, String str2, RatePlan ratePlan, String str3, boolean z14, boolean z15, boolean z16, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, EnumC73855f enumC73855f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137645j(interfaceC2035o1, str, str2, ratePlan, str3, z14, z15, z16, pricingCoachMarkTnlFields, enumC73855f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m137647l(InterfaceC2035o1 interfaceC2035o1, String str, String str2, RatePlan ratePlan, String str3, boolean z14, boolean z15, boolean z16, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, EnumC73855f enumC73855f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137645j(interfaceC2035o1, str, str2, ratePlan, str3, z14, z15, z16, pricingCoachMarkTnlFields, enumC73855f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m137648m(String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String str3;
        final String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1805007793);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str4 = str;
        } else {
            if (i17 != 0) {
                str2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1805007793, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomSheetStrikeOutPrice (BottomBarPriceSummary.kt:239)");
            }
            interfaceC3048aMo12172C.mo12271u(-64591254);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-64589953);
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                str3 = str2;
                C32368f.m95822c(str3, interfaceC53449i1, false, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48, 4);
            } else {
                str3 = str2;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-64586525);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: lf2.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43819x0.m137649n(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 << 3;
            String str5 = str3;
            str4 = str;
            m137654s(null, str4, str5, null, false, function0, interfaceC3048aMo12172C, (i18 & 112) | 196608 | (i18 & 896), 25);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lf2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43819x0.m137650o(str4, str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m137649n(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m137650o(String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137648m(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137651p(androidx.compose.p019ui.Modifier r29, final java.lang.String r30, final java.lang.String r31, final boolean r32, final boolean r33, final boolean r34, final kotlin.EnumC73855f r35, java.lang.String r36, java.lang.String r37, zb2.PricingCoachMarkTnlFields r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43819x0.m137651p(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, boolean, boolean, boolean, tp1.f, java.lang.String, java.lang.String, zb2.i0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m137652q(Modifier modifier, String str, String str2, boolean z14, boolean z15, boolean z16, EnumC73855f enumC73855f, String str3, String str4, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137651p(modifier, str, str2, z14, z15, z16, enumC73855f, str3, str4, pricingCoachMarkTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m137653r(Context context, EnumC69528f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == EnumC69528f.f278680d) {
            C87042g0.f359895a.m273247e(context);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137654s(androidx.compose.p019ui.Modifier r26, final java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, final kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43819x0.m137654s(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m137655t(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Modifier m137656u(Function0 function0, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C2258n.m8471d(conditional, false, null, null, function0, 7, null);
    }

    /* renamed from: v */
    public static final Unit m137657v(Modifier modifier, String str, String str2, String str3, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137654s(modifier, str, str2, str3, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
