package kotlin;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import eo2.C25310c1;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import ho2.C32547d;
import ho2.C32551h;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.um0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p331j0.C35855b;
import p374k8.C38858c;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p479oj.RewardsTierTripElementsFooterSectionFragment;
import p479oj.RewardsTripElementsHeaderFragment;
import p479oj.RewardsTripElementsSheetFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import wp1.C80145a;

/* compiled from: TierElementsSheetV2.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001f²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Loj/y5;", "rewardsTripElementsSheetFragment", "Ltz2/v;", "tracking", "", "A", "(Loj/y5;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/q;", "j", "(Landroidx/compose/foundation/layout/q;Loj/y5;Landroidx/compose/runtime/a;I)V", "q", "(Loj/y5;Landroidx/compose/runtime/a;I)V", "s", "Loj/y5$a;", "footerSection", "l", "(Landroidx/compose/foundation/layout/q;Loj/y5$a;Landroidx/compose/runtime/a;I)V", "Loj/n5;", "header", "", "", "footerNotes", "n", "(Loj/n5;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Ltz2/u;", "telemetry", "C", "(Ltz2/v;Ltz2/u;Loj/y5;)V", "", "tripElementsSectionHeight", "tierProgressionSectionHeight", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: go2.k */
/* loaded from: classes2.dex */
public final class C30512k {
    /* renamed from: A */
    public static final void m91021A(@NotNull final RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(rewardsTripElementsSheetFragment, "rewardsTripElementsSheetFragment");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1069789643);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsSheetFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1069789643, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.TripElementsSheetV2 (TierElementsSheetV2.kt:49)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            RewardsTripElementsSheetFragment.Header header = rewardsTripElementsSheetFragment.getHeader();
            if ((header != null ? header.getRewardsTripElementsHeaderFragment() : null) != null) {
                m91023C(tracking, interfaceC74589u, rewardsTripElementsSheetFragment);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
                m91033j(C2044s.f10280a, rewardsTripElementsSheetFragment, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: go2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30512k.m91022B(rewardsTripElementsSheetFragment, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m91022B(RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91021A(rewardsTripElementsSheetFragment, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m91023C(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment) {
        RewardsTripElementsSheetFragment.ImpressionAnalytics impressionAnalytics = rewardsTripElementsSheetFragment.getImpressionAnalytics();
        ClickstreamAnalyticsData clickstreamAnalyticsData = impressionAnalytics != null ? impressionAnalytics.getClickstreamAnalyticsData() : null;
        if (clickstreamAnalyticsData != null) {
            C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
        }
    }

    /* renamed from: j */
    public static final void m91033j(final InterfaceC2039q interfaceC2039q, final RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        RewardsTierTripElementsFooterSectionFragment rewardsTierTripElementsFooterSectionFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(414389302);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsSheetFragment) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(414389302, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.Content (TierElementsSheetV2.kt:69)");
            }
            boolean zM123810e = Intrinsics.m123810e(C35855b.m107215b(interfaceC3048aMo12172C, 0).getWindowSizeClass().getWindowWidthSizeClass(), C38858c.f150329c);
            RewardsTripElementsSheetFragment.Header header = rewardsTripElementsSheetFragment.getHeader();
            RewardsTripElementsHeaderFragment rewardsTripElementsHeaderFragment = header != null ? header.getRewardsTripElementsHeaderFragment() : null;
            RewardsTripElementsSheetFragment.FooterSection footerSection = rewardsTripElementsSheetFragment.getFooterSection();
            List<String> listM180175a = (footerSection == null || (rewardsTierTripElementsFooterSectionFragment = footerSection.getRewardsTierTripElementsFooterSectionFragment()) == null) ? null : rewardsTierTripElementsFooterSectionFragment.m180175a();
            if (listM180175a == null) {
                listM180175a = C41063f.m123527n();
            }
            interfaceC3048aMo12172C.mo12271u(-983843911);
            if (rewardsTripElementsHeaderFragment != null) {
                m91037n(rewardsTripElementsHeaderFragment, listM180175a, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-983842154);
            if ((rewardsTripElementsHeaderFragment != null ? rewardsTripElementsHeaderFragment.m180454a() : null) != null) {
                C25310c1.m75094k(rewardsTripElementsHeaderFragment.m180454a(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (zM123810e) {
                interfaceC3048aMo12172C.mo12271u(-434111508);
                m91040q(rewardsTripElementsSheetFragment, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-434228471);
                m91042s(rewardsTripElementsSheetFragment, interfaceC3048aMo12172C, (i15 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(-983831221);
            if (rewardsTripElementsSheetFragment.getFooterSection() != null) {
                m91035l(interfaceC2039q, rewardsTripElementsSheetFragment.getFooterSection(), interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: go2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30512k.m91034k(interfaceC2039q, rewardsTripElementsSheetFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m91034k(InterfaceC2039q interfaceC2039q, RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91033j(interfaceC2039q, rewardsTripElementsSheetFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m91035l(final InterfaceC2039q interfaceC2039q, final RewardsTripElementsSheetFragment.FooterSection footerSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1943900265);
        if ((i14 & 48) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(footerSection) ? 32 : 16) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 17) == 16 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1943900265, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.Footer (TierElementsSheetV2.kt:161)");
            }
            Iterator<String> it = footerSection.getRewardsTierTripElementsFooterSectionFragment().m180175a().iterator();
            while (it.hasNext()) {
                C18465v0.m46468a(it.next(), new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99530f(), null, 11, null), C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "RewardsTripElementsFooterNote"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: go2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30512k.m91036m(interfaceC2039q, footerSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m91036m(InterfaceC2039q interfaceC2039q, RewardsTripElementsSheetFragment.FooterSection footerSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91035l(interfaceC2039q, footerSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m91037n(final RewardsTripElementsHeaderFragment rewardsTripElementsHeaderFragment, final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsStylizedText egdsStylizedText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(831898491);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsHeaderFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(831898491, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.SheetHeader (TierElementsSheetV2.kt:179)");
            }
            String title = rewardsTripElementsHeaderFragment.getTitle();
            RewardsTripElementsHeaderFragment.Subtitle subtitle = rewardsTripElementsHeaderFragment.getSubtitle();
            final String text = (subtitle == null || (egdsStylizedText = subtitle.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            interfaceC3048aMo12172C.mo12271u(543794173);
            if (title != null) {
                C62931l.m195906b(null, new EgdsHeading(title, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 29);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(543801130);
            if (text != null) {
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                Modifier modifierM6657c = FocusableKt.m6657c(companion, false, null, 3, null);
                interfaceC3048aMo12172C.mo12271u(-504305092);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(text) | interfaceC3048aMo12172C.mo12203Q(list);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: go2.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30512k.m91038o(text, list, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text, cVar, C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: go2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30512k.m91039p(rewardsTripElementsHeaderFragment, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m91038o(String str, List list, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str + " " + list);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m91039p(RewardsTripElementsHeaderFragment rewardsTripElementsHeaderFragment, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91037n(rewardsTripElementsHeaderFragment, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m91040q(final RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-962527531);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsSheetFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-962527531, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.TripElementAndTierProgressionSection (TierElementsSheetV2.kt:103)");
            }
            RewardsTripElementsSheetFragment.TripElementsSection tripElementsSection = rewardsTripElementsSheetFragment.getTripElementsSection();
            interfaceC3048aMo12172C.mo12271u(-1718553888);
            if (tripElementsSection != null) {
                C32551h.m96396h(tripElementsSection, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            RewardsTripElementsSheetFragment.TierProgressionDescriptionSection tierProgressionDescriptionSection = rewardsTripElementsSheetFragment.getTierProgressionDescriptionSection();
            if (tierProgressionDescriptionSection != null) {
                C32547d.m96383f(tierProgressionDescriptionSection, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 48, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: go2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30512k.m91041r(rewardsTripElementsSheetFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m91041r(RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91040q(rewardsTripElementsSheetFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m91042s(final RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1827410469);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsSheetFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1827410469, i15, -1, "com.eg.shareduicomponents.rewardsactivity.tierprogression.TripElementAndTierProgressionSectionRow (TierElementsSheetV2.kt:116)");
            }
            interfaceC3048aMo12172C.mo12271u(-1316812161);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1316809793);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int iM123969g = C41123b.m123969g(m91049z(interfaceC53434f1), m91044u(interfaceC53434f12));
            float fMo6764w = iM123969g > 0 ? ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6764w(iM123969g) : C42759h.INSTANCE.m134772c();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(companion2, 0.0f, 1, null), fMo6764w), "TripElementsAndTierProgressionSectionRow");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            RewardsTripElementsSheetFragment.TripElementsSection tripElementsSection = rewardsTripElementsSheetFragment.getTripElementsSection();
            interfaceC3048aMo12172C.mo12271u(1339815259);
            if (tripElementsSection == null) {
                obj = null;
            } else {
                obj = null;
                Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
                interfaceC3048aMo12172C.mo12271u(2121930555);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: go2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C30512k.m91046w(interfaceC53434f1, (C42769r) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C32551h.m96396h(tripElementsSection, C2043r1.m7569d(C3351x0.m14163a(modifierM7538e, (Function1) objMo12199O3), 0.0f, 1, null), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            RewardsTripElementsSheetFragment.TierProgressionDescriptionSection tierProgressionDescriptionSection = rewardsTripElementsSheetFragment.getTierProgressionDescriptionSection();
            interfaceC3048aMo12172C.mo12271u(1339827937);
            if (tierProgressionDescriptionSection != null) {
                Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null);
                interfaceC3048aMo12172C.mo12271u(2121943326);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: go2.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C30512k.m91047x(interfaceC53434f12, (C42769r) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C32547d.m96383f(tierProgressionDescriptionSection, C2043r1.m7569d(C3351x0.m14163a(modifierM7538e2, (Function1) objMo12199O4), 0.0f, 1, obj), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: go2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C30512k.m91048y(rewardsTripElementsSheetFragment, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final void m91043t(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: u */
    public static final int m91044u(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: v */
    public static final void m91045v(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: w */
    public static final Unit m91046w(InterfaceC53434f1 interfaceC53434f1, C42769r c42769r) {
        m91043t(interfaceC53434f1, C42769r.m134845f(c42769r.getPackedValue()));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m91047x(InterfaceC53434f1 interfaceC53434f1, C42769r c42769r) {
        m91045v(interfaceC53434f1, C42769r.m134845f(c42769r.getPackedValue()));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m91048y(RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m91042s(rewardsTripElementsSheetFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final int m91049z(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }
}
