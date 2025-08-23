package vz1;

import android.content.res.Configuration;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.text.C2574m;
import androidx.compose.foundation.text.C2578n;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import ma3.EnumC46542e;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p189du.IncentivesMediaLinkFragment;
import p396l2.C42759h;
import p396l2.C42760i;
import p396l2.C42762k;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.C81442y;
import p724x1.Placeholder;
import p724x1.UrlAnnotation;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import vz1.C78629p;

/* compiled from: DiscoveryGraphicActionLink.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u000428\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a=\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldu/d2;", "mediaLink", "Lmd0/u40;", "contextInput", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "Lke/l;", "clientSideAnalytics", "", "onClick", "l", "(Landroidx/compose/ui/Modifier;Ldu/d2;Lmd0/u40;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "imageURL", "Lkotlin/Function0;", "y", "(Landroidx/compose/ui/Modifier;Ldu/d2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "s", "deeplinkURL", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ldu/d2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ll2/k;", "B", "(Landroidx/compose/runtime/a;I)J", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vz1.p */
/* loaded from: classes19.dex */
public final class C78629p {

    /* compiled from: DiscoveryGraphicActionLink.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vz1.p$a */
    public static final class a implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IncentivesMediaLinkFragment f322194d;

        /* renamed from: e */
        public final /* synthetic */ String f322195e;

