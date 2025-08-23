package f32;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageAttributes;
import qc3.EnumC62199a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;

/* compiled from: EGDSGraphic.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Llq/fi;", "uiGraphicFragment", "", "e", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "uiGraphFragment", "k", "i", "g", "", "Ll2/h;", "m", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ll2/h;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f32.e */
/* loaded from: classes19.dex */
public final class C26330e {
    /* renamed from: e */
    public static final void m78254e(@NotNull final UIGraphicFragment uiGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(uiGraphicFragment, "uiGraphicFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(720489114);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(720489114, i15, -1, "com.eg.shareduicomponents.flights.common.graphic.EGDSGraphic (EGDSGraphic.kt:29)");
            }
            if (uiGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(78333617);
                m78256g(uiGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uiGraphicFragment.getOnIllustration() != null) {
                interfaceC3048aMo12172C.mo12271u(78443977);
                m78258i(uiGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uiGraphicFragment.getOnMark() != null) {
                interfaceC3048aMo12172C.mo12271u(78553841);
                m78260k(uiGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(78613609);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f32.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26330e.m78255f(uiGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m78255f(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78254e(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m78256g(final UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        Icon icon2;
        Icon icon3;
        Icon icon4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(753535446);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(753535446, i15, -1, "com.eg.shareduicomponents.flights.common.graphic.GraphicAsIcon (EGDSGraphic.kt:78)");
            }
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            wh1 theme = null;
            String token = (onIcon == null || (icon4 = onIcon.getIcon()) == null) ? null : icon4.getToken();
            interfaceC3048aMo12172C.mo12271u(-699140722);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "IconGraphic");
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                EnumC59867a enumC59867aM213507b = C68031g.m213507b((onIcon2 == null || (icon3 = onIcon2.getIcon()) == null) ? null : icon3.getSize());
                UIGraphicFragment.OnIcon onIcon3 = uIGraphicFragment.getOnIcon();
                String description = (onIcon3 == null || (icon2 = onIcon3.getIcon()) == null) ? null : icon2.getDescription();
                if (description == null) {
                    description = "";
                }
                String str = description;
                UIGraphicFragment.OnIcon onIcon4 = uIGraphicFragment.getOnIcon();
                if (onIcon4 != null && (icon = onIcon4.getIcon()) != null) {
                    theme = icon.getTheme();
                }
                C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, str, C68032h.m213511b(theme), interfaceC3048aMo12172C, 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f32.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26330e.m78257h(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m78257h(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78256g(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m78258i(@NotNull final UIGraphicFragment uiGraphFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(uiGraphFragment, "uiGraphFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1594012333);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiGraphFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1594012333, i15, -1, "com.eg.shareduicomponents.flights.common.graphic.GraphicAsIllustration (EGDSGraphic.kt:63)");
            }
            UIGraphicFragment.OnIllustration onIllustration = uiGraphFragment.getOnIllustration();
            if (onIllustration != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "IllustrationGraphic");
                String description = onIllustration.getDescription();
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(onIllustration.getLink(), false, null, false, 14, null);
                EnumC62199a enumC62199a = EnumC62199a.f247572i;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18399a0.m45665a(description, new EGDSImageAttributes(remote, new AbstractC62205g.SizeValue(c18518c.m48314a2(interfaceC3048aMo12172C, i16), c18518c.m48314a2(interfaceC3048aMo12172C, i16), null), enumC62199a, null, null, 0, 56, null), modifierM15206a, false, null, null, null, null, interfaceC3048aMo12172C, 384, 248);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: f32.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26330e.m78259j(uiGraphFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m78259j(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78258i(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m78260k(@org.jetbrains.annotations.NotNull final p415lq.UIGraphicFragment r7, androidx.compose.runtime.InterfaceC3048a r8, final int r9) {
        /*
            java.lang.String r0 = "uiGraphFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = -1743723478(0xffffffff9810e42a, float:-1.8726757E-24)
            androidx.compose.runtime.a r4 = r8.mo12172C(r0)
            r8 = r9 & 6
            r1 = 2
            if (r8 != 0) goto L1c
            boolean r8 = r4.mo12203Q(r7)
            if (r8 == 0) goto L19
            r8 = 4
            goto L1a
        L19:
            r8 = r1
        L1a:
            r8 = r8 | r9
            goto L1d
        L1c:
            r8 = r9
        L1d:
            r2 = r8 & 3
            if (r2 != r1) goto L2d
            boolean r1 = r4.mo12229d()
            if (r1 != 0) goto L28
            goto L2d
        L28:
            r4.mo12256p()
            goto La4
        L2d:
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L39
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.flights.common.graphic.GraphicAsMark (EGDSGraphic.kt:45)"
            androidx.compose.runtime.C3049b.m12472S(r0, r8, r1, r2)
        L39:
            lq.fi$c r8 = r7.getOnMark()
            r0 = 0
            if (r8 == 0) goto L45
            ke.n2 r8 = r8.getMark()
            goto L46
        L45:
            r8 = r0
        L46:
            if (r8 != 0) goto L49
            goto L9b
        L49:
            java.lang.String r1 = r8.getMarkSize()
            r2 = -586421156(0xffffffffdd0bec5c, float:-6.3015843E17)
            r4.mo12271u(r2)
            r2 = 0
            if (r1 != 0) goto L57
            goto L5b
        L57:
            l2.h r0 = m78262m(r1, r4, r2)
        L5b:
            r4.mo12262r()
            if (r0 == 0) goto L6c
            float r0 = r0.m134769v()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.p019ui.Modifier.INSTANCE
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.C2043r1.m7587v(r1, r0)
            if (r0 != 0) goto L6e
        L6c:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.p019ui.Modifier.INSTANCE
        L6e:
            java.lang.String r1 = r8.getToken()
            java.lang.String r3 = "mark__"
            r5 = 48
            java.lang.Integer r1 = qr1.C62963h.m195972m(r1, r3, r4, r5, r2)
            r2 = -586416289(0xffffffffdd0bff5f, float:-6.3049288E17)
            r4.mo12271u(r2)
            if (r1 != 0) goto L83
            goto L98
        L83:
            int r1 = r1.intValue()
            java.lang.String r2 = "MarkGraphic"
            androidx.compose.ui.Modifier r2 = androidx.compose.p019ui.platform.C3519q2.m15206a(r0, r2)
            java.lang.String r3 = r8.getDescription()
            r5 = 0
            r6 = 0
            com.expediagroup.egds.components.core.composables.C18430g0.m45932a(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.f159932a
        L98:
            r4.mo12262r()
        L9b:
            boolean r8 = androidx.compose.runtime.C3049b.m12463J()
            if (r8 == 0) goto La4
            androidx.compose.runtime.C3049b.m12471R()
        La4:
            n0.i2 r8 = r4.mo12181F()
            if (r8 == 0) goto Lb2
            f32.b r0 = new f32.b
            r0.<init>()
            r8.mo12535a(r0)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f32.C26330e.m78260k(lq.fi, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: l */
    public static final Unit m78261l(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m78260k(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bb  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p396l2.C42759h m78262m(java.lang.String r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = 198081391(0xbce7b6f, float:7.9534036E-32)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.flights.common.graphic.toDimensionOrNull (EGDSGraphic.kt:92)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            if (r3 == 0) goto Lbb
            int r5 = r3.hashCode()
            switch(r5) {
                case -2024701067: goto L9c;
                case -1703396925: goto L7d;
                case 72205083: goto L5e;
                case 79011047: goto L3e;
                case 482273240: goto L1d;
                default: goto L1b;
            }
        L1b:
            goto Lbb
        L1d:
            java.lang.String r5 = "EXTRA_SMALL"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L27
            goto Lbb
        L27:
            r3 = 526425251(0x1f609ca3, float:4.7563412E-20)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48362g2(r4, r5)
            r4.mo12262r()
            l2.h r3 = p396l2.C42759h.m134760k(r3)
            goto Lc5
        L3e:
            java.lang.String r5 = "SMALL"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L48
            goto Lbb
        L48:
            r3 = 526427010(0x1f60a382, float:4.7569096E-20)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48314a2(r4, r5)
            r4.mo12262r()
            l2.h r3 = p396l2.C42759h.m134760k(r3)
            goto Lc5
        L5e:
            java.lang.String r5 = "LARGE"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L67
            goto Lbb
        L67:
            r3 = 526430498(0x1f60b122, float:4.7580366E-20)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48299Y1(r4, r5)
            r4.mo12262r()
            l2.h r3 = p396l2.C42759h.m134760k(r3)
            goto Lc5
        L7d:
            java.lang.String r5 = "XLARGE"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L86
            goto Lbb
        L86:
            r3 = 526432259(0x1f60b803, float:4.7586056E-20)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48354f2(r4, r5)
            r4.mo12262r()
            l2.h r3 = p396l2.C42759h.m134760k(r3)
            goto Lc5
        L9c:
            java.lang.String r5 = "MEDIUM"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto La5
            goto Lbb
        La5:
            r3 = 526428770(0x1f60aa62, float:4.7574782E-20)
            r4.mo12271u(r3)
            com.expediagroup.egds.tokens.c r3 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r3 = r3.m48306Z1(r4, r5)
            r4.mo12262r()
            l2.h r3 = p396l2.C42759h.m134760k(r3)
            goto Lc5
        Lbb:
            r3 = -860440634(0xffffffffccb6b7c6, float:-9.5796784E7)
            r4.mo12271u(r3)
            r4.mo12262r()
            r3 = 0
        Lc5:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto Lce
            androidx.compose.runtime.C3049b.m12471R()
        Lce:
            r4.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f32.C26330e.m78262m(java.lang.String, androidx.compose.runtime.a, int):l2.h");
    }
}
