package h32;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vh1;
import md0.wh1;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p415lq.UIGraphicFragment;
import p607t1.C71326e;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;

/* compiled from: UIGraphic.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u000b\u001a+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Llq/fi;", "uiGraphicFragment", "Landroidx/compose/ui/Modifier;", "modifier", "", "iconAsSpotlight", "", "m", "(Llq/fi;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "uiGraphFragment", "j", "(Llq/fi;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "size", "Lqc3/g;", "o", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lqc3/g;", "h", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h32.m0 */
/* loaded from: classes19.dex */
public final class C31300m0 {
    /* renamed from: f */
    public static final void m93286f(final UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Icon icon;
        Icon icon2;
        Icon icon3;
        EnumC59868b enumC59868bM213510a;
        Icon icon4;
        vh1 spotLight;
        Icon icon5;
        Icon icon6;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2085553781);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2085553781, i16, -1, "com.eg.shareduicomponents.flights.crossSell.GraphicAsIcon (UIGraphic.kt:121)");
            }
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            wh1 theme = null;
            description = null;
            String description = null;
            theme = null;
            String id4 = (onIcon == null || (icon6 = onIcon.getIcon()) == null) ? null : icon6.getId();
            interfaceC3048aMo12172C.mo12271u(908669797);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-1697064820);
                    UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                    if (onIcon2 != null && (icon5 = onIcon2.getIcon()) != null) {
                        description = icon5.getDescription();
                    }
                    String str = description != null ? description : "";
                    UIGraphicFragment.OnIcon onIcon3 = uIGraphicFragment.getOnIcon();
                    if (onIcon3 == null || (icon4 = onIcon3.getIcon()) == null || (spotLight = icon4.getSpotLight()) == null || (enumC59868bM213510a = C68032h.m213510a(spotLight)) == null) {
                        enumC59868bM213510a = EnumC59868b.f237985g;
                    }
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, true, str, enumC59868bM213510a), C3519q2.m15206a(modifier, "IconGraphicSpotlight"), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1696543648);
                    Modifier modifierM15206a = C3519q2.m15206a(modifier, "IconGraphic");
                    AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                    UIGraphicFragment.OnIcon onIcon4 = uIGraphicFragment.getOnIcon();
                    EnumC59867a enumC59867aM213507b = C68031g.m213507b((onIcon4 == null || (icon3 = onIcon4.getIcon()) == null) ? null : icon3.getSize());
                    UIGraphicFragment.OnIcon onIcon5 = uIGraphicFragment.getOnIcon();
                    String description2 = (onIcon5 == null || (icon2 = onIcon5.getIcon()) == null) ? null : icon2.getDescription();
                    if (description2 == null) {
                        description2 = "";
                    }
                    UIGraphicFragment.OnIcon onIcon6 = uIGraphicFragment.getOnIcon();
                    if (onIcon6 != null && (icon = onIcon6.getIcon()) != null) {
                        theme = icon.getTheme();
                    }
                    C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, description2, C68032h.m213511b(theme), interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final boolean z15 = z14;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h32.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31300m0.m93287g(uIGraphicFragment, modifier2, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m93287g(UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93286f(uIGraphicFragment, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93288h(final p415lq.UIGraphicFragment r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h32.C31300m0.m93288h(lq.fi, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m93289i(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93288h(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93290j(final p415lq.UIGraphicFragment r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h32.C31300m0.m93290j(lq.fi, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m93291k(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m93292l(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93290j(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m93293m(@NotNull final UIGraphicFragment uiGraphicFragment, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        final boolean z15;
        Intrinsics.checkNotNullParameter(uiGraphicFragment, "uiGraphicFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(495992319);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uiGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            z15 = z14;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            boolean z16 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(495992319, i16, -1, "com.eg.shareduicomponents.flights.crossSell.PackagesUiGraphic (UIGraphic.kt:36)");
            }
            if (uiGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(-194488305);
                modifier2 = modifier4;
                m93286f(uiGraphicFragment, modifier2, z16, interfaceC3048aMo12172C, i16 & 1022, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier4;
                if (uiGraphicFragment.getOnIllustration() != null) {
                    interfaceC3048aMo12172C.mo12271u(-194350696);
                    m93288h(uiGraphicFragment, modifier2, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (uiGraphicFragment.getOnMark() != null) {
                    interfaceC3048aMo12172C.mo12271u(-194229920);
                    m93290j(uiGraphicFragment, modifier2, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-194160542);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h32.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31300m0.m93294n(uiGraphicFragment, modifier3, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m93294n(UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93293m(uIGraphicFragment, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final qc3.AbstractC62205g m93295o(java.lang.String r3, androidx.compose.runtime.InterfaceC3048a r4, int r5) {
        /*
            r0 = -798089501(0xffffffffd06e1ee3, float:-1.59800064E10)
            r4.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.flights.crossSell.getLogoSize (UIGraphic.kt:89)"
            androidx.compose.runtime.C3049b.m12472S(r0, r5, r1, r2)
        L12:
            int r5 = r3.hashCode()
            r0 = 0
            switch(r5) {
                case -2024701067: goto Laf;
                case 72205083: goto L8b;
                case 79011047: goto L67;
                case 475467276: goto L42;
                case 482273240: goto L1c;
                default: goto L1a;
            }
        L1a:
            goto Lb7
        L1c:
            java.lang.String r5 = "EXTRA_SMALL"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L26
            goto Lb7
        L26:
            r3 = -1187493834(0xffffffffb9384836, float:-1.7574508E-4)
            r4.mo12271u(r3)
            qc3.g$d r3 = new qc3.g$d
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r1 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r5.m48362g2(r4, r1)
            float r5 = r5.m48362g2(r4, r1)
            r3.<init>(r2, r5, r0)
            r4.mo12262r()
            goto Le3
        L42:
            java.lang.String r5 = "EXTRA_LARGE"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L4b
            goto Lb7
        L4b:
            r3 = -1187481898(0xffffffffb93876d6, float:-1.7591877E-4)
            r4.mo12271u(r3)
            qc3.g$d r3 = new qc3.g$d
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r1 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r5.m48354f2(r4, r1)
            float r5 = r5.m48354f2(r4, r1)
            r3.<init>(r2, r5, r0)
            r4.mo12262r()
            goto Le3
        L67:
            java.lang.String r5 = "SMALL"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L70
            goto Lb7
        L70:
            r3 = -1187490860(0xffffffffb93853d4, float:-1.7578836E-4)
            r4.mo12271u(r3)
            qc3.g$d r3 = new qc3.g$d
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r1 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r5.m48314a2(r4, r1)
            float r5 = r5.m48314a2(r4, r1)
            r3.<init>(r2, r5, r0)
            r4.mo12262r()
            goto Le3
        L8b:
            java.lang.String r5 = "LARGE"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L94
            goto Lb7
        L94:
            r3 = -1187485004(0xffffffffb9386ab4, float:-1.7587357E-4)
            r4.mo12271u(r3)
            qc3.g$d r3 = new qc3.g$d
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r1 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r5.m48299Y1(r4, r1)
            float r5 = r5.m48299Y1(r4, r1)
            r3.<init>(r2, r5, r0)
            r4.mo12262r()
            goto Le3
        Laf:
            java.lang.String r5 = "MEDIUM"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto Lc9
        Lb7:
            r3 = -1187479058(0xffffffffb93881ee, float:-1.759601E-4)
            r4.mo12271u(r3)
            r4.mo12262r()
            qc3.g$b r3 = new qc3.g$b
            r5 = 1041865114(0x3e19999a, float:0.15)
            r3.<init>(r5)
            goto Le3
        Lc9:
            r3 = -1187487916(0xffffffffb9385f54, float:-1.758312E-4)
            r4.mo12271u(r3)
            qc3.g$d r3 = new qc3.g$d
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r1 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r5.m48306Z1(r4, r1)
            float r5 = r5.m48306Z1(r4, r1)
            r3.<init>(r2, r5, r0)
            r4.mo12262r()
        Le3:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto Lec
            androidx.compose.runtime.C3049b.m12471R()
        Lec:
            r4.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: h32.C31300m0.m93295o(java.lang.String, androidx.compose.runtime.a, int):qc3.g");
    }
}
