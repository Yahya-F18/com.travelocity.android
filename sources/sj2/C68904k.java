package sj2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import ge.EgdsSpannableText;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.PackageSearchCardBundleSection;
import kotlin.PackageSearchCardFlightSection;
import kotlin.PackageSearchCardLodgingSection;
import kotlin.ProductDetail;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p415lq.UIGraphicFragment;
import qq1.C62942w;

/* compiled from: BundleSection.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\b\u001a;\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\u0012\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"", "Ldh1/m;", "bundleSection", "", "i", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "item", "p", "(Ldh1/m;Landroidx/compose/runtime/a;I)V", "r", "Landroidx/compose/ui/Modifier;", "modifier", "Lge/c4;", "graphicText", "Ldh1/z;", "productDetails", "Lmd3/a;", "titleTextStyle", "l", "(Landroidx/compose/ui/Modifier;Lge/c4;Ljava/util/List;Lmd3/a;Landroidx/compose/runtime/a;II)V", "egdsGraphicText", "egdsTextStyle", "n", "(Lge/c4;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Llq/fi;", "graphic", "g", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "Lge/n7;", "egdsSpannableText", "t", "(Lge/n7;Landroidx/compose/runtime/a;I)Lge/n7;", "bundleSectionResult", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj2.k */
/* loaded from: classes2.dex */
public final class C68904k {
    /* renamed from: g */
    public static final void m215263g(final UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1514139028);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1514139028, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.BundleGraphic (BundleSection.kt:141)");
            }
            if (uIGraphicFragment.getOnIcon() != null) {
                interfaceC3048aMo12172C.mo12271u(961905661);
                C68897d.m215251d(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uIGraphicFragment.getOnIllustration() != null) {
                interfaceC3048aMo12172C.mo12271u(961996181);
                C68897d.m215253f(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (uIGraphicFragment.getOnMark() != null) {
                interfaceC3048aMo12172C.mo12271u(962086205);
                C68897d.m215255h(uIGraphicFragment, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(962136363);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68904k.m215264h(uIGraphicFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m215264h(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215263g(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m215265i(@NotNull final List<PackageSearchCardBundleSection> bundleSection, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(bundleSection, "bundleSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1088709577);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(bundleSection) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1088709577, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.BundleSection (BundleSection.kt:25)");
            }
            interfaceC3048aMo12172C.mo12271u(-1414427059);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(bundleSection);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(bundleSection, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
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
            interfaceC3048aMo12172C.mo12271u(-1130573975);
            for (PackageSearchCardBundleSection packageSearchCardBundleSection : m215266j(interfaceC53449i1)) {
                if (packageSearchCardBundleSection.getLodgingBundleSection() != null) {
                    interfaceC3048aMo12172C.mo12271u(118068530);
                    m215274r(packageSearchCardBundleSection, interfaceC3048aMo12172C, PackageSearchCardBundleSection.f75534f);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (packageSearchCardBundleSection.getFlightBundleSection() != null) {
                    interfaceC3048aMo12172C.mo12271u(118173651);
                    m215272p(packageSearchCardBundleSection, interfaceC3048aMo12172C, PackageSearchCardBundleSection.f75534f);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(118232272);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68904k.m215267k(bundleSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final List<PackageSearchCardBundleSection> m215266j(InterfaceC53449i1<List<PackageSearchCardBundleSection>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final Unit m215267k(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215265i(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m215268l(Modifier modifier, final EgdsGraphicText egdsGraphicText, final List<ProductDetail> list, @NotNull final AbstractC52073a titleTextStyle, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Unit unit;
        int i17;
        EgdsSpannableText egdsSpannableText;
        Intrinsics.checkNotNullParameter(titleTextStyle, "titleTextStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2062015642);
        int i18 = i15 & 1;
        if (i18 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsGraphicText) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(titleTextStyle) : interfaceC3048aMo12172C.mo12203Q(titleTextStyle) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2062015642, i16, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.BundleTextSection (BundleSection.kt:86)");
            }
            int i19 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1042414443);
            if (egdsGraphicText != null) {
                m215270n(egdsGraphicText, titleTextStyle, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i16 >> 6) & 112), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1042408719);
            if (list != null) {
                for (ProductDetail productDetail : list) {
                    EgdsPlainText egdsPlainText = productDetail.getEgdsPlainText();
                    interfaceC3048aMo12172C.mo12271u(-1042406992);
                    if (egdsPlainText == null) {
                        unit = null;
                    } else {
                        C62942w.m195928b(egdsPlainText, null, 0, 0, new AbstractC52073a.b(null, null, 0, null, 15, null), interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 12, 14);
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(-1042407582);
                    if (unit != null || (egdsSpannableText = productDetail.getEgdsSpannableText()) == null) {
                        i17 = i19;
                    } else {
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        i17 = i19;
                        C9098x.m35887w(m215276t(egdsSpannableText, interfaceC3048aMo12172C, i19), null, null, new AbstractC52073a.b(null, null, 0, null, 15, null), null, null, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 9, 118);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i19 = i17;
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68904k.m215269m(modifier3, egdsGraphicText, list, titleTextStyle, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m215269m(Modifier modifier, EgdsGraphicText egdsGraphicText, List list, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215268l(modifier, egdsGraphicText, list, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0200  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215270n(@org.jetbrains.annotations.NotNull final ge.EgdsGraphicText r19, md3.AbstractC52073a r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj2.C68904k.m215270n(ge.c4, md3.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m215271o(EgdsGraphicText egdsGraphicText, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215270n(egdsGraphicText, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m215272p(final PackageSearchCardBundleSection packageSearchCardBundleSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsGraphicText.Graphic graphic;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1111737318);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(packageSearchCardBundleSection) : interfaceC3048aMo12172C.mo12203Q(packageSearchCardBundleSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1111737318, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.LoadBundleFlightSection (BundleSection.kt:39)");
            }
            PackageSearchCardFlightSection flightBundleSection = packageSearchCardBundleSection.getFlightBundleSection();
            EgdsGraphicText productTitle = flightBundleSection != null ? flightBundleSection.getProductTitle() : null;
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(C42759h.m134762p(c18518c.m48517z5(interfaceC3048aMo12172C, i16) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)));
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
            UIGraphicFragment uIGraphicFragment = (productTitle == null || (graphic = productTitle.getGraphic()) == null) ? null : graphic.getUIGraphicFragment();
            interfaceC3048aMo12172C.mo12271u(-1433836316);
            if (uIGraphicFragment != null) {
                m215263g(uIGraphicFragment, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m215268l(null, productTitle, flightBundleSection != null ? flightBundleSection.m64113a() : null, new AbstractC52073a.b(null, EnumC52075c.f208135f, 0, null, 13, null), interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 9, 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68904k.m215273q(packageSearchCardBundleSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m215273q(PackageSearchCardBundleSection packageSearchCardBundleSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215272p(packageSearchCardBundleSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m215274r(final PackageSearchCardBundleSection packageSearchCardBundleSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsGraphicText.Graphic graphic;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-341097626);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(packageSearchCardBundleSection) : interfaceC3048aMo12172C.mo12203Q(packageSearchCardBundleSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-341097626, i15, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.LoadBundleLodgingSection (BundleSection.kt:60)");
            }
            PackageSearchCardLodgingSection lodgingBundleSection = packageSearchCardBundleSection.getLodgingBundleSection();
            EgdsGraphicText productTitle = lodgingBundleSection != null ? lodgingBundleSection.getProductTitle() : null;
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(C42759h.m134762p(c18518c.m48517z5(interfaceC3048aMo12172C, i16) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)));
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
            UIGraphicFragment uIGraphicFragment = (productTitle == null || (graphic = productTitle.getGraphic()) == null) ? null : graphic.getUIGraphicFragment();
            interfaceC3048aMo12172C.mo12271u(241763078);
            if (uIGraphicFragment != null) {
                m215263g(uIGraphicFragment, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m215268l(null, productTitle, lodgingBundleSection != null ? lodgingBundleSection.m64115a() : null, new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 9, 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68904k.m215275s(packageSearchCardBundleSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m215275s(PackageSearchCardBundleSection packageSearchCardBundleSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215274r(packageSearchCardBundleSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final EgdsSpannableText m215276t(EgdsSpannableText egdsSpannableText, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2009948180);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2009948180, i14, -1, "com.eg.shareduicomponents.packages.packageSearch.card.bundle.handleStyledText (BundleSection.kt:156)");
        }
        List<EgdsSpannableText.InlineContent> listM87961d = egdsSpannableText.m87961d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM87961d, 10));
        for (EgdsSpannableText.InlineContent inlineContentM87972b : listM87961d) {
            if (inlineContentM87972b.getEgdsStylizedText() != null) {
                EgdsStylizedText egdsStylizedText = inlineContentM87972b.getEgdsStylizedText();
                inlineContentM87972b = EgdsSpannableText.InlineContent.m87972b(inlineContentM87972b, null, null, null, null, null, null, egdsStylizedText != null ? EgdsStylizedText.m87431b(egdsStylizedText, null, null, null, "font__size__200", 7, null) : null, 63, null);
            }
            arrayList.add(inlineContentM87972b);
        }
        EgdsSpannableText egdsSpannableTextM87958b = EgdsSpannableText.m87958b(egdsSpannableText, null, arrayList, null, 5, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return egdsSpannableTextM87958b;
    }
}
