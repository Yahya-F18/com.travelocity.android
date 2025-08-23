package kotlin;

import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesCuratedTripSummaryFragment;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import tv1.C74219r;

/* compiled from: CuratedTripsSummaryView.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u001a3\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\r¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lac/o2;", "data", "Ln0/i1;", "", "showFullMap", "", "o", "(Landroidx/compose/ui/Modifier;Lac/o2;Ln0/i1;Landroidx/compose/runtime/a;II)V", "q", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "g", "(Lac/o2;Ln0/i1;Landroidx/compose/runtime/a;I)V", "k", "(Lac/o2;Landroidx/compose/runtime/a;I)V", "i", "m", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.u4 */
/* loaded from: classes18.dex */
public final class C69991u4 {
    /* renamed from: g */
    public static final void m218411g(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final InterfaceC53449i1<Boolean> showFullMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(792453626);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(792453626, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsSummaryContainer (CuratedTripsSummaryView.kt:57)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(C3519q2.m15206a(Modifier.INSTANCE, "descriptive_view_content_container"), null, false, 3, null), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1891390408);
            long jM47711l5 = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18516a.f60310a.m47711l5(interfaceC3048aMo12172C, C18516a.f60311b) : ColorKt.Color(4294965721L);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(modifierM7573h, jM47711l5, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM6778d, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48477u5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            int i17 = i15 & 14;
            m218415k(affiliatesCuratedTripSuccessResponseFragment, interfaceC3048aMo12172C, i17);
            m218413i(affiliatesCuratedTripSuccessResponseFragment, interfaceC3048aMo12172C, i17);
            m218417m(affiliatesCuratedTripSuccessResponseFragment, showFullMap, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.t4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69991u4.m218412h(affiliatesCuratedTripSuccessResponseFragment, showFullMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m218412h(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218411g(affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m218413i(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary;
        AffiliatesCuratedTripSummaryFragment affiliatesCuratedTripSummaryFragment;
        List<AffiliatesCuratedTripSummaryFragment.Description> listM1775a;
        AffiliatesCuratedTripSummaryFragment.Description description;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1136185817);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1136185817, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsSummaryDescriptionText (CuratedTripsSummaryView.kt:102)");
            }
            String text = (affiliatesCuratedTripSuccessResponseFragment == null || (summary = affiliatesCuratedTripSuccessResponseFragment.getSummary()) == null || (affiliatesCuratedTripSummaryFragment = summary.getAffiliatesCuratedTripSummaryFragment()) == null || (listM1775a = affiliatesCuratedTripSummaryFragment.m1775a()) == null || (description = listM1775a.get(0)) == null || (affiliatesSpannableText = description.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = listM119443b.get(0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            if (text != null) {
                C18465v0.m46468a(text, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "descriptive_view_description_text"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.q4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69991u4.m218414j(affiliatesCuratedTripSuccessResponseFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m218414j(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218413i(affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m218415k(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesCuratedTripSuccessResponseFragment.Summary summary;
        AffiliatesCuratedTripSummaryFragment affiliatesCuratedTripSummaryFragment;
        List<AffiliatesCuratedTripSummaryFragment.Heading> listM1776b;
        AffiliatesCuratedTripSummaryFragment.Heading heading;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2012528190);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2012528190, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsSummaryHeaderText (CuratedTripsSummaryView.kt:83)");
            }
            String text = (affiliatesCuratedTripSuccessResponseFragment == null || (summary = affiliatesCuratedTripSuccessResponseFragment.getSummary()) == null || (affiliatesCuratedTripSummaryFragment = summary.getAffiliatesCuratedTripSummaryFragment()) == null || (listM1776b = affiliatesCuratedTripSummaryFragment.m1776b()) == null || (heading = listM1776b.get(0)) == null || (affiliatesSpannableText = heading.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = listM119443b.get(0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            if (text != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "descriptive_view_header_text");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46468a(text, new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7352o(C1998d1.m7352o(modifierM15206a, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 7, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.o4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69991u4.m218416l(affiliatesCuratedTripSuccessResponseFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m218416l(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218415k(affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m218417m(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final InterfaceC53449i1<Boolean> showFullMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-737778936);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-737778936, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsSummaryMaps (CuratedTripsSummaryView.kt:123)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "descriptive_view_map_container");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM12843a = C3080h.m12843a(C1998d1.m7352o(modifierM15206a, 0.0f, C42759h.m134762p(C42759h.m134762p(c18518c.m48144E5(interfaceC3048aMo12172C, i16) + c18518c.m48517z5(interfaceC3048aMo12172C, i16)) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)), 0.0f, 0.0f, 13, null), C2329e.m8720d(C42759h.m134762p(16)));
            interfaceC3048aMo12172C.mo12271u(1963050264);
            long jColor = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? ColorKt.Color(4278980124L) : C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(modifierM12843a, jColor, null, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C74219r.m233912r(affiliatesCuratedTripSuccessResponseFragment, showFullMap, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.p4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69991u4.m218418n(affiliatesCuratedTripSuccessResponseFragment, showFullMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m218418n(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218417m(affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218419o(androidx.compose.p019ui.Modifier r8, final ac.AffiliatesCuratedTripSuccessResponseFragment r9, kotlin.InterfaceC53449i1<java.lang.Boolean> r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12, final int r13) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69991u4.m218419o(androidx.compose.ui.Modifier, ac.o2, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m218420p(Modifier modifier, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1 interfaceC53449i1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218419o(modifier, affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m218421q(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1512650774);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1512650774, i15, -1, "com.eg.shareduicomponents.curatedtrips.TopDivider (CuratedTripsSummaryView.kt:42)");
            }
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(modifier, "descriptive_view_top_divider"), 0.0f, 1, null), C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(929597085);
            long jM47598h = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? C18516a.f60310a.m47598h(interfaceC3048aMo12172C, C18516a.f60311b) : ColorKt.Color(4294618880L);
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C1882e.m6778d(modifierM7574i, jM47598h, null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.s4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69991u4.m218422r(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m218422r(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218421q(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
