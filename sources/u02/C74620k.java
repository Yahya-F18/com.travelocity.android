package u02;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.GuestRatingBadgeConfig;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryRatingSummary;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import u02.C74620k;
import vb3.EnumC77608b;

/* compiled from: DiscoveryRatingSummaryBadge.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljo/r7;", "data", "", "singleCardIdentifier", "Landroidx/compose/ui/Modifier;", "modifier", "Lc02/u;", "guestRatingBadgeConfig", "Lmd3/c;", "theme", "", "shouldFocusIndividualComponents", "", "m", "(Ljo/r7;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lc02/u;Lmd3/c;ZLandroidx/compose/runtime/a;II)V", "p", "(Ljo/r7;Ljava/lang/String;Lc02/u;ZLmd3/c;Landroidx/compose/runtime/a;I)V", "Lvb3/b;", "badgeSize", "g", "(Ljo/r7;Landroidx/compose/ui/Modifier;Lvb3/b;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd3/a;", "egdsTextStyle", "i", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/a;Landroidx/compose/runtime/a;II)V", "k", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/c;Landroidx/compose/runtime/a;II)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u02.k */
/* loaded from: classes19.dex */
public final class C74620k {

    /* compiled from: DiscoveryRatingSummaryBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u02.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryRatingSummary f301722d;

        /* renamed from: e */
        public final /* synthetic */ GuestRatingBadgeConfig f301723e;

        /* renamed from: f */
        public final /* synthetic */ boolean f301724f;

        /* renamed from: g */
        public final /* synthetic */ String f301725g;

        /* renamed from: h */
        public final /* synthetic */ EnumC52075c f301726h;

        public a(DiscoveryRatingSummary discoveryRatingSummary, GuestRatingBadgeConfig guestRatingBadgeConfig, boolean z14, String str, EnumC52075c enumC52075c) {
            this.f301722d = discoveryRatingSummary;
            this.f301723e = guestRatingBadgeConfig;
            this.f301724f = z14;
            this.f301725g = str;
            this.f301726h = enumC52075c;
        }

