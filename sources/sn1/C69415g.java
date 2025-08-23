package sn1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.checkout.common.MessageModuleTravelAdvisoryClickedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import iz2.InterfaceC35840b;
import java.util.List;
import jm1.C37256n;
import jm1.EnumC37216d;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.af2;
import md0.sf2;
import md0.xx1;
import p740xh.MessageModuleData;
import tn1.C73781d;
import tn1.EnumC73780c;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import un1.C76095c;
import uz2.AbstractC76863d;
import ym1.ErrorScreenIdentifiers;

/* compiled from: CheckoutMessaging.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0082\u0002\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u000f0\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lvh/a$b;", "result", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/af2;", "notificationLocation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "onPrimaryLinkClick", "onSecondaryLinkClick", "currentPage", "Ljm1/d;", "signalType", "Ll2/h;", "topMargin", "notificationInModuleModuleName", "notificationInModuleMessageName", "Lym1/a;", "screenIdentifiers", "navigateToError", "reasonUrn", "g", "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/String;Lmd0/xx1;Lmd0/af2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljm1/d;FLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lym1/a;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sn1.g */
/* loaded from: classes18.dex */
public final class C69415g {

    /* compiled from: CheckoutMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sn1.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f278206a;

        static {
            int[] iArr = new int[sf2.values().length];
            try {
                iArr[sf2.f200747g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sf2.f200757q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sf2.f200741H.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sf2.f200765y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sf2.f200761u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[sf2.f200739F.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f278206a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:336:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m216781g(androidx.compose.p019ui.Modifier r50, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p671vh.MessageModuleQuery.Data> r51, @org.jetbrains.annotations.NotNull final java.lang.String r52, @org.jetbrains.annotations.NotNull final md0.xx1 r53, md0.af2 r54, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r56, java.lang.String r57, jm1.EnumC37216d r58, float r59, java.lang.String r60, java.lang.String r61, kotlin.jvm.functions.Function1<? super ym1.ErrorScreenIdentifiers, kotlin.Unit> r62, ym1.ErrorScreenIdentifiers r63, java.lang.String r64, androidx.compose.runtime.InterfaceC3048a r65, final int r66, final int r67, final int r68) {
        /*
            Method dump skipped, instructions count: 2382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sn1.C69415g.m216781g(androidx.compose.ui.Modifier, uz2.d, java.lang.String, md0.xx1, md0.af2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, jm1.d, float, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, ym1.a, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m216782h(String str) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m216783i(xx1 xx1Var, MessageModuleData messageModuleData, String str, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC35840b it) {
        MessageModuleData.Link link;
        Intrinsics.checkNotNullParameter(it, "it");
        String strName = xx1Var.name();
        EnumC73780c enumC73780c = EnumC73780c.f298111e;
        List<MessageModuleData.Link> listM261902c = messageModuleData.m261902c();
        InterfaceC74590v.a.m234671e(interfaceC74590v, C73781d.m232621b(enumC73780c, str, (listM261902c == null || (link = (MessageModuleData.Link) CollectionsKt.firstOrNull(listM261902c)) == null) ? null : link.getText(), "covid 19 travel advisory", null, xx1Var, 16, null), strName, null, 4, null);
        C37256n.f143137a.m111428d(interfaceC74589u, new MessageModuleTravelAdvisoryClickedEvent(GrowthMobileProviderImpl.MESSAGE, C76095c.m238221b(null, false, null, null, 15, null), null, str, xx1Var, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m216784j(InterfaceC74589u interfaceC74589u, String str, String str2, xx1 xx1Var) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent(GrowthMobileProviderImpl.MESSAGE, str, null, str2, null, xx1Var, 20, null));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m216785k(Modifier modifier, AbstractC76863d abstractC76863d, String str, xx1 xx1Var, af2 af2Var, Function1 function1, Function1 function12, String str2, EnumC37216d enumC37216d, float f14, String str3, String str4, Function1 function13, ErrorScreenIdentifiers errorScreenIdentifiers, String str5, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m216781g(modifier, abstractC76863d, str, xx1Var, af2Var, function1, function12, str2, enumC37216d, f14, str3, str4, function13, errorScreenIdentifiers, str5, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m216786l(String str) {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m216787m(ErrorScreenIdentifiers it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
