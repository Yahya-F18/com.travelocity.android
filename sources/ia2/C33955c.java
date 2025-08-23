package ia2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import ge.EgdsStandardLink;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l92.C43319j;
import md0.um0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBenefitDialogContent;
import qq1.C62915c0;
import qq1.C62931l;
import s92.C68096f;
import tz2.InterfaceC74590v;
import x92.C81883m;

/* compiled from: PostPurchaseBenefitDialogContent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lku/k0;", "insurtechBenefitDialogContent", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "", "", "onLinkClicked", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lku/k0;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ia2.c */
/* loaded from: classes19.dex */
public final class C33955c {

    /* compiled from: PostPurchaseBenefitDialogContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ia2.c$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f128806d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "PostPurchaseBenefitDialogContent$lambda$14$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f128806d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C33955c.m101031d(this.f128806d);
        }
    }

    /* renamed from: c */
    public static final void m101030c(@NotNull final InsurtechBenefitDialogContent insurtechBenefitDialogContent, final InterfaceC74590v interfaceC74590v, @NotNull final Function1<? super String, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        InterfaceC3048a.Companion companion2;
        int i16;
        C18518c c18518c;
        final InterfaceC53449i1 interfaceC53449i1;
        int i17;
        Intrinsics.checkNotNullParameter(insurtechBenefitDialogContent, "insurtechBenefitDialogContent");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-596731552);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechBenefitDialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        int i18 = i15;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-596731552, i18, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PostPurchaseBenefitDialogContent (PostPurchaseBenefitDialogContent.kt:35)");
            }
            interfaceC3048aMo12172C.mo12271u(1372356682);
            C20520z c20520z = new C20520z();
            int i19 = C20520z.f70476c;
            c20520z.m59846d(interfaceC3048aMo12172C, i19);
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion3, "Post Purchase Benefit dialog");
            C18518c c18518c2 = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c2.m48112A5(interfaceC3048aMo12172C, i24));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-735120296);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion5.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-735114115);
            String heading = insurtechBenefitDialogContent.getBenefitSection().getInsurtechBenefitSection().getHeading();
            interfaceC3048aMo12172C.mo12271u(-735113297);
            if (heading == null) {
                interfaceC53449i1 = interfaceC53449i12;
                companion2 = companion5;
                i16 = i19;
                companion = companion3;
                c18518c = c18518c2;
                i17 = i24;
            } else {
                companion = companion3;
                companion2 = companion5;
                i16 = i19;
                c18518c = c18518c2;
                interfaceC53449i1 = interfaceC53449i12;
                i17 = i24;
                C62931l.m195906b(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i24), 7, null), new EgdsHeading(heading, null), null, um0.f202306m, 0, interfaceC3048aMo12172C, 3072, 20);
            }
            interfaceC3048aMo12172C.mo12262r();
            C81883m.m259292F(insurtechBenefitDialogContent.getBenefitSection().getInsurtechBenefitSection(), true, interfaceC3048aMo12172C, 48, 0);
            C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i17), 7, null), 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            InsurtechBenefitDialogContent.Link link = insurtechBenefitDialogContent.getLink();
            interfaceC3048aMo12172C.mo12271u(-735094953);
            if (link != null) {
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 7, null);
                EgdsStandardLink egdsStandardLink = link.getEgdsStandardLink();
                interfaceC3048aMo12172C.mo12271u(11647948);
                boolean zMo12203Q = ((i18 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(insurtechBenefitDialogContent) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ia2.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33955c.m101032e(insurtechBenefitDialogContent, interfaceC74590v, onLinkClicked, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62915c0.m195844f(egdsStandardLink, (Function0) objMo12199O2, modifierM7352o, 0.0f, null, interfaceC3048aMo12172C, 0, 24);
            }
            interfaceC3048aMo12172C.mo12262r();
            String disclaimer = insurtechBenefitDialogContent.getDisclaimer();
            interfaceC3048aMo12172C.mo12271u(-735071903);
            if (disclaimer != null) {
                C18400a1.m45685a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 7, null), new EGDSTypographyAttributes(disclaimer, null, true, null, null, 0, 58, null), AbstractC52077e.s.f208330b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.s.f208339k << 6), 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            String strM101033f = m101033f(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-735060511);
            if (strM101033f != null) {
                interfaceC3048aMo12172C.mo12271u(-787860156);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new a(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C68096f.m213731o(strM101033f, c20520z, (Function0) ((KFunction) objMo12199O3), interfaceC3048aMo12172C, (i16 << 3) | 384);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ia2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33955c.m101035h(insurtechBenefitDialogContent, interfaceC74590v, onLinkClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final void m101031d(InterfaceC53449i1<String> interfaceC53449i1) {
        m101034g(interfaceC53449i1, null);
    }

    /* renamed from: e */
    public static final Unit m101032e(InsurtechBenefitDialogContent insurtechBenefitDialogContent, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        UiLinkAction.Resource resource;
        Uri uri;
        HttpURI httpURI;
        UiLinkAction.Analytics analytics;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        InsurtechBenefitDialogContent.Link link = insurtechBenefitDialogContent.getLink();
        String value = null;
        UiLinkAction uiLinkAction = (link == null || (egdsStandardLink = link.getEgdsStandardLink()) == null || (linkAction = egdsStandardLink.getLinkAction()) == null) ? null : linkAction.getUiLinkAction();
        if (interfaceC74590v != null) {
            C43319j.m136619c((uiLinkAction == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics(), interfaceC74590v, null, 2, null);
        }
        if (uiLinkAction != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null && (httpURI = uri.getHttpURI()) != null) {
            value = httpURI.getValue();
        }
        if (value != null) {
            m101034g(interfaceC53449i1, value);
            function1.invoke(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final String m101033f(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g */
    public static final void m101034g(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: h */
    public static final Unit m101035h(InsurtechBenefitDialogContent insurtechBenefitDialogContent, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101030c(insurtechBenefitDialogContent, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
