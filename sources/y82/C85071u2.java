package y82;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsInlineLink;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import ma.AbstractC46506w0;
import md0.ResidencyDetailsInput;
import md0.hn0;
import md0.m53;
import md0.uq4;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p390ku.UpfunnelInsurtechLink;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import qq1.C62938s;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: UpFunnelInsurtechResidancy.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002(\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u00032(\u0010\b\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lku/yb;", "upfunnelInsurtechLink", "Lkotlin/Function3;", "Lmd0/l53;", "Lmd0/m53;", "", "Lku/cc$b;", "", "onResidencyChange", "Landroidx/compose/ui/Modifier;", "modifier", "g", "(Lku/yb;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "residencyState", "residencyDetailsInput", "d", "(Lku/yb;Lmd0/m53;Lmd0/l53;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "egdsStandardLink", "Lge/y4;", "i", "(Lku/yb;)Lge/y4;", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.u2 */
/* loaded from: classes19.dex */
public final class C85071u2 {
    /* renamed from: d */
    public static final void m267519d(final UpfunnelInsurtechLink upfunnelInsurtechLink, final m53 m53Var, final ResidencyDetailsInput residencyDetailsInput, final Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        m53 m53Var2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(393575071);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(upfunnelInsurtechLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            m53Var2 = m53Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(m53Var2) ? 32 : 16;
        } else {
            m53Var2 = m53Var;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(residencyDetailsInput) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(393575071, i15, -1, "com.eg.shareduicomponents.insurtech.attach.EgdsStandardLink (UpFunnelInsurtechResidancy.kt:64)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "InsurtechLink - " + upfunnelInsurtechLink.getText());
            EgdsInlineLink egdsInlineLinkM267524i = m267524i(upfunnelInsurtechLink);
            interfaceC3048aMo12172C.mo12271u(1300229445);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(upfunnelInsurtechLink) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(residencyDetailsInput) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final m53 m53Var3 = m53Var2;
                Function0 function0 = new Function0() { // from class: y82.r2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85071u2.m267520e(upfunnelInsurtechLink, tracking, function3, residencyDetailsInput, m53Var3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C62938s.m195917d(egdsInlineLinkM267524i, (Function0) objMo12199O, modifierM15206a, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85071u2.m267521f(upfunnelInsurtechLink, m53Var, residencyDetailsInput, function3, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m267520e(UpfunnelInsurtechLink upfunnelInsurtechLink, InterfaceC74590v interfaceC74590v, Function3 function3, ResidencyDetailsInput residencyDetailsInput, m53 m53Var) {
        UpfunnelInsurtechSetResidencyAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
        if (upfunnelInsurtechSetResidencyAction != null && (analytics = upfunnelInsurtechSetResidencyAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C43319j.m136619c(clientSideAnalytics, interfaceC74590v, null, 2, null);
        }
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction2 = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
        function3.invoke(residencyDetailsInput, m53Var, upfunnelInsurtechSetResidencyAction2 != null ? upfunnelInsurtechSetResidencyAction2.m131816c() : null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m267521f(UpfunnelInsurtechLink upfunnelInsurtechLink, m53 m53Var, ResidencyDetailsInput residencyDetailsInput, Function3 function3, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267519d(upfunnelInsurtechLink, m53Var, residencyDetailsInput, function3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m267522g(@NotNull UpfunnelInsurtechLink upfunnelInsurtechLink, @NotNull Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> onResidencyChange, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final UpfunnelInsurtechLink upfunnelInsurtechLink2;
        final Function3<? super ResidencyDetailsInput, ? super m53, ? super List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic>, Unit> function3;
        final Modifier modifier2;
        UpfunnelInsurtechSetResidencyAction.Value value;
        UpfunnelInsurtechSetResidencyAction.Value value2;
        Intrinsics.checkNotNullParameter(upfunnelInsurtechLink, "upfunnelInsurtechLink");
        Intrinsics.checkNotNullParameter(onResidencyChange, "onResidencyChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1228522748);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(upfunnelInsurtechLink) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onResidencyChange) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function3 = onResidencyChange;
            upfunnelInsurtechLink2 = upfunnelInsurtechLink;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1228522748, i16, -1, "com.eg.shareduicomponents.insurtech.attach.UpFunnelInsurtechResidancy (UpFunnelInsurtechResidancy.kt:33)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyAction = upfunnelInsurtechLink.getAction().getInsurtechActionFragment().getUpfunnelInsurtechSetResidencyAction();
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            ResidencyDetailsInput residencyDetailsInput = new ResidencyDetailsInput(companion3.m146518b((upfunnelInsurtechSetResidencyAction == null || (value2 = upfunnelInsurtechSetResidencyAction.getValue()) == null) ? null : value2.getCountryCode()), companion3.m146518b((upfunnelInsurtechSetResidencyAction == null || (value = upfunnelInsurtechSetResidencyAction.getValue()) == null) ? null : value.getRegionCode()));
            m53 residencyState = upfunnelInsurtechSetResidencyAction != null ? upfunnelInsurtechSetResidencyAction.getResidencyState() : null;
            int i18 = i16 & 14;
            int i19 = i16 << 6;
            m267519d(upfunnelInsurtechLink, residencyState, residencyDetailsInput, onResidencyChange, modifier3, interfaceC3048aMo12172C, i18 | (i19 & 7168) | (i19 & 57344));
            upfunnelInsurtechLink2 = upfunnelInsurtechLink;
            function3 = onResidencyChange;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.t2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85071u2.m267523h(upfunnelInsurtechLink2, function3, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m267523h(UpfunnelInsurtechLink upfunnelInsurtechLink, Function3 function3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267522g(upfunnelInsurtechLink, function3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final EgdsInlineLink m267524i(UpfunnelInsurtechLink upfunnelInsurtechLink) {
        return new EgdsInlineLink(upfunnelInsurtechLink.getText(), false, hn0.f192392h, new EgdsInlineLink.LinkAction("", new UiLinkAction(null, new UiLinkAction.Resource("", new Uri("", "", new HttpURI("", ""), null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", null)))));
    }
}
