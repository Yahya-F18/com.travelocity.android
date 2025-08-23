package y82;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ResidencyDetailsInput;
import md0.hn0;
import md0.m53;
import md0.uq4;
import md0.vr0;
import p390ku.UpfunnelInsurtechLink;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p390ku.UpfunnelInsurtechSpannableText;
import qq1.C62915c0;
import qq1.C62919e0;
import qq1.C62942w;

/* compiled from: UpFunnelInsurtechSpannableText.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001as\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042(\u0010\r\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aU\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042(\u0010\r\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00060\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aw\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042(\u0010\r\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b#\u0010$\u001a%\u0010&\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020%2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b&\u0010'\u001a%\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001d\u0010-\u001a\u00020,2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b-\u0010.\u001a!\u00100\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020%H\u0002¢\u0006\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lku/hc;", "insurtechSpannableText", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "Lkotlin/Function1;", "", "", "onLinkClicked", "Lkotlin/Function3;", "Lmd0/l53;", "Lmd0/m53;", "", "Lku/cc$b;", "onResidencyChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "isRightCTAEnabled", PhoneLaunchActivity.TAG, "(Lku/hc;Landroidx/compose/foundation/layout/g$e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lku/hc$a;", "item", "l", "(Lku/hc$a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "", "Lge/n7$a;", "data", "o", "(Lku/hc;Ljava/util/List;Landroidx/compose/foundation/layout/g$e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/runtime/a;II)V", "Lge/x7;", "egdsStandardLink", "s", "(Lge/x7;Ljava/util/List;Z)V", "Lge/c9;", "egdsStylizedText", Defaults.ABLY_VERSION_PARAM, "(Lge/c9;Ljava/util/List;)V", "Lku/yb;", "t", "(Lku/yb;Ljava/util/List;)V", "Lge/p6;", "egdsplaintest", "k", "(Lge/p6;Ljava/util/List;)V", "Lge/n7;", "r", "(Ljava/util/List;)Lge/n7;", "Lge/y4;", "u", "(Lge/x7;Z)Lge/y4;", "j", "(Lku/yb;)Lge/y4;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.a3 */
/* loaded from: classes19.dex */
public final class C84985a3 {

    /* compiled from: UpFunnelInsurtechSpannableText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.a3$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UpfunnelInsurtechSpannableText f349960d;

        /* renamed from: e */
        public final /* synthetic */ List<EgdsSpannableText.Content> f349961e;

        /* renamed from: f */
        public final /* synthetic */ C2008g.e f349962f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f349963g;

        /* renamed from: h */
        public final /* synthetic */ Function3<ResidencyDetailsInput, m53, List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> f349964h;