        public a(IncentivesMediaLinkFragment incentivesMediaLinkFragment, String str) {
            this.f322194d = incentivesMediaLinkFragment;
            this.f322195e = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m246936h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m246937g(String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1688796017, i14, -1, "com.eg.shareduicomponents.discovery.actionlink.GraphicActionWithAccessibilityAsLink.<anonymous> (DiscoveryGraphicActionLink.kt:142)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1191127818);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vz1.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78629p.a.m246936h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78629p.m246933y(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), this.f322194d, this.f322195e, null, interfaceC3048a, 3072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m246937g(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final long m246908B(InterfaceC3048a interfaceC3048a, int i14) {
        long jM134774b;
        interfaceC3048a.mo12271u(49958278);
        if (C3049b.m12463J()) {
            C3049b.m12472S(49958278, i14, -1, "com.eg.shareduicomponents.discovery.actionlink.getSize (DiscoveryGraphicActionLink.kt:164)");
        }
        if (C45420c.m143231d(C42759h.m134760k(C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b)), C42759h.m134760k(EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp)))) {
            jM134774b = C42760i.m134774b(C42759h.m134762p(98), C42759h.m134762p(56));
        } else {
            jM134774b = C42760i.m134774b(C42759h.m134762p(122), C42759h.m134762p(70));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM134774b;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246920l(androidx.compose.p019ui.Modifier r11, @org.jetbrains.annotations.NotNull final p189du.IncentivesMediaLinkFragment r12, md0.ContextInput r13, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r14, androidx.compose.runtime.InterfaceC3048a r15, final int r16, final int r17) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vz1.C78629p.m246920l(androidx.compose.ui.Modifier, du.d2, md0.u40, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m246921m(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, ContextInput contextInput, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246920l(modifier, incentivesMediaLinkFragment, contextInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m246922n(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, ContextInput contextInput, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246920l(modifier, incentivesMediaLinkFragment, contextInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m246923o(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, ContextInput contextInput, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246920l(modifier, incentivesMediaLinkFragment, contextInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m246924p(Function2 function2, String str, Image image) {
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics = image.getThumbnailClickAnalytics();
        function2.invoke(str, thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m246925q(Function2 function2, String str, Image image) {
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics = image.getThumbnailClickAnalytics();
        function2.invoke(str, thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m246926r(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, ContextInput contextInput, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246920l(modifier, incentivesMediaLinkFragment, contextInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m246927s(final Modifier modifier, final IncentivesMediaLinkFragment incentivesMediaLinkFragment, String str, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final IncentivesMediaLinkFragment incentivesMediaLinkFragment2;
        final String str2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1894472272);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(incentivesMediaLinkFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            str2 = str;
            incentivesMediaLinkFragment2 = incentivesMediaLinkFragment;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1894472272, i15, -1, "com.eg.shareduicomponents.discovery.actionlink.GraphicActionWithAccessibilityAsButton (DiscoveryGraphicActionLink.kt:98)");
            }
            interfaceC3048aMo12172C.mo12271u(-1719774425);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(incentivesMediaLinkFragment);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vz1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78629p.m246928t(incentivesMediaLinkFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m246933y(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), incentivesMediaLinkFragment, str, function0, interfaceC3048aMo12172C, i15 & 8176);
            incentivesMediaLinkFragment2 = incentivesMediaLinkFragment;
            str2 = str;
            function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vz1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78629p.m246929u(modifier, incentivesMediaLinkFragment2, str2, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m246928t(IncentivesMediaLinkFragment incentivesMediaLinkFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = incentivesMediaLinkFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m246929u(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246927s(modifier, incentivesMediaLinkFragment, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m246930v(final Modifier modifier, final String str, final IncentivesMediaLinkFragment incentivesMediaLinkFragment, final String str2, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2054189969);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(incentivesMediaLinkFragment) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2054189969, i15, -1, "com.eg.shareduicomponents.discovery.actionlink.GraphicActionWithAccessibilityAsLink (DiscoveryGraphicActionLink.kt:119)");
            }
            C81400d.a aVar = new C81400d.a(0, 1, null);
            int iM257457p = aVar.m257457p(new UrlAnnotation(str));
            try {
                String accessibility = incentivesMediaLinkFragment.getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                C2578n.m9869a(aVar, "imageId", accessibility);
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257457p);
                C81400d c81400dM257458q = aVar.m257458q();
                interfaceC3048aMo12172C.mo12271u(-1416001557);
                long jMo6754B = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6754B(C42762k.m134793j(m246908B(interfaceC3048aMo12172C, 0)));
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1415999284);
                long jMo6754B2 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6754B(C42762k.m134792i(m246908B(interfaceC3048aMo12172C, 0)));
                interfaceC3048aMo12172C.mo12262r();
                Map mapM123584f = C41076s.m123584f(TuplesKt.m122991a("imageId", new C2574m(new Placeholder(jMo6754B, jMo6754B2, C81442y.INSTANCE.m257862c(), null), C76975c.m241308e(-1688796017, true, new a(incentivesMediaLinkFragment, str2), interfaceC3048aMo12172C, 54))));
                interfaceC3048aMo12172C.mo12271u(-1415974600);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: vz1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C78629p.m246931w((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10604c(c81400dM257458q, C2258n.m8471d(C77028m.m241497e(modifier, true, (Function1) objMo12199O), false, null, null, function0, 7, null), 0L, 0L, null, null, null, 0L, null, null, jMo6754B2, 0, false, 0, 0, mapM123584f, null, null, interfaceC3048a2, 0, 0, 228348);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            } catch (Throwable th4) {
                aVar.m257453l(iM257457p);
                throw th4;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vz1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78629p.m246932x(modifier, str, incentivesMediaLinkFragment, str2, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m246931w(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m246932x(Modifier modifier, String str, IncentivesMediaLinkFragment incentivesMediaLinkFragment, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246930v(modifier, str, incentivesMediaLinkFragment, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m246933y(final Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        IncentivesMediaLinkFragment incentivesMediaLinkFragment2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1950895809);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            incentivesMediaLinkFragment2 = incentivesMediaLinkFragment;
            i15 |= interfaceC3048aMo12172C.mo12203Q(incentivesMediaLinkFragment2) ? 32 : 16;
        } else {
            incentivesMediaLinkFragment2 = incentivesMediaLinkFragment;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1950895809, i15, -1, "com.eg.shareduicomponents.discovery.actionlink.Image (DiscoveryGraphicActionLink.kt:77)");
            }
            Modifier modifierM7588w = C2043r1.m7588w(modifier, m246908B(interfaceC3048aMo12172C, 0));
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            String accessibility = incentivesMediaLinkFragment2.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 12, null), modifierM7588w, accessibility, fillMaxWidth, EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, function0, null, null, null, interfaceC3048a2, ((i15 << 18) & 1879048192) | 1597440, 0, 7584);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final IncentivesMediaLinkFragment incentivesMediaLinkFragment3 = incentivesMediaLinkFragment2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vz1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78629p.m246934z(modifier, incentivesMediaLinkFragment3, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m246934z(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246933y(modifier, incentivesMediaLinkFragment, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
