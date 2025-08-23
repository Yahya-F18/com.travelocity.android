package my1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import hq1.C32718a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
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
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import md0.EnumC46996bm;
import md0.vh1;
import md3.AbstractC52077e;
import p017an.DescriptionDestinationTip;
import p017an.DestinationTip;
import p017an.DestinationTips;
import p017an.DestinationTipsItem;
import p017an.IconDestinationTip;
import p183dn.DestinationRecommendationAnalytics;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p781ym.DestinationGuideExpertTipsQuery;
import pc3.EnumC59868b;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import s72.C68032h;
import s72.C68036l;
import tz2.InterfaceC74590v;

/* compiled from: DestinationExpertTipsComponentContainer.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0003¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aI\u0010$\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\"H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010(\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\tH\u0003¢\u0006\u0004\b(\u0010\r\u001a\u0013\u0010*\u001a\u00020\u0010*\u00020)H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020)H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0019\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020)H\u0002¢\u0006\u0004\b/\u00100\u001a\u0013\u00102\u001a\u000201*\u00020\u0017H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\u000204*\u00020\u0017H\u0002¢\u0006\u0004\b5\u00106\u001a\u0019\u00107\u001a\b\u0012\u0004\u0012\u00020&0\t*\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lym/a$c;", "data", "", "expertTipsDefaultTab", "Lly1/f0;", "externalAnalyticsData", "", "m", "(Lym/a$c;ILly1/f0;Landroidx/compose/runtime/a;II)V", "", "Lan/m$b;", "contentTabToDisplay", "u", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "item", "", "", "headingAlreadyAdded", "w", "(Lan/m$b;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "iconResId", "Lmd0/vh1;", "iconTheme", "Lan/q$a;", "r", "(ILmd0/vh1;Lan/q$a;Landroidx/compose/runtime/a;I)V", "title", "A", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "tabs", "Ln0/i1;", "expertTipsTabIndex", "Landroidx/compose/ui/graphics/Color;", "colorBackground", "Lkotlin/Function1;", "onSelectedTab", "C", "(Ljava/util/List;Ln0/i1;JLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lan/h$c;", "images", "y", "Lym/a$e;", "K", "(Lym/a$e;)Ljava/lang/String;", "Lan/m;", "I", "(Lym/a$e;)Lan/m;", "J", "(Lym/a$e;)Ljava/util/List;", "Lan/t;", "G", "(Lan/q$a;)Lan/t;", "Lan/f;", "F", "(Lan/q$a;)Lan/f;", "H", "(Lan/q$a;)Ljava/util/List;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: my1.n */
/* loaded from: classes18.dex */
public final class C53360n {
    /* renamed from: A */
    public static final void m167197A(final String str, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1779975994);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1779975994, i15, -1, "com.eg.shareduicomponents.destination.expertips.ExpertTipsMainTitle (DestinationExpertTipsComponentContainer.kt:198)");
            }
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18400a1.m45686b(str, gVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "DestinationExpertTipsTitle"), null, true, null, null, 0, interfaceC3048aMo12172C, (i15 & 14) | 24576 | (AbstractC52077e.g.f208222k << 3), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: my1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53360n.m167198B(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m167198B(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m167197A(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d2 A[LOOP:0: B:61:0x00cc->B:63:0x00d2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167199C(final java.util.List<java.lang.String> r16, final kotlin.InterfaceC53449i1<java.lang.Integer> r17, long r18, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: my1.C53360n.m167199C(java.util.List, n0.i1, long, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m167200D(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m167201E(List list, InterfaceC53449i1 interfaceC53449i1, long j14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m167199C(list, interfaceC53449i1, j14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final DescriptionDestinationTip m167202F(DestinationTipsItem.DestinationTip destinationTip) {
        return destinationTip.getDestinationTip().getDescription().getDescriptionDestinationTip();
    }

    /* renamed from: G */
    public static final IconDestinationTip m167203G(DestinationTipsItem.DestinationTip destinationTip) {
        return destinationTip.getDestinationTip().getIcon().getIconDestinationTip();
    }

    /* renamed from: H */
    public static final List<DestinationTip.Image> m167204H(DestinationTipsItem.DestinationTip destinationTip) {
        List<DestinationTip.Image> listM4394c = destinationTip.getDestinationTip().m4394c();
        return listM4394c == null ? C41063f.m123527n() : listM4394c;
    }

    /* renamed from: I */
    public static final DestinationTips m167205I(DestinationGuideExpertTipsQuery.Tip tip) {
        return tip.getDestinationTips();
    }

    /* renamed from: J */
    public static final List<DestinationTips.Item> m167206J(DestinationGuideExpertTipsQuery.Tip tip) {
        return tip.getDestinationTips().m4411c();
    }

    /* renamed from: K */
    public static final String m167207K(DestinationGuideExpertTipsQuery.Tip tip) {
        return m167205I(tip).getCategory();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    @android.annotation.SuppressLint({"MutableCollectionMutableState"})
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m167220m(@org.jetbrains.annotations.NotNull final p781ym.DestinationGuideExpertTipsQuery.DestinationExpertTips r27, int r28, final ly1.ExternalDestinationAnalyticsData r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: my1.C53360n.m167220m(ym.a$c, int, ly1.f0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m167221n(DestinationGuideExpertTipsQuery.DestinationExpertTips destinationExpertTips, int i14, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m167220m(destinationExpertTips, i14, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m167222o(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m167223p(InterfaceC74590v interfaceC74590v, DestinationGuideExpertTipsQuery.DestinationExpertTips destinationExpertTips, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14) {
        C45622e0.m143640A1(interfaceC74590v, destinationExpertTips.m269176b().get(i14).getDestinationTips().getInteraction().getDestinationRecommendationAnalytics(), externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m167224q(DestinationGuideExpertTipsQuery.DestinationExpertTips destinationExpertTips, int i14, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m167220m(destinationExpertTips, i14, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m167225r(int i14, final vh1 vh1Var, final DestinationTipsItem.DestinationTip destinationTip, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        final int i17 = i14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1549509246);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i17) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(vh1Var) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(destinationTip) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1549509246, i16, -1, "com.eg.shareduicomponents.destination.expertips.DestinationExpertTipsIconDescription (DestinationExpertTipsComponentContainer.kt:166)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i18));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i18)), companion2.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1144233804);
            if (i14 != 0) {
                EnumC59868b enumC59868bM213510a = C68032h.m213510a(vh1Var);
                if (enumC59868bM213510a == null) {
                    enumC59868bM213510a = EnumC59868b.f237984f;
                }
                EnumC59868b enumC59868b = enumC59868bM213510a;
                interfaceC3048aMo12172C.mo12271u(-1144225993);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: my1.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53360n.m167226s((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = i14;
                C18472z.m46563a(i17, C77028m.m241495c(companion, (Function1) objMo12199O), false, enumC59868b, null, interfaceC3048aMo12172C, i16 & 14, 20);
            } else {
                i17 = i14;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45686b(m167202F(destinationTip).getText(), AbstractC52077e.s.f208330b, C3519q2.m15206a(companion, "DestinationExpertTipDescription"), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.s.f208339k << 3) | 24960, 232);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            List<DestinationTip.Image> listM167204H = m167204H(destinationTip);
            interfaceC3048aMo12172C.mo12271u(-536400368);
            if (!listM167204H.isEmpty()) {
                m167232y(listM167204H, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: my1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53360n.m167227t(i17, vh1Var, destinationTip, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m167226s(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m167227t(int i14, vh1 vh1Var, DestinationTipsItem.DestinationTip destinationTip, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m167225r(i14, vh1Var, destinationTip, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m167228u(final List<DestinationTips.Item> list, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(404307642);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(404307642, i15, -1, "com.eg.shareduicomponents.destination.expertips.DestinationExpertTipsRenderTabContent (DestinationExpertTipsComponentContainer.kt:105)");
            }
            ArrayList arrayList = new ArrayList();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(923511632);
            if (list != null) {
                for (DestinationTips.Item item : list) {
                    List<DestinationTipsItem.DestinationTip> listM4422a = item.getDestinationTipsItem().m4422a();
                    m167230w(item, arrayList, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12271u(923519086);
                    for (DestinationTipsItem.DestinationTip destinationTip : listM4422a) {
                        IconDestinationTip iconDestinationTipM167203G = m167203G(destinationTip);
                        m167225r(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconDestinationTipM167203G.getToken()), iconDestinationTipM167203G.getSpotLight(), destinationTip, interfaceC3048aMo12172C, 0);
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: my1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53360n.m167229v(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m167229v(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m167228u(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m167230w(final DestinationTips.Item item, final List<String> list, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2071361238);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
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
                C3049b.m12472S(2071361238, i15, -1, "com.eg.shareduicomponents.destination.expertips.DestinationExpertTipsTitleTip (DestinationExpertTipsComponentContainer.kt:144)");
            }
            String name = item.getDestinationTipsItem().getName();
            if (!list.contains(name)) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                list.add(name);
                C18400a1.m45686b(name, AbstractC52077e.h.f208223b, C3519q2.m15206a(companion, "DestinationExpertTipTitleGroup"), null, true, null, null, 0, interfaceC3048aMo12172C, (AbstractC52077e.h.f208232k << 3) | 24960, 232);
                interfaceC3048aMo12172C.mo12244l();
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: my1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53360n.m167231x(item, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m167231x(DestinationTips.Item item, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m167230w(item, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m167232y(final List<DestinationTip.Image> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1348499522);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1348499522, i15, -1, "com.eg.shareduicomponents.destination.expertips.ExpertTipSocketsContainer (DestinationExpertTipsComponentContainer.kt:230)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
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
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48338d2(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(866720763);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Image image = ((DestinationTip.Image) it.next()).getImage();
                EnumC46996bm aspectRatio = image.getAspectRatio();
                String description = image.getDescription();
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.getUrl(), false, null, false, 14, null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                EnumC62199a enumC62199aM96931e = C32718a.m96931e(aspectRatio, null, 1, null);
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C18399a0.m45666b(remote, null, description, new AbstractC62205g.SizeValue(c18518c2.m48444q4(interfaceC3048aMo12172C, i17), c18518c2.m48444q4(interfaceC3048aMo12172C, i17), null), enumC62199aM96931e, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a3, 1572864, 0, 8098);
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: my1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53360n.m167233z(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m167233z(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m167232y(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
