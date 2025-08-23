package k02;

import androidx.compose.foundation.ScrollState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryItemsGroup;
import jo.DiscoveryStandardLink;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p02.DiscoveryModuleProperties;
import p396l2.C42769r;
import sy.EgdsExpandoCardFragment;
import vq1.C78219b;
import vq1.C78233p;
import vq1.ComposableSize;
import vq1.ScreenBorderRatio;
import zz1.DiscoveryCardsProperties;

/* compiled from: DiscoveryItemsGroup.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u007f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u000e\u0010 \u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "singleItemsGroupIdentifier", "Lzz1/w;", "cardsProperties", "Landroidx/compose/ui/Modifier;", "modifier", "", "tripId", "Lp02/c;", "moduleProperties", "Ljo/y5;", "itemsGroupData", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Lsy/r2;", "dataExpando", "componentName", "Landroidx/compose/foundation/ScrollState;", "scrollState", "tabIndex", "m", "(ILzz1/w;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lp02/c;Ljo/y5;Lkotlin/jvm/functions/Function1;Lsy/r2;Ljava/lang/String;Landroidx/compose/foundation/ScrollState;Ljava/lang/Integer;Landroidx/compose/runtime/a;III)V", "", "hasExpando", "o", "(ILzz1/w;Landroidx/compose/ui/Modifier;Lp02/c;Ljava/lang/String;Ljo/y5;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Landroidx/compose/foundation/ScrollState;Ljava/lang/Integer;Landroidx/compose/runtime/a;III)V", "Ljo/o8;", "link", "j", "(Ljo/o8;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k02.j */
/* loaded from: classes19.dex */
public final class C38579j {

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k02.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f149195d;

        /* renamed from: e */
        public final /* synthetic */ int f149196e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryCardsProperties f149197f;

        /* renamed from: g */
        public final /* synthetic */ DiscoveryModuleProperties f149198g;

        /* renamed from: h */
        public final /* synthetic */ String f149199h;

        /* renamed from: i */
        public final /* synthetic */ DiscoveryItemsGroup f149200i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f149201j;

        /* renamed from: k */
        public final /* synthetic */ String f149202k;

        /* renamed from: l */
        public final /* synthetic */ ScrollState f149203l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, int i14, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, String str, DiscoveryItemsGroup discoveryItemsGroup, Function1<? super AbstractC7318s, Unit> function1, String str2, ScrollState scrollState) {
            this.f149195d = modifier;
            this.f149196e = i14;
            this.f149197f = discoveryCardsProperties;
            this.f149198g = discoveryModuleProperties;
            this.f149199h = str;
            this.f149200i = discoveryItemsGroup;
            this.f149201j = function1;
            this.f149202k = str2;
            this.f149203l = scrollState;
        }

        /* renamed from: a */
        public final void m115427a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1165583817, i14, -1, "com.eg.shareduicomponents.discovery.itemsgroup.DiscoveryItemsGroup.<anonymous>.<anonymous> (DiscoveryItemsGroup.kt:73)");
            }
            C38579j.m115415o(this.f149196e, this.f149197f, C3519q2.m15206a(this.f149195d, "Discovery Expando content"), this.f149198g, this.f149199h, this.f149200i, this.f149201j, true, this.f149202k, this.f149203l, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | 12582912, 0, 1024);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115427a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115410j(@org.jetbrains.annotations.NotNull final jo.DiscoveryStandardLink r24, final int r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k02.C38579j.m115410j(jo.o8, int, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m115411k(Function1 function1, DiscoveryStandardLink discoveryStandardLink) {
        function1.invoke(new AbstractC7318s.m(discoveryStandardLink.getAction()));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m115412l(DiscoveryStandardLink discoveryStandardLink, int i14, Function1 function1, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m115410j(discoveryStandardLink, i14, function1, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115413m(final int r21, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r22, androidx.compose.p019ui.Modifier r23, java.lang.String r24, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r25, @org.jetbrains.annotations.NotNull final jo.DiscoveryItemsGroup r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r27, sy.EgdsExpandoCardFragment r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, androidx.compose.foundation.ScrollState r30, java.lang.Integer r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k02.C38579j.m115413m(int, zz1.w, androidx.compose.ui.Modifier, java.lang.String, p02.c, jo.y5, kotlin.jvm.functions.Function1, sy.r2, java.lang.String, androidx.compose.foundation.ScrollState, java.lang.Integer, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m115414n(int i14, DiscoveryCardsProperties discoveryCardsProperties, Modifier modifier, String str, DiscoveryModuleProperties discoveryModuleProperties, DiscoveryItemsGroup discoveryItemsGroup, Function1 function1, EgdsExpandoCardFragment egdsExpandoCardFragment, String str2, ScrollState scrollState, Integer num, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m115413m(i14, discoveryCardsProperties, modifier, str, discoveryModuleProperties, discoveryItemsGroup, function1, egdsExpandoCardFragment, str2, scrollState, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115415o(final int r31, final zz1.DiscoveryCardsProperties r32, androidx.compose.p019ui.Modifier r33, final p02.DiscoveryModuleProperties r34, java.lang.String r35, final jo.DiscoveryItemsGroup r36, final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r37, boolean r38, final java.lang.String r39, final androidx.compose.foundation.ScrollState r40, java.lang.Integer r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k02.C38579j.m115415o(int, zz1.w, androidx.compose.ui.Modifier, p02.c, java.lang.String, jo.y5, kotlin.jvm.functions.Function1, boolean, java.lang.String, androidx.compose.foundation.ScrollState, java.lang.Integer, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: p */
    public static final Modifier m115416p(String str, final Function1 function1, final DiscoveryClientSideAnalytics discoveryClientSideAnalytics, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78219b.m245650d(conditional, str, null, 0.0f, false, 0L, new Function0() { // from class: k02.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C38579j.m115417q(function1, discoveryClientSideAnalytics);
            }
        }, 30, null);
    }

    /* renamed from: q */
    public static final Unit m115417q(Function1 function1, DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        function1.invoke(new AbstractC7318s.p(discoveryClientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Modifier m115418r(String str, DiscoveryModuleProperties discoveryModuleProperties, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, final Function1 function1, final DiscoveryClientSideAnalytics discoveryClientSideAnalytics, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78233p.m245735z(C78233p.m245708A(C3343t0.m14150a(conditional, new Function1() { // from class: k02.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38579j.m115419s(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
            }
        })), str, new ComposableSize(m115422v(interfaceC53449i1), m115424x(interfaceC53449i12)), false, false, discoveryModuleProperties.getShouldBeFullyVisibleForTracking(), discoveryModuleProperties.getScreenBorderRatio(), new Function0() { // from class: k02.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C38579j.m115420t(function1, discoveryClientSideAnalytics);
            }
        }, 12, null);
    }

    /* renamed from: s */
    public static final Unit m115419s(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m115423w(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m115425y(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m115420t(Function1 function1, DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        function1.invoke(new AbstractC7318s.p(discoveryClientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m115421u(int i14, DiscoveryCardsProperties discoveryCardsProperties, Modifier modifier, DiscoveryModuleProperties discoveryModuleProperties, String str, DiscoveryItemsGroup discoveryItemsGroup, Function1 function1, boolean z14, String str2, ScrollState scrollState, Integer num, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m115415o(i14, discoveryCardsProperties, modifier, discoveryModuleProperties, str, discoveryItemsGroup, function1, z14, str2, scrollState, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final int m115422v(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: w */
    public static final void m115423w(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: x */
    public static final int m115424x(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: y */
    public static final void m115425y(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }
}
