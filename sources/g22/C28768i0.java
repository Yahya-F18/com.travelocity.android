package g22;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c22.C7433c;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import e22.C23881b;
import f22.InterfaceC26297a;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import kotlin.C31254e;
import kotlin.C31262m;
import kotlin.C31264o;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import qr1.C62963h;
import vb3.AbstractC77610d;
import wc3.AbstractC79166b;
import y12.Descriptions;
import y12.EGDSStandardBadge;
import y12.ExperimentalAction;
import y12.ExperimentalButton;
import y12.Graphic;
import y12.Icon;
import y12.Illustration;
import y12.InfoSectionConfig;
import y12.SubTitle;
import y12.TemplateComponent;
import y12.Title;
import z12.C86514k;

/* compiled from: InfoSite.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\r\u0010\f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ly12/u0;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lf22/a;", "viewModel", "", "l", "(Landroidx/compose/ui/Modifier;Ly12/u0;Lf22/a;Landroidx/compose/runtime/a;II)V", "Ly12/e0;", "infoSection", "o", "(Ly12/e0;Landroidx/compose/runtime/a;I)V", "h", "Ly12/w;", "Lwc3/b;", "r", "(Ly12/w;Landroidx/compose/runtime/a;I)Lwc3/b;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g22.i0 */
/* loaded from: classes19.dex */
public final class C28768i0 {
    /* renamed from: h */
    public static final void m85721h(@NotNull final InfoSectionConfig infoSection, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(infoSection, "infoSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1845475528);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(infoSection) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1845475528, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.InfoSectionSubTitle (InfoSite.kt:127)");
            }
            List<SubTitle> listM266310e = infoSection.m266310e();
            if (listM266310e == null || listM266310e.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28768i0.m85722i(infoSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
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
            interfaceC3048aMo12172C.mo12271u(-1553851775);
            for (final SubTitle subTitle : infoSection.m266310e()) {
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12806i = companion3.m12806i();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                Icon icon = subTitle.getIcon();
                interfaceC3048aMo12172C.mo12271u(620513193);
                if (icon != null) {
                    C31262m.m93172e(c2038p1.mo7513c(C3519q2.m15206a(companion4, "INFO_SITE_SUB_TITLE_ICON"), companion3.m12806i()), icon, interfaceC3048aMo12172C, 0, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                Illustration illustration = subTitle.getIllustration();
                interfaceC3048aMo12172C.mo12271u(620524367);
                if (illustration != null) {
                    C31264o.m93178b(C3519q2.m15206a(companion4, "INFO_SITE_SUB_TITLE_ILLUSTRATION"), illustration, 0.0f, interfaceC3048aMo12172C, 0, 4);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(620534981);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(subTitle);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: g22.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C28768i0.m85723j(subTitle, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(companion4, (Function1) objMo12199O);
                String text = subTitle.getText();
                AbstractC52073a style = subTitle.getStyle();
                if (style == null) {
                    style = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
                }
                int iM271507r = C86514k.m271507r(subTitle.getOverflow());
                Integer linesToDisplay = subTitle.getLinesToDisplay();
                int iIntValue = linesToDisplay != null ? linesToDisplay.intValue() : 1;
                Integer linesToDisplay2 = subTitle.getLinesToDisplay();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46470c(text, style, modifierM241495c, iM271507r, linesToDisplay2 != null ? linesToDisplay2.intValue() : Integer.MAX_VALUE, iIntValue, null, interfaceC3048a2, AbstractC52073a.f208120e << 3, 64);
                interfaceC3048aMo12172C = interfaceC3048a2;
                interfaceC3048aMo12172C.mo12244l();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28768i0.m85724k(infoSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m85722i(InfoSectionConfig infoSectionConfig, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85721h(infoSectionConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m85723j(SubTitle subTitle, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = subTitle.getAccessibility();
        if (accessibility == null) {
            accessibility = subTitle.getText();
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m85724k(InfoSectionConfig infoSectionConfig, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85721h(infoSectionConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m85725l(Modifier modifier, @NotNull final TemplateComponent element, @NotNull final InterfaceC26297a viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(177294892);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(element) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            final Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(177294892, i18, -1, "com.eg.shareduicomponents.fastTrack.ui.views.InfoSite (InfoSite.kt:41)");
            }
            InfoSectionConfig infoSection = element.getElement().getConfig().getInfoSection();
            if (infoSection == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28768i0.m85726m(modifier4, element, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier5 = modifier4;
            InterfaceC26297a interfaceC26297a = viewModel;
            List<ExperimentalAction> list = null;
            Modifier modifierM31224c = C7433c.m31224c(C1998d1.m7348k(C3519q2.m15206a(C2043r1.m7563G(modifier5, null, false, 3, null), "INFO_SITE"), C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b)), element.getElement().getMetadata().getAccessibilityNode());
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM31224c);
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
            EGDSStandardBadge badge = infoSection.getBadge();
            interfaceC3048aMo12172C.mo12271u(-1700377501);
            if (badge != null) {
                Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(c2044s.mo7548c(modifier5, companion.m12808k()), "INFO_SITE_BADGE"), null, false, 3, null);
                String text = badge.getText();
                Graphic graphic = badge.getGraphic();
                interfaceC3048aMo12172C.mo12271u(-1700368765);
                AbstractC79166b abstractC79166bM85731r = graphic == null ? null : m85731r(graphic, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                C7810a.m32195a(new AbstractC77610d.Standard(badge.getTheme(), badge.getSize()), modifierM7563G, text, abstractC79166bM85731r, badge.getAccessibility(), interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | (AbstractC79166b.f326105c << 9), 0);
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            m85728o(infoSection, interfaceC3048a2, 0);
            m85721h(infoSection, interfaceC3048a2, 0);
            Descriptions descriptions = infoSection.getDescriptions();
            interfaceC3048a2.mo12271u(-1700358875);
            if (descriptions != null) {
                C28814u.m85862b(modifier5, descriptions, interfaceC3048a2, i18 & 14, 0);
            }
            interfaceC3048a2.mo12262r();
            List<ExperimentalAction> listM266309d = infoSection.m266309d();
            if (listM266309d != null && !listM266309d.isEmpty()) {
                list = listM266309d;
            }
            interfaceC3048a2.mo12271u(-1700355448);
            if (list != null) {
                C28796p0.m85794c(Modifier.INSTANCE, list, interfaceC26297a, interfaceC3048a2, (i18 & 896) | 6);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1700351811);
            Iterator<T> it = infoSection.m266307b().iterator();
            while (it.hasNext()) {
                C31254e.m93155e((ExperimentalButton) it.next(), interfaceC26297a, interfaceC3048a2, (i18 >> 3) & 112);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1700348200);
            Iterator<T> it4 = element.m266413c().iterator();
            while (it4.hasNext()) {
                TemplateComponent templateComponentResolve = interfaceC26297a.resolve((String) it4.next());
                interfaceC3048a2.mo12271u(-1700346815);
                if (templateComponentResolve != null) {
                    C23881b.m70231b(templateComponentResolve, interfaceC26297a, null, interfaceC3048a2, (i18 >> 3) & 112, 4);
                }
                interfaceC3048a2.mo12262r();
                interfaceC26297a = viewModel;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28768i0.m85727n(modifier3, element, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m85726m(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85725l(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m85727n(Modifier modifier, TemplateComponent templateComponent, InterfaceC26297a interfaceC26297a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85725l(modifier, templateComponent, interfaceC26297a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m85728o(@NotNull final InfoSectionConfig infoSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(infoSection, "infoSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(584949092);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(infoSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(584949092, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.InfoSiteTitle (InfoSite.kt:92)");
            }
            if (infoSection.getTitle() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g22.d0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C28768i0.m85729p(infoSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Icon icon = infoSection.getTitle().getIcon();
            interfaceC3048aMo12172C.mo12271u(-2082562557);
            if (icon != null) {
                C31262m.m93172e(c2038p1.mo7513c(C3519q2.m15206a(companion2, "INFO_SITE_TITLE_ICON"), companion.m12806i()), icon, interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            Illustration illustration = infoSection.getTitle().getIllustration();
            interfaceC3048aMo12172C.mo12271u(-2082553255);
            if (illustration != null) {
                C31264o.m93178b(C3519q2.m15206a(companion2, "INFO_SITE_TITLE_ILLUSTRATION"), illustration, 0.0f, interfaceC3048aMo12172C, 0, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2082546472);
            Title title = infoSection.getTitle();
            C62931l.m195906b(C3519q2.m15206a(companion2, "INFO_SITE_TITLE_TEXT"), new EgdsHeading(title.getText(), title.getStyle()), title.getLinesToDisplay() != null ? EnumC39133a.INSTANCE.m116930a(title.getLinesToDisplay().intValue()) : null, null, 0, interfaceC3048aMo12172C, 0, 24);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: g22.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28768i0.m85730q(infoSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m85729p(InfoSectionConfig infoSectionConfig, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85728o(infoSectionConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m85730q(InfoSectionConfig infoSectionConfig, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85728o(infoSectionConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final AbstractC79166b m85731r(Graphic graphic, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(968041456);
        if (C3049b.m12463J()) {
            C3049b.m12472S(968041456, i14, -1, "com.eg.shareduicomponents.fastTrack.ui.views.getGraphicResource (InfoSite.kt:167)");
        }
        if (graphic.getMark() != null) {
            interfaceC3048a.mo12271u(-1143779267);
            Integer numM195972m = C62963h.m195972m(graphic.getMark().getToken(), "icon__", interfaceC3048a, 48, 0);
            aVar = numM195972m != null ? new AbstractC79166b.b(numM195972m.intValue(), graphic.getMark().getDescription()) : null;
            interfaceC3048a.mo12262r();
        } else if (graphic.getIcon() != null) {
            interfaceC3048a.mo12271u(-1143522339);
            Integer numM195972m2 = C62963h.m195972m(graphic.getIcon().getToken(), "icon__", interfaceC3048a, 48, 0);
            aVar = numM195972m2 != null ? new AbstractC79166b.a(numM195972m2.intValue(), null, graphic.getIcon().getDescription(), 2, null) : null;
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1143280478);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