        /* renamed from: i */
        public final /* synthetic */ boolean f349965i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, List<EgdsSpannableText.Content> list, C2008g.e eVar, Function1<? super String, Unit> function1, Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3, boolean z14) {
            this.f349960d = upfunnelInsurtechSpannableText;
            this.f349961e = list;
            this.f349962f = eVar;
            this.f349963g = function1;
            this.f349964h = function3;
            this.f349965i = z14;
        }

        /* renamed from: a */
        public final void m267280a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1936596946, i14, -1, "com.eg.shareduicomponents.insurtech.attach.UpFunnelInsurtechSpannableText.<anonymous>.<anonymous> (UpFunnelInsurtechSpannableText.kt:65)");
            }
            if (this.f349960d.m132098a().isEmpty() || this.f349960d.m132098a().size() != 2) {
                interfaceC3048a.mo12271u(296762022);
                Iterator<UpfunnelInsurtechSpannableText.Content> it = this.f349960d.m132098a().iterator();
                while (it.hasNext()) {
                    C84985a3.m267269l(it.next(), this.f349963g, this.f349964h, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(296434693);
                C84985a3.m267272o(this.f349960d, this.f349961e, this.f349962f, this.f349963g, this.f349964h, this.f349965i, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m267280a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267263f(@org.jetbrains.annotations.NotNull final p390ku.UpfunnelInsurtechSpannableText r18, androidx.compose.foundation.layout.C2008g.e r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super md0.ResidencyDetailsInput, ? super md0.m53, ? super java.util.List<p390ku.UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C84985a3.m267263f(ku.hc, androidx.compose.foundation.layout.g$e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m267264g(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, C2008g.e eVar, Function1 function1, Function3 function3, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267263f(upfunnelInsurtechSpannableText, eVar, function1, function3, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final EgdsInlineLink m267267j(UpfunnelInsurtechLink upfunnelInsurtechLink) {
        String linkName;
        String referrerId;
        UpfunnelInsurtechSetResidencyAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        UpfunnelInsurtechSetResidencyAction.Analytics analytics2;
        ClientSideAnalytics clientSideAnalytics2;
        String text = upfunnelInsurtechLink.getText();
        hn0 hn0Var = hn0.f192392h;
        UiLinkAction.Resource resource = new UiLinkAction.Resource("", new Uri("", "", null, null, null, null));
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
        if (upfunnelInsurtechSetResidencyAction == null || (analytics2 = upfunnelInsurtechSetResidencyAction.getAnalytics()) == null || (clientSideAnalytics2 = analytics2.getClientSideAnalytics()) == null || (linkName = clientSideAnalytics2.getLinkName()) == null) {
            linkName = "";
        }
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction2 = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
        if (upfunnelInsurtechSetResidencyAction2 == null || (analytics = upfunnelInsurtechSetResidencyAction2.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
            referrerId = "";
        }
        return new EgdsInlineLink(text, false, hn0Var, new EgdsInlineLink.LinkAction("", new UiLinkAction(null, resource, uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics(linkName, referrerId, vr0.f205000g)))));
    }

    /* renamed from: k */
    public static final void m267268k(EgdsPlainText egdsPlainText, List<EgdsSpannableText.Content> list) {
        list.add(new EgdsSpannableText.Content("", null, null, egdsPlainText, null, null, null, null, null));
    }

    /* renamed from: l */
    public static final void m267269l(final UpfunnelInsurtechSpannableText.Content content, final Function1<? super String, Unit> function1, Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function32;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1650407612);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function32 = function3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1650407612, i15, -1, "com.eg.shareduicomponents.insurtech.attach.setResidentsSpannableText (UpFunnelInsurtechSpannableText.kt:95)");
            }
            EgdsStylizedText egdsStylizedText = content.getEgdsStylizedText();
            interfaceC3048aMo12172C.mo12271u(1633425619);
            if (egdsStylizedText != null) {
                C62919e0.m195855b(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 0, 28);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsPlainText egdsPlainText = content.getEgdsPlainText();
            interfaceC3048aMo12172C.mo12271u(1633431740);
            if (egdsPlainText != null) {
                C62942w.m195928b(egdsPlainText, C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), "upFunnelPlainText"), 0, 0, null, interfaceC3048aMo12172C, 0, 28);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            final EgdsStandardLink egdsStandardLink = content.getEgdsStandardLink();
            interfaceC3048aMo12172C.mo12271u(1633439422);
            if (egdsStandardLink != null) {
                interfaceC3048aMo12172C.mo12271u(-2115156879);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | ((i15 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: y82.y2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84985a3.m267270m(egdsStandardLink, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O, C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), "upFunnelStandardLink"), 0.0f, null, interfaceC3048aMo12172C, 0, 24);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            UpfunnelInsurtechLink upfunnelInsurtechLink = content.getUpfunnelInsurtechLink();
            if (upfunnelInsurtechLink == null) {
                function32 = function3;
            } else {
                function32 = function3;
                C85071u2.m267522g(upfunnelInsurtechLink, function32, C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), "upFunnelInsurtechResidancy"), interfaceC3048aMo12172C, (i15 >> 3) & 112, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.z2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84985a3.m267271n(content, function1, function32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m267270m(EgdsStandardLink egdsStandardLink, Function1 function1) {
        HttpURI httpURI = egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        String value = httpURI != null ? httpURI.getValue() : null;
        if (value != null) {
            function1.invoke(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m267271n(UpfunnelInsurtechSpannableText.Content content, Function1 function1, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267269l(content, function1, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fd  */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, md0.l53] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267272o(final p390ku.UpfunnelInsurtechSpannableText r18, final java.util.List<ge.EgdsSpannableText.Content> r19, androidx.compose.foundation.layout.C2008g.e r20, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, final kotlin.jvm.functions.Function3<? super md0.ResidencyDetailsInput, ? super md0.m53, ? super java.util.List<p390ku.UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, kotlin.Unit> r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C84985a3.m267272o(ku.hc, java.util.List, androidx.compose.foundation.layout.g$e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public static final Unit m267273p(Ref.ObjectRef objectRef, Function1 function1, Function3 function3, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, AbstractC9070a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9070a.a) {
            AbstractC9070a.a aVar = (AbstractC9070a.a) action;
            if (aVar.getLink().getResource().getUri().getHttpURI() != null) {
                HttpURI httpURI = aVar.getLink().getResource().getUri().getHttpURI();
                String value = httpURI != null ? httpURI.getValue() : null;
                if (value != null) {
                    function1.invoke(value);
                }
            } else {
                ResidencyDetailsInput residencyDetailsInput = (ResidencyDetailsInput) objectRef.f160328d;
                if (residencyDetailsInput != null) {
                    function3.invoke(residencyDetailsInput, objectRef2.f160328d, objectRef3.f160328d);
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m267274q(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, List list, C2008g.e eVar, Function1 function1, Function3 function3, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267272o(upfunnelInsurtechSpannableText, list, eVar, function1, function3, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final EgdsSpannableText m267275r(List<EgdsSpannableText.Content> list) {
        return new EgdsSpannableText(list, C41063f.m123527n(), "");
    }

    /* renamed from: s */
    public static final void m267276s(EgdsStandardLink egdsStandardLink, List<EgdsSpannableText.Content> list, boolean z14) {
        list.add(new EgdsSpannableText.Content("", null, null, null, null, null, null, m267278u(egdsStandardLink, z14), null));
    }

    /* renamed from: t */
    public static final void m267277t(UpfunnelInsurtechLink upfunnelInsurtechLink, List<EgdsSpannableText.Content> list) {
        list.add(new EgdsSpannableText.Content("", null, null, null, null, null, null, m267267j(upfunnelInsurtechLink), null));
    }

    /* renamed from: u */
    public static final EgdsInlineLink m267278u(EgdsStandardLink egdsStandardLink, boolean z14) {
        String relativePath;
        String value;
        HttpURI httpURI = egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        if (httpURI != null) {
            value = httpURI.getValue();
            relativePath = httpURI.getRelativePath();
        } else {
            relativePath = "";
            value = relativePath;
        }
        return new EgdsInlineLink(egdsStandardLink.getText(), false, z14 ? egdsStandardLink.getLinkTextSize() : hn0.f192392h, new EgdsInlineLink.LinkAction("", new UiLinkAction(null, new UiLinkAction.Resource("", new Uri("", "", new HttpURI(value, relativePath), null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics(egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics().getLinkName(), egdsStandardLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics().getReferrerId(), vr0.f205000g)))));
    }

    /* renamed from: v */
    public static final void m267279v(EgdsStylizedText egdsStylizedText, List<EgdsSpannableText.Content> list) {
        list.add(new EgdsSpannableText.Content("", null, null, null, null, egdsStylizedText, null, null, null));
    }
}