        /* renamed from: h */
        public static final Unit m234723h(DiscoveryRatingSummary.OnEGDSPlainText onEGDSPlainText, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, onEGDSPlainText.getText());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m234724g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2136402071, i14, -1, "com.eg.shareduicomponents.discovery.rating.ShowBadgeContent.<anonymous> (DiscoveryRatingSummaryBadge.kt:86)");
            }
            interfaceC3048a.mo12271u(1279258795);
            String secondary = this.f301722d.getSecondary();
            if (secondary != null && !StringsKt.m130339n0(secondary)) {
                C74620k.m234711i(String.valueOf(this.f301722d.getSecondary()), C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, this.f301724f, null, 2, null), "rating badge secondary text " + this.f301725g), this.f301723e.getBadgeSecondaryTextStyle(), interfaceC3048a, AbstractC52073a.f208120e << 6, 0);
            }
            interfaceC3048a.mo12262r();
            List<DiscoveryRatingSummary.SupportingMessage> listM112335e = this.f301722d.m112335e();
            String str = this.f301725g;
            boolean z14 = this.f301724f;
            EnumC52075c enumC52075c = this.f301726h;
            Iterator<T> it = listM112335e.iterator();
            while (it.hasNext()) {
                final DiscoveryRatingSummary.OnEGDSPlainText onEGDSPlainText = ((DiscoveryRatingSummary.SupportingMessage) it.next()).getOnEGDSPlainText();
                interfaceC3048a.mo12271u(1279277067);
                if (onEGDSPlainText != null && !StringsKt.m130339n0(onEGDSPlainText.getText())) {
                    String text = onEGDSPlainText.getText();
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "rating badge supporting message " + str);
                    interfaceC3048a.mo12271u(-2107612431);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(onEGDSPlainText);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: u02.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C74620k.a.m234723h(onEGDSPlainText, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C74620k.m234713k(text, FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), z14, null, 2, null), enumC52075c, interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m234724g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234709g(jo.DiscoveryRatingSummary r20, androidx.compose.p019ui.Modifier r21, vb3.EnumC77608b r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            r4 = r24
            r0 = 1661156218(0x63033b7a, float:2.4208092E21)
            r1 = r23
            androidx.compose.runtime.a r8 = r1.mo12172C(r0)
            r1 = r25 & 1
            if (r1 == 0) goto L15
            r1 = r4 | 6
            r2 = r1
            r1 = r20
            goto L29
        L15:
            r1 = r4 & 6
            if (r1 != 0) goto L26
            r1 = r20
            boolean r2 = r8.mo12203Q(r1)
            if (r2 == 0) goto L23
            r2 = 4
            goto L24
        L23:
            r2 = 2
        L24:
            r2 = r2 | r4
            goto L29
        L26:
            r1 = r20
            r2 = r4
        L29:
            r3 = r25 & 2
            if (r3 == 0) goto L32
            r2 = r2 | 48
        L2f:
            r5 = r21
            goto L44
        L32:
            r5 = r4 & 48
            if (r5 != 0) goto L2f
            r5 = r21
            boolean r6 = r8.mo12268t(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r2 = r2 | r6
        L44:
            r6 = r25 & 4
            if (r6 == 0) goto L4d
            r2 = r2 | 384(0x180, float:5.38E-43)
            r11 = r22
            goto L5f
        L4d:
            r6 = r4 & 384(0x180, float:5.38E-43)
            r11 = r22
            if (r6 != 0) goto L5f
            boolean r6 = r8.mo12268t(r11)
            if (r6 == 0) goto L5c
            r6 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r6 = 128(0x80, float:1.794E-43)
        L5e:
            r2 = r2 | r6
        L5f:
            r6 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L71
            boolean r6 = r8.mo12229d()
            if (r6 != 0) goto L6c
            goto L71
        L6c:
            r8.mo12256p()
        L6f:
            r2 = r5
            goto Lb6
        L71:
            if (r3 == 0) goto L76
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r5 = r3
        L76:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L82
            r3 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.discovery.rating.DiscoveryRatingBadge (DiscoveryRatingSummaryBadge.kt:127)"
            androidx.compose.runtime.C3049b.m12472S(r0, r2, r3, r6)
        L82:
            java.lang.String r0 = r1.getAccessibilityLabel()
            if (r0 != 0) goto L8a
            java.lang.String r0 = ""
        L8a:
            r13 = r0
            java.lang.String r15 = r1.getPrimary()
            java.lang.String r16 = r1.getTheme()
            java.lang.String r17 = r11.name()
            ge.r7 r12 = new ge.r7
            r18 = 0
            r19 = 0
            java.lang.String r14 = ""
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            int r0 = r2 >> 3
            r9 = r0 & 14
            r10 = 4
            r7 = 0
            r6 = r12
            iq1.C35325f.m105605c(r5, r6, r7, r8, r9, r10)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L6f
            androidx.compose.runtime.C3049b.m12471R()
            goto L6f
        Lb6:
            n0.i2 r6 = r8.mo12181F()
            if (r6 == 0) goto Lc7
            u02.i r0 = new u02.i
            r5 = r25
            r3 = r11
            r0.<init>()
            r6.mo12535a(r0)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u02.C74620k.m234709g(jo.r7, androidx.compose.ui.Modifier, vb3.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m234710h(DiscoveryRatingSummary discoveryRatingSummary, Modifier modifier, EnumC77608b enumC77608b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234709g(discoveryRatingSummary, modifier, enumC77608b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m234711i(String str, Modifier modifier, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str2;
        final AbstractC52073a abstractC52073a2;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-116918085);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52073a2 = abstractC52073a;
            modifier2 = modifier;
            str2 = str;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-116918085, i16, -1, "com.eg.shareduicomponents.discovery.rating.DiscoveryRatingBadgeSecondaryText (DiscoveryRatingSummaryBadge.kt:148)");
            }
            C18465v0.m46468a(str, abstractC52073a, modifier3, 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52073a.f208120e << 3) | ((i16 >> 3) & 112) | ((i16 << 3) & 896), 56);
            str2 = str;
            abstractC52073a2 = abstractC52073a;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u02.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74620k.m234712j(str2, modifier2, abstractC52073a2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m234712j(String str, Modifier modifier, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234711i(str, modifier, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234713k(final java.lang.String r19, androidx.compose.p019ui.Modifier r20, final md3.EnumC52075c r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u02.C74620k.m234713k(java.lang.String, androidx.compose.ui.Modifier, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m234714l(String str, Modifier modifier, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234713k(str, modifier, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234715m(@org.jetbrains.annotations.NotNull final jo.DiscoveryRatingSummary r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, androidx.compose.p019ui.Modifier r24, c02.GuestRatingBadgeConfig r25, md3.EnumC52075c r26, boolean r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u02.C74620k.m234715m(jo.r7, java.lang.String, androidx.compose.ui.Modifier, c02.u, md3.c, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m234716n(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m234717o(DiscoveryRatingSummary discoveryRatingSummary, String str, Modifier modifier, GuestRatingBadgeConfig guestRatingBadgeConfig, EnumC52075c enumC52075c, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234715m(discoveryRatingSummary, str, modifier, guestRatingBadgeConfig, enumC52075c, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m234718p(final DiscoveryRatingSummary discoveryRatingSummary, final String str, final GuestRatingBadgeConfig guestRatingBadgeConfig, final boolean z14, final EnumC52075c enumC52075c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC52075c enumC52075c2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1999139513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(discoveryRatingSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(guestRatingBadgeConfig) : interfaceC3048aMo12172C.mo12203Q(guestRatingBadgeConfig) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            enumC52075c2 = enumC52075c;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            enumC52075c2 = enumC52075c;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1999139513, i15, -1, "com.eg.shareduicomponents.discovery.rating.ShowBadgeContent (DiscoveryRatingSummaryBadge.kt:84)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(2136402071, true, new a(discoveryRatingSummary, guestRatingBadgeConfig, z14, str, enumC52075c2), interfaceC3048aMo12172C, 54);
            if (guestRatingBadgeConfig.getShouldGuestRatingBadgeInline()) {
                interfaceC3048aMo12172C.mo12271u(-119079714);
                interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-119041770);
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u02.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74620k.m234719q(discoveryRatingSummary, str, guestRatingBadgeConfig, z14, enumC52075c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m234719q(DiscoveryRatingSummary discoveryRatingSummary, String str, GuestRatingBadgeConfig guestRatingBadgeConfig, boolean z14, EnumC52075c enumC52075c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234718p(discoveryRatingSummary, str, guestRatingBadgeConfig, z14, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
