package wu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CreditCardFAQSectionQuery;
import p724x1.C81400d;
import qq1.C62931l;
import re.CreditCardApplicationTextField;
import wu1.C80942s;

/* compiled from: FAQExpandoList.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aE\u0010\t\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lwb/a0$e;", "expandoList", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "", "onItemExpanded", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lnc3/a;", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "", "expanded", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wu1.s */
/* loaded from: classes18.dex */
public final class C80942s {

    /* compiled from: FAQExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wu1.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f334363d;

        /* renamed from: e */
        public final /* synthetic */ EgdsExpandoListItemFragment f334364e;

        public a(String str, EgdsExpandoListItemFragment egdsExpandoListItemFragment) {
            this.f334363d = str;
            this.f334364e = egdsExpandoListItemFragment;
        }

        /* renamed from: h */
        public static final Unit m256098h(String str, EgdsExpandoListItemFragment egdsExpandoListItemFragment, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            C77035t.m241666u0(clearAndSetSemantics, "pillarPageFAQSectionHeading");
            C77035t.m241670w0(clearAndSetSemantics, new C81400d(egdsExpandoListItemFragment.getCollapsedLabel(), null, null, 6, null));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256099g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(642442739, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.faq.toExpandoListItems.<anonymous>.<anonymous> (FAQExpandoList.kt:59)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-793629243);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f334363d) | interfaceC3048a.mo12203Q(this.f334364e);
            final String str = this.f334363d;
            final EgdsExpandoListItemFragment egdsExpandoListItemFragment = this.f334364e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wu1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C80942s.a.m256098h(str, egdsExpandoListItemFragment, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62931l.m195906b(C1998d1.m7352o(C77028m.m241495c(companion, (Function1) objMo12199O), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 7, null), new EgdsHeading(this.f334364e.getCollapsedLabel(), um0.f202305l), null, null, 0, interfaceC3048a, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256099g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FAQExpandoList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wu1.s$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardFAQSectionQuery.Content f334365d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f334366e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CreditCardFAQSectionQuery.Content content, Function1<? super UiLinkAction, Unit> function1) {
            this.f334365d = content;
            this.f334366e = function1;
        }

        /* renamed from: h */
        public static final Unit m256101h(Function1 function1, UiLinkAction uiLinkAction) {
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            function1.invoke(uiLinkAction);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256102g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2099437196, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.faq.toExpandoListItems.<anonymous>.<anonymous> (FAQExpandoList.kt:74)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 6, null);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48136D5(interfaceC3048a, i15));
            CreditCardFAQSectionQuery.Content content = this.f334365d;
            final Function1<UiLinkAction, Unit> function1 = this.f334366e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            interfaceC3048a.mo12271u(-1707094235);
            for (CreditCardFAQSectionQuery.Content1 content1 : content.m248173b()) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "pillarPageFAQExpandableTextContent");
                CreditCardApplicationTextField creditCardApplicationTextField = content1.getCreditCardApplicationTextField();
                interfaceC3048a.mo12271u(47060323);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: wu1.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C80942s.b.m256101h(function1, (UiLinkAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C80938o.m256083f(modifierM15206a, creditCardApplicationTextField, (Function1) objMo12199O, interfaceC3048a, 6, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256102g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m256091c(@NotNull final List<CreditCardFAQSectionQuery.Content> expandoList, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, @NotNull final Function1<? super String, Unit> onItemExpanded, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(expandoList, "expandoList");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        Intrinsics.checkNotNullParameter(onItemExpanded, "onItemExpanded");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(178395432);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(expandoList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemExpanded) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(178395432, i15, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.faq.FAQExpandoList (FAQExpandoList.kt:32)");
            }
            C18460t.m46397a(m256093e(expandoList, onLinkClick, onItemExpanded, interfaceC3048aMo12172C, i15 & 1022), null, false, false, false, interfaceC3048aMo12172C, 3456, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wu1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80942s.m256092d(expandoList, onLinkClick, onItemExpanded, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m256092d(List list, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256091c(list, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final List<EGDSExpandoListItem> m256093e(List<CreditCardFAQSectionQuery.Content> list, Function1<? super UiLinkAction, Unit> function1, final Function1<? super String, Unit> function12, InterfaceC3048a interfaceC3048a, int i14) {
        String collapsedLabel;
        interfaceC3048a.mo12271u(-1903746641);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1903746641, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.faq.toExpandoListItems (FAQExpandoList.kt:44)");
        }
        List<CreditCardFAQSectionQuery.Content> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (CreditCardFAQSectionQuery.Content content : list2) {
            final EgdsExpandoListItemFragment egdsExpandoListItemFragment = content.getExpandoListItem().getEgdsExpandoListItemFragment();
            interfaceC3048a.mo12271u(816837202);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(egdsExpandoListItemFragment.getExpanded()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            if (m256094f(interfaceC53449i1)) {
                CreditCardFAQSectionQuery.Accessibility accessibility = content.getAccessibility();
                if (accessibility == null || (collapsedLabel = accessibility.getExpandedAccessibility()) == null) {
                    collapsedLabel = content.getExpandoListItem().getEgdsExpandoListItemFragment().getExpandedLabel();
                }
            } else {
                CreditCardFAQSectionQuery.Accessibility accessibility2 = content.getAccessibility();
                if (accessibility2 == null || (collapsedLabel = accessibility2.getCollapsedAccessibility()) == null) {
                    collapsedLabel = content.getExpandoListItem().getEgdsExpandoListItemFragment().getCollapsedLabel();
                }
            }
            boolean z14 = true;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(642442739, true, new a(collapsedLabel, egdsExpandoListItemFragment), interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-2099437196, true, new b(content, function1), interfaceC3048a, 54);
            boolean zM256094f = m256094f(interfaceC53449i1);
            interfaceC3048a.mo12271u(816905183);
            if ((((i14 & 896) ^ 384) <= 256 || !interfaceC3048a.mo12268t(function12)) && (i14 & 384) != 256) {
                z14 = false;
            }
            boolean zMo12203Q = z14 | interfaceC3048a.mo12203Q(egdsExpandoListItemFragment);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: wu1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C80942s.m256096h(function12, egdsExpandoListItemFragment, interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            arrayList.add(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM256094f, (Function1) objMo12199O2));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: f */
    public static final boolean m256094f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m256095g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final Unit m256096h(Function1 function1, EgdsExpandoListItemFragment egdsExpandoListItemFragment, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m256095g(interfaceC53449i1, z14);
        if (m256094f(interfaceC53449i1)) {
            function1.invoke(egdsExpandoListItemFragment.getCollapsedLabel());
        }
        return Unit.f159932a;
    }
}
