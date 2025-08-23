package s62;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18515R;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.GeoLocationQuery;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import v62.EnumC77319b;
import v62.LoyaltyOneKeyCashConfig;

/* compiled from: RecognitionCard.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001aÅ\u0001\u0010\u001b\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwm/n$c;", "geoLocationQueryResult", "", "title", "Lmd3/c;", "textTheme", "Landroidx/compose/ui/Modifier;", "modifier", "signInTitle", "Landroidx/compose/foundation/layout/f1;", "titlePaddingValues", "locationPaddingValues", "Lv62/a;", "loyaltyOneKeyCashConfig", "Lv62/b;", "enabledFeature", "", "isFnFVersion", "", "logo", "logoContentDescription", "Lkotlin/Function0;", "", "onClick", "onSignInClick", "enableFocusedSearchEntryFeatures", "onEnableLocationClickCallBack", "i", "(Lwm/n$c;Ljava/lang/String;Lmd3/c;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Lv62/a;Lv62/b;ZLjava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "openGeoLocationSheet", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s62.r */
/* loaded from: classes19.dex */
public final class C67988r {

    /* compiled from: RecognitionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s62.r$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f271898d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f271899e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f271900f;

        public a(String str, InterfaceC2006f1 interfaceC2006f1, Function0<Unit> function0) {
            this.f271898d = str;
            this.f271899e = interfaceC2006f1;
            this.f271900f = function0;
        }

        /* renamed from: a */
        public final void m213409a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1348877849, i14, -1, "com.eg.shareduicomponents.globalnav.RecognitionCard.<anonymous>.<anonymous> (RecognitionCard.kt:237)");
            }
            C18409b0.m45711a(new AbstractC72106j.d(this.f271898d, EnumC72105i.f289077h, false, false, C18515R.drawable.icon__arrow_forward, null, 44, null), C3519q2.m15206a(C1998d1.m7347j(Modifier.INSTANCE, this.f271899e), "SignIn"), this.f271900f, false, interfaceC3048a, AbstractC72106j.d.f289106l, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m213409a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecognitionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s62.r$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f271901a;

        static {
            int[] iArr = new int[EnumC77319b.values().length];
            try {
                iArr[EnumC77319b.f314166e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC77319b.f314165d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC77319b.f314167f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f271901a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0a70  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0aa4  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0ac8  */
    /* JADX WARN: Removed duplicated region for block: B:430:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m213398i(final p709wm.GeoLocationQuery.Data r40, final java.lang.String r41, @org.jetbrains.annotations.NotNull final md3.EnumC52075c r42, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r43, java.lang.String r44, androidx.compose.foundation.layout.InterfaceC2006f1 r45, androidx.compose.foundation.layout.InterfaceC2006f1 r46, v62.LoyaltyOneKeyCashConfig r47, v62.EnumC77319b r48, boolean r49, java.lang.Integer r50, java.lang.String r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r52, kotlin.jvm.functions.Function0<kotlin.Unit> r53, boolean r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 2792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.C67988r.m213398i(wm.n$c, java.lang.String, md3.c, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, v62.a, v62.b, boolean, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m213399j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m213400k(GeoLocationQuery.Data data, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        GeoLocationQuery.ClickAnalytics clickAnalytics;
        GeoLocationQuery.GeoLocation geoLocation = data.getGeoLocation();
        if (geoLocation != null && geoLocation.getIsClickEnabled()) {
            GeoLocationQuery.GeoLocation geoLocation2 = data.getGeoLocation();
            C68042r.m213549l(interfaceC74590v, (geoLocation2 == null || (clickAnalytics = geoLocation2.getClickAnalytics()) == null) ? null : clickAnalytics.getClientSideAnalytics());
            m213408s(interfaceC53449i1, !m213407r(interfaceC53449i1));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m213401l(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m213402m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m213403n(LoyaltyOneKeyCashConfig loyaltyOneKeyCashConfig, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if ((loyaltyOneKeyCashConfig != null ? loyaltyOneKeyCashConfig.getEgdsStandardBadge() : null) == null) {
            C77035t.m241675z(semantics);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m213404o(LoyaltyOneKeyCashConfig loyaltyOneKeyCashConfig) {
        Function2<String, ClientSideAnalytics, Unit> function2M242625c;
        if (loyaltyOneKeyCashConfig != null && (function2M242625c = loyaltyOneKeyCashConfig.m242625c()) != null) {
            function2M242625c.invoke(loyaltyOneKeyCashConfig.getLoyaltyUrl(), loyaltyOneKeyCashConfig.getLoyalItemClickedAnalytic());
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m213405p(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m213408s(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m213406q(GeoLocationQuery.Data data, String str, EnumC52075c enumC52075c, Modifier modifier, String str2, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, LoyaltyOneKeyCashConfig loyaltyOneKeyCashConfig, EnumC77319b enumC77319b, boolean z14, Integer num, String str3, Function0 function0, Function0 function02, boolean z15, Function0 function03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m213398i(data, str, enumC52075c, modifier, str2, interfaceC2006f1, interfaceC2006f12, loyaltyOneKeyCashConfig, enumC77319b, z14, num, str3, function0, function02, z15, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final boolean m213407r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m213408s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
