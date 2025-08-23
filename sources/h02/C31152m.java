package h02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsGraphicText;
import h02.InterfaceC31153n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import pc3.EnumC59867a;
import qq1.C62928j;
import s72.C68029e;

/* compiled from: FlightOriginAndDestination.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lge/c4;", "origin", "destination", "Lh02/n;", "separator", "Lmd3/a;", "egdsTextStyle", "", PhoneLaunchActivity.TAG, "(Lge/c4;Lge/c4;Lh02/n;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "originFirstPart", "originSecondPart", "k", "(Landroidx/compose/ui/Modifier;Lge/c4;Lge/c4;Lmd3/a;Landroidx/compose/runtime/a;I)V", "m", "(Lh02/n;Lmd3/a;Landroidx/compose/runtime/a;I)V", "egdsGraphicText", "", "addSpacing", "i", "(Landroidx/compose/ui/Modifier;Lge/c4;ZLmd3/a;Landroidx/compose/runtime/a;II)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h02.m */
/* loaded from: classes19.dex */
public final class C31152m {

    /* compiled from: FlightOriginAndDestination.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h02.m$a */
    public static final class a implements Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC52073a f116736d;

        public a(AbstractC52073a abstractC52073a) {
            this.f116736d = abstractC52073a;
        }

        /* renamed from: a */
        public final void m92900a(InterfaceC2035o1 EGDSGraphicText, String it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSGraphicText, "$this$EGDSGraphicText");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(EGDSGraphicText) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12268t(it) ? 32 : 16;
            }
            if ((i15 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(508203950, i15, -1, "com.eg.shareduicomponents.discovery.flightjourney.GraphicText.<anonymous> (FlightOriginAndDestination.kt:168)");
            }
            C18465v0.m46468a(it, this.f116736d, EGDSGraphicText.mo7511a(Modifier.INSTANCE, 1.0f, false), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a, ((i15 >> 3) & 14) | 27648 | (AbstractC52073a.f208120e << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m92900a(interfaceC2035o1, str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019d  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92891f(@org.jetbrains.annotations.NotNull final ge.EgdsGraphicText r21, @org.jetbrains.annotations.NotNull final ge.EgdsGraphicText r22, h02.InterfaceC31153n r23, md3.AbstractC52073a r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h02.C31152m.m92891f(ge.c4, ge.c4, h02.n, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m92892g(EgdsGraphicText egdsGraphicText, InterfaceC31153n interfaceC31153n, EgdsGraphicText egdsGraphicText2, InterfaceC77038w clearAndSetSemantics) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String text = egdsGraphicText.getText();
        if (interfaceC31153n instanceof InterfaceC31153n.SeparatorChar) {
            objValueOf = Character.valueOf(((InterfaceC31153n.SeparatorChar) interfaceC31153n).getSeparatorChar());
        } else {
            if (!(interfaceC31153n instanceof InterfaceC31153n.SeparatorResId)) {
                throw new NoWhenBranchMatchedException();
            }
            objValueOf = "—";
        }
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(text + " " + objValueOf + " " + egdsGraphicText2.getText(), null, null, 6, null));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m92893h(EgdsGraphicText egdsGraphicText, EgdsGraphicText egdsGraphicText2, InterfaceC31153n interfaceC31153n, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92891f(egdsGraphicText, egdsGraphicText2, interfaceC31153n, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m92894i(Modifier modifier, @NotNull final EgdsGraphicText egdsGraphicText, final boolean z14, @NotNull final AbstractC52073a egdsTextStyle, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        float fM48461s5;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(egdsGraphicText, "egdsGraphicText");
        Intrinsics.checkNotNullParameter(egdsTextStyle, "egdsTextStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1687506836);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsGraphicText) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(egdsTextStyle) : interfaceC3048aMo12172C.mo12203Q(egdsTextStyle) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1687506836, i16, -1, "com.eg.shareduicomponents.discovery.flightjourney.GraphicText (FlightOriginAndDestination.kt:162)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(905333666);
                fM48461s5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(905334498);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier4 = modifier3;
            C62928j.m195883j(modifier4, fM48461s5, egdsGraphicText, null, C76975c.m241308e(508203950, true, new a(egdsTextStyle), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 24576 | ((i16 << 3) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h02.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31152m.m92895j(modifier2, egdsGraphicText, z14, egdsTextStyle, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m92895j(Modifier modifier, EgdsGraphicText egdsGraphicText, boolean z14, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92894i(modifier, egdsGraphicText, z14, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m92896k(final Modifier modifier, final EgdsGraphicText egdsGraphicText, final EgdsGraphicText egdsGraphicText2, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsGraphicText egdsGraphicText3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(59076937);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            egdsGraphicText3 = egdsGraphicText;
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsGraphicText3) ? 32 : 16;
        } else {
            egdsGraphicText3 = egdsGraphicText;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsGraphicText2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(59076937, i16, -1, "com.eg.shareduicomponents.discovery.flightjourney.OriginRow (FlightOriginAndDestination.kt:99)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierMo7511a = c2038p1.mo7511a(companion2, 1.0f, false);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            boolean zM213500a = C68029e.m213500a(egdsGraphicText3);
            int i17 = AbstractC52073a.f208120e;
            int i18 = i16 & 7168;
            m92894i(modifierMo7511a, egdsGraphicText3, zM213500a, abstractC52073a, interfaceC3048a2, (i16 & 112) | (i17 << 9) | i18, 0);
            interfaceC3048a2.mo12271u(-1551550926);
            if (egdsGraphicText2 != null) {
                m92894i(companion2, egdsGraphicText2, false, abstractC52073a, interfaceC3048a2, ((i16 >> 3) & 112) | 390 | (i17 << 9) | i18, 0);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h02.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31152m.m92897l(modifier, egdsGraphicText, egdsGraphicText2, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m92897l(Modifier modifier, EgdsGraphicText egdsGraphicText, EgdsGraphicText egdsGraphicText2, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92896k(modifier, egdsGraphicText, egdsGraphicText2, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m92898m(@NotNull final InterfaceC31153n separator, @NotNull final AbstractC52073a egdsTextStyle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(egdsTextStyle, "egdsTextStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1295601863);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(separator) : interfaceC3048aMo12172C.mo12203Q(separator) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(egdsTextStyle) : interfaceC3048aMo12172C.mo12203Q(egdsTextStyle) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1295601863, i15, -1, "com.eg.shareduicomponents.discovery.flightjourney.SeparatorView (FlightOriginAndDestination.kt:134)");
            }
            if (separator instanceof InterfaceC31153n.SeparatorChar) {
                interfaceC3048aMo12172C.mo12271u(1213547953);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(String.valueOf(((InterfaceC31153n.SeparatorChar) separator).getSeparatorChar()), egdsTextStyle, C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), 0, 0, null, interfaceC3048a2, (AbstractC52073a.f208120e << 3) | (i15 & 112), 56);
                interfaceC3048a2.mo12262r();
            } else {
                if (!(separator instanceof InterfaceC31153n.SeparatorResId)) {
                    interfaceC3048aMo12172C.mo12271u(1008976641);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1213815979);
                C18470y.m46501b(C71326e.m223049c(((InterfaceC31153n.SeparatorResId) separator).getSeparatorResId(), interfaceC3048aMo12172C, 0), EnumC59867a.f237975f, C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "Flight Offer Journey separator icon"), null, null, interfaceC3048aMo12172C, 48, 24);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h02.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31152m.m92899n(separator, egdsTextStyle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m92899n(InterfaceC31153n interfaceC31153n, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92898m(interfaceC31153n, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
