package kf2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoPeekFragment;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kc3;
import md0.sn3;
import md0.tn3;
import md3.AbstractC52077e;
import oc3.ExpandoPeekLink;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qc3.AbstractC62206h;
import qr1.C62963h;
import sy.AboutTheHostContentContainer;
import sy.AboutTheHostContentSection;
import sy.AboutTheHostEGDSAvatar;
import sy.AboutTheHostGraphic;
import sy.AboutTheHostShoppingProductContentStylizedTexts;
import sy.AboutTheHostShoppingProductHeader;
import sy.AboutTheHostSubSection;
import tc3.EnumC72105i;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;

/* compiled from: AboutTheHostProfile.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsy/a;", "hostContent", "", "g", "(Lsy/a;Landroidx/compose/runtime/a;I)V", "Lsy/a0;", "subSection", "j", "(Lsy/a0;Landroidx/compose/runtime/a;I)V", "Lsy/a0$b;", "hostGraphic", "q", "(Lsy/a0$b;Landroidx/compose/runtime/a;I)V", "Lsy/a0$d;", "item", "n", "(Lsy/a0$d;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kf2.k0 */
/* loaded from: classes19.dex */
public final class C40390k0 {

    /* compiled from: AboutTheHostProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kf2.k0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AboutTheHostSubSection f157134d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f157135e;

        public a(AboutTheHostSubSection aboutTheHostSubSection, EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            this.f157134d = aboutTheHostSubSection;
            this.f157135e = egdsExpandoPeekFragment;
        }

        /* renamed from: a */
        public final void m121295a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-198412318, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostSubSection.<anonymous>.<anonymous> (AboutTheHostProfile.kt:140)");
            }
            C40390k0.m121286k(this.f157134d, this.f157135e, false, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121295a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AboutTheHostProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kf2.k0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AboutTheHostSubSection f157136d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoPeekFragment f157137e;

        public b(AboutTheHostSubSection aboutTheHostSubSection, EgdsExpandoPeekFragment egdsExpandoPeekFragment) {
            this.f157136d = aboutTheHostSubSection;
            this.f157137e = egdsExpandoPeekFragment;
        }

        /* renamed from: a */
        public final void m121296a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1855520575, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostSubSection.<anonymous>.<anonymous> (AboutTheHostProfile.kt:143)");
            }
            C40390k0.m121286k(this.f157136d, this.f157137e, true, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121296a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AboutTheHostProfile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kf2.k0$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f157138a;

        static {
            int[] iArr = new int[kc3.values().length];
            try {
                iArr[kc3.f194265h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kc3.f194264g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[kc3.f194266i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f157138a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m121282g(@NotNull final AboutTheHostContentContainer hostContent, InterfaceC3048a interfaceC3048a, final int i14) {
        float fM48144E5;
        float fM48144E52;
        AboutTheHostContentContainer.Content content;
        AboutTheHostContentSection aboutTheHostContentSection;
        Intrinsics.checkNotNullParameter(hostContent, "hostContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1526361845);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(hostContent) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1526361845, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostProfile (AboutTheHostProfile.kt:50)");
            }
            List<AboutTheHostContentContainer.Content> listM219095a = hostContent.m219095a();
            List<AboutTheHostContentSection.SubSection> listM219549d = (listM219095a == null || (content = (AboutTheHostContentContainer.Content) CollectionsKt.firstOrNull(listM219095a)) == null || (aboutTheHostContentSection = content.getAboutTheHostContentSection()) == null) ? null : aboutTheHostContentSection.m219549d();
            List<AboutTheHostContentSection.SubSection> list = listM219549d;
            if (list == null || list.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.e0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40390k0.m121283h(hostContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(Modifier.INSTANCE, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "about the host profile section");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-1350340241);
            int i16 = 0;
            for (Object obj : listM219549d) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                AboutTheHostContentSection.SubSection subSection = (AboutTheHostContentSection.SubSection) obj;
                boolean z14 = subSection.getAboutTheHostSubSection().getExpandoPeek() != null;
                boolean z15 = subSection.getAboutTheHostSubSection().getTitle() != null;
                interfaceC3048aMo12172C.mo12271u(-1350329355);
                if (i16 > 0) {
                    if (z15) {
                        interfaceC3048aMo12172C.mo12271u(-32998731);
                        fM48144E52 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-32997899);
                        fM48144E52 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, fM48144E52), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                m121285j(subSection.getAboutTheHostSubSection(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1350315575);
                if (i16 < C41063f.m123529p(listM219549d)) {
                    if (z14) {
                        interfaceC3048aMo12172C.mo12271u(-32984331);
                        fM48144E5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-32983499);
                        fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C2049t1.m7612a(C2043r1.m7574i(companion2, fM48144E5), interfaceC3048aMo12172C, 0);
                    C18452r.m46347a(C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "about the host profile sub section divider"), interfaceC3048aMo12172C, 6);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: kf2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C40390k0.m121284i(hostContent, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m121283h(AboutTheHostContentContainer aboutTheHostContentContainer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121282g(aboutTheHostContentContainer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m121284i(AboutTheHostContentContainer aboutTheHostContentContainer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121282g(aboutTheHostContentContainer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m121285j(final AboutTheHostSubSection aboutTheHostSubSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(213056184);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(aboutTheHostSubSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(213056184, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostSubSection (AboutTheHostProfile.kt:91)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "about the host profile sub section");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            AboutTheHostSubSection.HostGraphic hostGraphic = aboutTheHostSubSection.getHostGraphic();
            interfaceC3048aMo12172C.mo12271u(463570154);
            if (hostGraphic != null) {
                m121292q(hostGraphic, interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            String title = aboutTheHostSubSection.getTitle();
            String str = !(title == null || title.length() == 0) ? title : null;
            interfaceC3048aMo12172C.mo12271u(463575891);
            if (str == null) {
                i16 = 6;
            } else {
                i16 = 6;
                C18400a1.m45685a(C3519q2.m15206a(companion, "about the host profile sub section title"), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.h.f208232k << 6), 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            AboutTheHostSubSection.ExpandoPeek expandoPeek = aboutTheHostSubSection.getExpandoPeek();
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = expandoPeek != null ? expandoPeek.getEgdsExpandoPeekFragment() : null;
            if (egdsExpandoPeekFragment == null) {
                interfaceC3048aMo12172C.mo12271u(1486865607);
                m121286k(aboutTheHostSubSection, egdsExpandoPeekFragment, true, interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1486956251);
                interfaceC3048aMo12172C.mo12271u(463608432);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion3.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.valueOf(egdsExpandoPeekFragment.getExpanded()), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                interfaceC3048aMo12172C.mo12271u(463613155);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: kf2.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40390k0.m121287l(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18462u.m46435b(zBooleanValue, (Function1) objMo12199O2, new ExpandoPeekLink(EnumC72105i.f289075f, egdsExpandoPeekFragment.getCollapsedLabel(), egdsExpandoPeekFragment.getExpandedLabel(), egdsExpandoPeekFragment.getExpandedAccessibilityText(), egdsExpandoPeekFragment.getCollapsedAccessibilityText()), false, C76975c.m241308e(-198412318, true, new a(aboutTheHostSubSection, egdsExpandoPeekFragment), interfaceC3048aMo12172C, 54), C76975c.m241308e(-1855520575, true, new b(aboutTheHostSubSection, egdsExpandoPeekFragment), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << i16) | 221232, 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40390k0.m121288m(aboutTheHostSubSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final void m121286k(AboutTheHostSubSection aboutTheHostSubSection, EgdsExpandoPeekFragment egdsExpandoPeekFragment, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        List listI1;
        Integer items;
        interfaceC3048a.mo12271u(-1277561527);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1277561527, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostSubSection.<anonymous>.SubSectionItemsSectionReusable (AboutTheHostProfile.kt:113)");
        }
        C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b));
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.getInserting()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        List<AboutTheHostSubSection.Item> listM219103d = aboutTheHostSubSection.m219103d();
        if (listM219103d != null) {
            listI1 = CollectionsKt.m123336i1(listM219103d, z14 ? Integer.MAX_VALUE : (egdsExpandoPeekFragment == null || (items = egdsExpandoPeekFragment.getItems()) == null) ? 1 : items.intValue());
        } else {
            listI1 = null;
        }
        interfaceC3048a.mo12271u(-1284687685);
        if (listI1 != null) {
            Iterator it = listI1.iterator();
            while (it.hasNext()) {
                m121289n((AboutTheHostSubSection.Item) it.next(), interfaceC3048a, 0);
            }
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: l */
    public static final Unit m121287l(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m121288m(AboutTheHostSubSection aboutTheHostSubSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121285j(aboutTheHostSubSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m121289n(final AboutTheHostSubSection.Item item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-962424921);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-962424921, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostSubSectionItem (AboutTheHostProfile.kt:186)");
            }
            AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts = item.getAboutTheHostShoppingProductContentStylizedTexts();
            int i16 = c.f157138a[aboutTheHostShoppingProductContentStylizedTexts.getSubtextPlacement().ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1511951033);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "about the host profile sub section item row");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
                m121290o(aboutTheHostShoppingProductContentStylizedTexts, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2 && i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-921060767);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1512300341);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "about the host profile sub section item column");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                m121290o(aboutTheHostShoppingProductContentStylizedTexts, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40390k0.m121291p(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final void m121290o(AboutTheHostShoppingProductContentStylizedTexts aboutTheHostShoppingProductContentStylizedTexts, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2096354706);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2096354706, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.AboutTheHostSubSectionItem.SubSectionItemReusable (AboutTheHostProfile.kt:190)");
        }
        kc3 subtextPlacement = aboutTheHostShoppingProductContentStylizedTexts.getSubtextPlacement();
        if (aboutTheHostShoppingProductContentStylizedTexts.getShoppingProductTitle() != null) {
            interfaceC3048a.mo12271u(1608596051);
            String str = subtextPlacement == kc3.f194264g ? "400" : "300";
            AboutTheHostShoppingProductHeader aboutTheHostShoppingProductHeader = aboutTheHostShoppingProductContentStylizedTexts.getShoppingProductTitle().getAboutTheHostShoppingProductHeader();
            interfaceC3048a.mo12271u(-86651948);
            if (aboutTheHostShoppingProductHeader != null) {
                C40411z.m121316F(C3519q2.m15206a(Modifier.INSTANCE, "about the host profile sub section item title"), new EgdsStylizedText(aboutTheHostShoppingProductHeader.getText(), sn3.f200935l, tn3.f201664g, str), interfaceC3048a, 6, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            EgdsStylizedText egdsStylizedText = aboutTheHostShoppingProductContentStylizedTexts.getShoppingProductTitle().getEgdsStylizedText();
            if (egdsStylizedText != null) {
                C40411z.m121316F(C3519q2.m15206a(Modifier.INSTANCE, "about the host profile sub section item title"), egdsStylizedText, interfaceC3048a, 6, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1609488200);
            AboutTheHostShoppingProductContentStylizedTexts.Title title = aboutTheHostShoppingProductContentStylizedTexts.getTitle();
            if (title != null) {
                C40411z.m121316F(C3519q2.m15206a(Modifier.INSTANCE, "about the host profile sub section item title"), title.getEgdsStylizedText(), interfaceC3048a, 6, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
        }
        AboutTheHostShoppingProductContentStylizedTexts.Subtext subtext = aboutTheHostShoppingProductContentStylizedTexts.getSubtext();
        if (subtext != null) {
            C40411z.m121316F(C3519q2.m15206a(Modifier.INSTANCE, "about the host profile sub section item text"), subtext.getEgdsStylizedText(), interfaceC3048a, 6, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: p */
    public static final Unit m121291p(AboutTheHostSubSection.Item item, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121289n(item, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m121292q(final AboutTheHostSubSection.HostGraphic hostGraphic, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Image image;
        Image image2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1959016958);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(hostGraphic) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1959016958, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.aboutthehost.HostProfileAvatar (AboutTheHostProfile.kt:151)");
            }
            AboutTheHostEGDSAvatar aboutTheHostEGDSAvatar = hostGraphic.getAboutTheHostGraphic().getAvatar().getAboutTheHostEGDSAvatar();
            AboutTheHostGraphic.Mark mark = hostGraphic.getAboutTheHostGraphic().getMark();
            Mark mark2 = mark != null ? mark.getMark() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, companion2.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "about the host profile avatar image");
            AboutTheHostEGDSAvatar.Image image3 = aboutTheHostEGDSAvatar.getImage();
            String strM120543g = (image3 == null || (image2 = image3.getImage()) == null) ? null : image2.m120543g();
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g == null ? "" : strM120543g, false, null, false, 14, null);
            AboutTheHostEGDSAvatar.Image image4 = aboutTheHostEGDSAvatar.getImage();
            String strM120541e = (image4 == null || (image = image4.getImage()) == null) ? null : image.m120541e();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18407a.m45697b(new AbstractC75423c.b(remote, strM120541e != null ? strM120541e : ""), EnumC75422b.f305397m, modifierM15206a, false, interfaceC3048a2, 432, 8);
            String token = mark2 != null ? mark2.getToken() : null;
            interfaceC3048a2.mo12271u(1321808471);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a2, 0, 1);
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1321809369);
            if (numM195972m != null) {
                C18430g0.m45932a(numM195972m.intValue(), C3519q2.m15206a(c2024l.mo7508d(C2043r1.m7587v(companion, C18518c.f60317a.m48314a2(interfaceC3048a2, C18518c.f60318b)), companion2.m12800c()), "about the host profile avatar mark"), mark2.getDescription(), interfaceC3048a2, 0, 0);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kf2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40390k0.m121293r(hostGraphic, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m121293r(AboutTheHostSubSection.HostGraphic hostGraphic, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121292q(hostGraphic, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
