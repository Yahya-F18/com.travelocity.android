package l92;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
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
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import s72.C68032h;
import s72.C68036l;

/* compiled from: InsuranceGraphic.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001a+\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a+\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "iconAsSpotlight", "Llq/fi;", "uiGraphicFragment", "", "k", "(Landroidx/compose/ui/Modifier;ZLlq/fi;Landroidx/compose/runtime/a;II)V", "uiGraphFragment", "i", "(Llq/fi;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "g", "e", "(Llq/fi;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l92.e */
/* loaded from: classes19.dex */
public final class C43314e {
    /* renamed from: e */
    public static final void m136600e(final UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        final Modifier modifier2;
        EnumC59868b enumC59868bM213510a;
        Icon icon;
        vh1 spotLight;
        Icon icon2;
        Icon icon3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2081798037);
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
            modifier2 = modifier;
            z15 = z14;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            boolean z16 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2081798037, i16, -1, "com.eg.shareduicomponents.insurtech.helper.GraphicAsIcon (InsuranceGraphic.kt:92)");
            }
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            String description = null;
            String token = (onIcon == null || (icon3 = onIcon.getIcon()) == null) ? null : icon3.getToken();
            if (token != null) {
                int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), token);
                if (z16) {
                    interfaceC3048aMo12172C.mo12271u(-599918185);
                    UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                    if (onIcon2 != null && (icon2 = onIcon2.getIcon()) != null) {
                        description = icon2.getDescription();
                    }
                    if (description == null) {
                        description = "";
                    }
                    UIGraphicFragment.OnIcon onIcon3 = uIGraphicFragment.getOnIcon();
                    if (onIcon3 == null || (icon = onIcon3.getIcon()) == null || (spotLight = icon.getSpotLight()) == null || (enumC59868bM213510a = C68032h.m213510a(spotLight)) == null) {
                        enumC59868bM213510a = EnumC59868b.f237984f;
                    }
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iM213517a, true, description, enumC59868bM213510a), modifier3, interfaceC3048aMo12172C, i16 & 112, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-599434306);
                    C18470y.m46500a(iM213517a, EnumC59867a.f237977h, modifier3, null, null, interfaceC3048aMo12172C, ((i16 << 3) & 896) | 48, 24);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z16;
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l92.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43314e.m136601f(uIGraphicFragment, modifier2, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m136601f(UIGraphicFragment uIGraphicFragment, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m136600e(uIGraphicFragment, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136602g(final p415lq.UIGraphicFragment r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            r0 = r21
            r1 = r24
            r2 = r25
            r3 = -1593783010(0xffffffffa100cd1e, float:-4.3639557E-19)
            r4 = r23
            androidx.compose.runtime.a r4 = r4.mo12172C(r3)
            r5 = r2 & 1
            if (r5 == 0) goto L16
            r5 = r1 | 6
            goto L26
        L16:
            r5 = r1 & 6
            if (r5 != 0) goto L25
            boolean r5 = r4.mo12203Q(r0)
            if (r5 == 0) goto L22
            r5 = 4
            goto L23
        L22:
            r5 = 2
        L23:
            r5 = r5 | r1
            goto L26
        L25:
            r5 = r1
        L26:
            r6 = r2 & 2
            if (r6 == 0) goto L2f
            r5 = r5 | 48
        L2c:
            r7 = r22
            goto L41
        L2f:
            r7 = r1 & 48
            if (r7 != 0) goto L2c
            r7 = r22
            boolean r8 = r4.mo12268t(r7)
            if (r8 == 0) goto L3e
            r8 = 32
            goto L40
        L3e:
            r8 = 16
        L40:
            r5 = r5 | r8
        L41:
            r8 = r5 & 19
            r9 = 18
            if (r8 != r9) goto L55
            boolean r8 = r4.mo12229d()
            if (r8 != 0) goto L4e
            goto L55
        L4e:
            r4.mo12256p()
            r17 = r4
            r3 = r7
            goto Lb6
        L55:
            if (r6 == 0) goto L5a
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L5b
        L5a:
            r6 = r7
        L5b:
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto L67
            r7 = -1
            java.lang.String r8 = "com.eg.shareduicomponents.insurtech.helper.GraphicAsIllustration (InsuranceGraphic.kt:73)"
            androidx.compose.runtime.C3049b.m12472S(r3, r5, r7, r8)
        L67:
            lq.fi$b r3 = r0.getOnIllustration()
            if (r3 != 0) goto L71
            r17 = r4
            r3 = r6
            goto Lad
        L71:
            com.expediagroup.egds.tokens.c r5 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r7 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r8 = r5.m48444q4(r4, r7)
            float r5 = r5.m48444q4(r4, r7)
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.C2043r1.m7589x(r6, r5, r8)
            r7 = r6
            java.lang.String r6 = r3.getDescription()
            qc3.a r8 = qc3.EnumC62199a.f247572i
            qc3.h$b r9 = new qc3.h$b
            java.lang.String r10 = r3.getLink()
            r14 = 12
            r15 = 0
            r11 = 1
            r12 = 0
            r13 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r19 = 0
            r20 = 8168(0x1fe8, float:1.1446E-41)
            r3 = r7
            r7 = 0
            r17 = r4
            r4 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 24576(0x6000, float:3.4438E-41)
            com.expediagroup.egds.components.core.composables.C18399a0.m45666b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        Lad:
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto Lb6
            androidx.compose.runtime.C3049b.m12471R()
        Lb6:
            n0.i2 r4 = r17.mo12181F()
            if (r4 == 0) goto Lc4
            l92.a r5 = new l92.a
            r5.<init>()
            r4.mo12535a(r5)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l92.C43314e.m136602g(lq.fi, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m136603h(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m136602g(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136604i(final p415lq.UIGraphicFragment r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l92.C43314e.m136604i(lq.fi, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m136605j(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m136604i(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m136606k(Modifier modifier, boolean z14, @NotNull final UIGraphicFragment uiGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        final boolean z15;
        Intrinsics.checkNotNullParameter(uiGraphicFragment, "uiGraphicFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1693216434);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(uiGraphicFragment) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            z15 = z14;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            boolean z16 = i18 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1693216434, i16, -1, "com.eg.shareduicomponents.insurtech.helper.InsuranceGraphic (InsuranceGraphic.kt:28)");
            }
            if (uiGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(-1435322098);
                int i19 = i16 << 3;
                modifier2 = modifier3;
                z15 = z16;
                m136600e(uiGraphicFragment, modifier2, z15, interfaceC3048aMo12172C, (i19 & 896) | ((i16 >> 6) & 14) | (i19 & 112), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier3;
                z15 = z16;
                if (uiGraphicFragment.getOnIllustration() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1435184489);
                    m136602g(uiGraphicFragment, modifier2, interfaceC3048aMo12172C, ((i16 << 3) & 112) | ((i16 >> 6) & 14), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (uiGraphicFragment.getOnMark() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1435063713);
                    m136604i(uiGraphicFragment, modifier2, interfaceC3048aMo12172C, ((i16 << 3) & 112) | ((i16 >> 6) & 14), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1434994335);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l92.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43314e.m136607l(modifier2, z15, uiGraphicFragment, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m136607l(Modifier modifier, boolean z14, UIGraphicFragment uIGraphicFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m136606k(modifier, z14, uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
