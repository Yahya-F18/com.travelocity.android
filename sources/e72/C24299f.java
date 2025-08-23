package e72;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import p709wm.GeoLocationQuery;
import v62.EnumC77319b;
import v62.LoyaltyOneKeyCashConfig;

/* compiled from: GlobalNavHeaderWithFocusedSearchEntry.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aÏ\u0001\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a9\u0010\u001e\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "logo", "background", "Lwm/n$c;", "geoLocationQueryResult", "", "nameTitle", "logoContentDescription", "signInTitle", "Lkotlin/Function0;", "", "onTitleClick", "onSignInClick", "onEnableLocationClickCallBack", "Lmd3/c;", "textTheme", "Lv62/b;", "enabledFeature", "Lv62/a;", "loyaltyOneKeyCashConfig", "Landroidx/compose/foundation/layout/f1;", "logoPaddingValues", "titlePaddingValues", "", "enableFocusedSearchEntryFeatures", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Ljava/lang/Integer;Lwm/n$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lmd3/c;Lv62/b;Lv62/a;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;III)V", "contentDescription", "k", "(ILjava/lang/Integer;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;II)V", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e72.f */
/* loaded from: classes19.dex */
public final class C24299f {
    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m71712f(androidx.compose.p019ui.Modifier r39, java.lang.Integer r40, java.lang.Integer r41, p709wm.GeoLocationQuery.Data r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, md3.EnumC52075c r49, v62.EnumC77319b r50, v62.LoyaltyOneKeyCashConfig r51, androidx.compose.foundation.layout.InterfaceC2006f1 r52, androidx.compose.foundation.layout.InterfaceC2006f1 r53, boolean r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e72.C24299f.m71712f(androidx.compose.ui.Modifier, java.lang.Integer, java.lang.Integer, wm.n$c, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, md3.c, v62.b, v62.a, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m71713g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m71714h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m71715i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m71716j(Modifier modifier, Integer num, Integer num2, GeoLocationQuery.Data data, String str, String str2, String str3, Function0 function0, Function0 function02, Function0 function03, EnumC52075c enumC52075c, EnumC77319b enumC77319b, LoyaltyOneKeyCashConfig loyaltyOneKeyCashConfig, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, boolean z14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m71712f(modifier, num, num2, data, str, str2, str3, function0, function02, function03, enumC52075c, enumC77319b, loyaltyOneKeyCashConfig, interfaceC2006f1, interfaceC2006f12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m71717k(final int r20, final java.lang.Integer r21, java.lang.String r22, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e72.C24299f.m71717k(int, java.lang.Integer, java.lang.String, androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m71718l(int i14, Integer num, String str, InterfaceC2006f1 interfaceC2006f1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m71717k(i14, num, str, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
