package oy2;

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
import ca3.C7810a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18441l0;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import dz2.C23728d;
import ez2.C26141b;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o35;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p618te.DynamicCardCompositionFragment;
import p618te.EgdsProgressBar;
import p618te.VacIcon;
import qr1.C62963h;
import s72.C68039o;
import sb3.EnumC68186k;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;
import wy2.C81135b;
import xy2.C84413g;
import xy2.Step;

/* compiled from: DynamicCardComposition.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u0012*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lte/a1;", "src", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lte/a1;Landroidx/compose/runtime/a;I)V", "Lte/a1$e;", "e", "(Lte/a1$e;Landroidx/compose/runtime/a;I)V", "Lte/a1$a;", "badge", "Lvb3/d;", "g", "(Lte/a1$a;)Lvb3/d;", "", "Lvb3/i;", "h", "(Ljava/lang/String;)Lvb3/i;", "Lmd0/o35;", "Lsb3/k;", "i", "(Lmd0/o35;)Lsb3/k;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oy2.g */
/* loaded from: classes2.dex */
public final class C59086g {

    /* compiled from: DynamicCardComposition.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy2.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f234943a;

        static {
            int[] iArr = new int[o35.values().length];
            try {
                iArr[o35.f196800h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o35.f196799g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f234943a = iArr;
        }
    }

    /* renamed from: c */
    public static final void m184962c(final DynamicCardCompositionFragment dynamicCardCompositionFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1020274625);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(dynamicCardCompositionFragment) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1020274625, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.DynamicCardComposition (DynamicCardComposition.kt:35)");
            }
            DynamicCardCompositionFragment.Title title = dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.getTitle() : null;
            interfaceC3048aMo12172C.mo12271u(778834262);
            if (title != null) {
                C81135b.m256553b(null, title, interfaceC3048aMo12172C, 0, 1);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            DynamicCardCompositionFragment.Rating rating = dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.getRating() : null;
            interfaceC3048aMo12172C.mo12271u(778837494);
            if (rating != null) {
                m184964e(rating, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            DynamicCardCompositionFragment.ProgressBar progressBar = dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.getProgressBar() : null;
            interfaceC3048aMo12172C.mo12271u(778839368);
            if (progressBar != null) {
                EgdsProgressBar egdsProgressBar = progressBar.getProgressBar().getEgdsProgressBar();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EGDSProgressBar");
                String title2 = egdsProgressBar.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                String progressDescription = egdsProgressBar.getProgressDescription();
                C18441l0.m46064a(modifierM15206a, title2, progressDescription != null ? progressDescription : "", egdsProgressBar.getPercent() / 100.0f, m184968i(progressBar.getTheme()), egdsProgressBar.getTitle() + ", " + egdsProgressBar.getAccessibilityLabel(), interfaceC3048aMo12172C, 6, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            DynamicCardCompositionFragment.StepIndicator stepIndicator = dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.getStepIndicator() : null;
            interfaceC3048aMo12172C.mo12271u(778855587);
            if (stepIndicator != null) {
                List<DynamicCardCompositionFragment.Step> listM225406b = stepIndicator.m225406b();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM225406b, 10));
                for (DynamicCardCompositionFragment.Step step : listM225406b) {
                    arrayList.add(new Step(step.getPrimary(), step.getSecondary()));
                }
                C84413g.m265612k(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), arrayList, stepIndicator.getActiveStep() - 1, null, null, interfaceC3048aMo12172C, 0, 24);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            DynamicCardCompositionFragment.StarRatingAndDetails starRatingAndDetails = dynamicCardCompositionFragment != null ? dynamicCardCompositionFragment.getStarRatingAndDetails() : null;
            if (starRatingAndDetails != null) {
                C23728d.m69702h(null, starRatingAndDetails, interfaceC3048aMo12172C, 0, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59086g.m184963d(dynamicCardCompositionFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m184963d(DynamicCardCompositionFragment dynamicCardCompositionFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184962c(dynamicCardCompositionFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m184964e(final DynamicCardCompositionFragment.Rating rating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        VacIcon vacIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(709970675);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(rating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(709970675, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.VacRating (DynamicCardComposition.kt:75)");
            }
            if (rating.getBadge() != null) {
                interfaceC3048aMo12172C.mo12271u(-1880535663);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12806i = companion2.m12806i();
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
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
                AbstractC77610d abstractC77610dM184966g = m184966g(rating.getBadge());
                String text = rating.getBadge().getText();
                interfaceC3048aMo12172C.mo12271u(-1735955647);
                DynamicCardCompositionFragment.Graphic graphic = rating.getBadge().getGraphic();
                String id4 = (graphic == null || (vacIcon = graphic.getVacIcon()) == null) ? null : vacIcon.getId();
                interfaceC3048aMo12172C.mo12271u(-1735954809);
                Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC79166b.a aVar = numM195972m != null ? new AbstractC79166b.a(numM195972m.intValue(), null, null, 6, null) : null;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C7810a.m32195a(abstractC77610dM184966g, null, text, aVar, rating.getBadge().getAccessibility(), interfaceC3048a2, AbstractC77610d.f316499b | (AbstractC79166b.a.f326108e << 9), 2);
                Modifier modifierM7352o = C1998d1.m7352o(companion, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048a2.mo12271u(287527838);
                String primary = rating.getPrimary();
                if (primary != null && primary.length() != 0) {
                    C18465v0.m46468a(rating.getPrimary(), new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a2;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(287536000);
                String secondary = rating.getSecondary();
                if (secondary != null && secondary.length() != 0) {
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C18465v0.m46468a(rating.getSecondary(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.b.f208126f << 3, 60);
                    interfaceC3048a2 = interfaceC3048a3;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                rating.getRating();
                interfaceC3048a2.mo12271u(-1879453639);
                if (C26141b.m77482e(rating.getIcon())) {
                    interfaceC3048a2.mo12271u(-1879419508);
                    C26141b.m77479b(rating, interfaceC3048a2, i15 & 14);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-1879374062);
                    C18445n0.m46170a((float) rating.getRating(), null, false, null, interfaceC3048a2, 0, 14);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59086g.m184965f(rating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m184965f(DynamicCardCompositionFragment.Rating rating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184964e(rating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final AbstractC77610d m184966g(DynamicCardCompositionFragment.Badge badge) {
        EnumC77615i enumC77615iM184967h;
        if (!Intrinsics.m123810e(badge.get__typename(), "EGDSStandardBadge")) {
            return new AbstractC77610d.Standard(EnumC77615i.f316550k, EnumC77608b.f316457k);
        }
        String theme = badge.getTheme();
        if (theme == null || (enumC77615iM184967h = m184967h(theme)) == null) {
            enumC77615iM184967h = EnumC77615i.f316550k;
        }
        return new AbstractC77610d.Standard(enumC77615iM184967h, C68039o.m213521a(badge.getSize(), EnumC77608b.f316457k));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: h */
    public static final EnumC77615i m184967h(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -290659282:
                if (lowerCase.equals("featured")) {
                    return EnumC77615i.f316547h;
                }
                break;
            case 3237038:
                if (lowerCase.equals("info")) {
                    return EnumC77615i.f316546g;
                }
                break;
            case 93997959:
                if (lowerCase.equals("brand")) {
                    return EnumC77615i.f316548i;
                }
                break;
            case 747805177:
                if (lowerCase.equals("positive")) {
                    return EnumC77615i.f316550k;
                }
                break;
            case 1124446108:
                if (lowerCase.equals("warning")) {
                    return EnumC77615i.f316549j;
                }
                break;
            case 1189352828:
                if (lowerCase.equals("emphasis")) {
                    return EnumC77615i.f316545f;
                }
                break;
            case 1312628413:
                if (lowerCase.equals("standard")) {
                    return EnumC77615i.f316544e;
                }
                break;
        }
        return EnumC77615i.f316544e;
    }

    /* renamed from: i */
    public static final EnumC68186k m184968i(o35 o35Var) {
        int i14 = o35Var == null ? -1 : a.f234943a[o35Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC68186k.f272787g : EnumC68186k.f272785e : EnumC68186k.f272786f;
    }
}
