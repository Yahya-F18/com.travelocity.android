package uh1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import qq1.C62942w;
import rz2.C66903q;
import s72.C68042r;
import th1.LXFaqItem;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LXFaqExpandoList.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b²\u0006\u000e\u0010\u0007\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lth1/b;", "faqList", "Lnc3/a;", "b", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ljava/util/List;", "", "expanded", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uh1.h */
/* loaded from: classes18.dex */
public final class C75637h {

    /* compiled from: LXFaqExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uh1.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f306390d;

        public a(String str) {
            this.f306390d = str;
        }

        /* renamed from: a */
        public final void m236993a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1463047255, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.lXFaqExpandoList.<anonymous>.<anonymous> (LXFaqExpandoList.kt:28)");
            }
            String str = this.f306390d;
            if (str == null) {
                str = "";
            }
            C18465v0.m46468a(str, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236993a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXFaqExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uh1.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsPlainText f306391d;

        public b(EgdsPlainText egdsPlainText) {
            this.f306391d = egdsPlainText;
        }

        /* renamed from: a */
        public final void m236994a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1824997352, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.lXFaqExpandoList.<anonymous>.<anonymous> (LXFaqExpandoList.kt:36)");
            }
            EgdsPlainText egdsPlainText = this.f306391d;
            if (egdsPlainText != null) {
                C62942w.m195928b(egdsPlainText, null, 0, 0, null, interfaceC3048a, 0, 30);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m236994a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final List<EGDSExpandoListItem> m236989b(@NotNull List<LXFaqItem> faqList, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(faqList, "faqList");
        interfaceC3048a.mo12271u(-1596616497);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1596616497, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.faq.presentation.lXFaqExpandoList (LXFaqExpandoList.kt:19)");
        }
        List<LXFaqItem> list = faqList;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (final LXFaqItem lXFaqItem : list) {
            EgdsExpandoListItemFragment question = lXFaqItem.getQuestion();
            String collapsedLabel = question != null ? question.getCollapsedLabel() : null;
            EgdsPlainText answer = lXFaqItem.getAnswer();
            interfaceC3048a.mo12271u(-1403944525);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            boolean zM236990c = m236990c(interfaceC53449i1);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1463047255, true, new a(collapsedLabel), interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-1824997352, true, new b(answer), interfaceC3048a, 54);
            interfaceC3048a.mo12271u(-1403925414);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(lXFaqItem) | interfaceC3048a.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: uh1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C75637h.m236992e(lXFaqItem, interfaceC53449i1, tracking, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM236990c, (Function1) objMo12199O2));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: c */
    public static final boolean m236990c(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: d */
    public static final void m236991d(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: e */
    public static final Unit m236992e(LXFaqItem lXFaqItem, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, boolean z14) {
        EgdsExpandoListItemFragment.CollapseAnalytics collapseAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        EgdsExpandoListItemFragment.ExpandAnalytics expandAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        if (m236990c(interfaceC53449i1)) {
            EgdsExpandoListItemFragment question = lXFaqItem.getQuestion();
            if (question != null && (collapseAnalytics = question.getCollapseAnalytics()) != null && (clientSideAnalytics = collapseAnalytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            }
        } else {
            EgdsExpandoListItemFragment question2 = lXFaqItem.getQuestion();
            if (question2 != null && (expandAnalytics = question2.getExpandAnalytics()) != null && (clientSideAnalytics2 = expandAnalytics.getClientSideAnalytics()) != null) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
            }
        }
        m236991d(interfaceC53449i1, z14);
        return Unit.f159932a;
    }
}
