package kotlin;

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
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesExpandoTextActionFragment;
import p378kc.AffiliatesInlineLink;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesOutwardLinkAction;
import p378kc.AffiliatesSpannableExpandoTextFragment;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesVideoContentGuidelinesFragment;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: AffiliateUploadVideoGuidelines.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0005\u001a\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0019\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"", "Lkc/dv$b;", "guidelines", "", "l", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lkc/dv$a;", "footer", "j", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "title", Defaults.ABLY_VERSION_PARAM, "(ILjava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkc/no$c;", "expandContent", "t", "(Ljava/util/List;ILandroidx/compose/runtime/a;I)V", "Lkc/to;", "inlineContent", "", "isVideoContentGuideline", "Landroidx/compose/ui/Modifier;", "modifier", "p", "(Lkc/to;Ljava/lang/Boolean;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lkc/lk;", "action", "Ltz2/v;", "tracking", "x", "(Lkc/lk;Ljava/lang/Boolean;Ltz2/v;)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.p0 */
/* loaded from: classes18.dex */
public final class C65565p0 {

    /* compiled from: AffiliateUploadVideoGuidelines.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.p0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f262687d;

        /* renamed from: e */
        public final /* synthetic */ String f262688e;

        public a(int i14, String str) {
            this.f262687d = i14;
            this.f262688e = str;
        }

        /* renamed from: a */
        public final void m205107a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-867887256, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoGuidelines.<anonymous>.<anonymous> (AffiliateUploadVideoGuidelines.kt:55)");
            }
            C65565p0.m205104v(this.f262687d, this.f262688e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205107a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliateUploadVideoGuidelines.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rj1.p0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesSpannableExpandoTextFragment.ExpandedText> f262689d;

        /* renamed from: e */
        public final /* synthetic */ int f262690e;

        public b(List<AffiliatesSpannableExpandoTextFragment.ExpandedText> list, int i14) {
            this.f262689d = list;
            this.f262690e = i14;
        }

        /* renamed from: a */
        public final void m205108a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(357778537, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoGuidelines.<anonymous>.<anonymous> (AffiliateUploadVideoGuidelines.kt:56)");
            }
            C65565p0.m205102t(this.f262689d, this.f262690e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m205108a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m205092j(final List<AffiliatesVideoContentGuidelinesFragment.Footer> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-575647141);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-575647141, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoFooter (AffiliateUploadVideoGuidelines.kt:89)");
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m205098p(((AffiliatesVideoContentGuidelinesFragment.Footer) it.next()).getAffiliatesSpannableText(), null, C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoFooter"), interfaceC3048aMo12172C, 384, 2);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65565p0.m205093k(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m205093k(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205092j(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m205094l(final List<AffiliatesVideoContentGuidelinesFragment.Guideline> list, InterfaceC3048a interfaceC3048a, final int i14) {
        List listM123527n;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-970718525);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-970718525, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliateUploadVideoGuidelines (AffiliateUploadVideoGuidelines.kt:41)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final int i16 = 0;
            final int size = list != null ? list.size() : 0;
            Object[] objArr = {Integer.valueOf(size)};
            interfaceC3048aMo12172C.mo12271u(1631095525);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(size);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65565p0.m205096n(size);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final List list2 = (List) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 6);
            if (list == null) {
                listM123527n = null;
            } else {
                List<AffiliatesVideoContentGuidelinesFragment.Guideline> list3 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                for (Object obj : list3) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    final AffiliatesVideoContentGuidelinesFragment.Guideline guideline = (AffiliatesVideoContentGuidelinesFragment.Guideline) obj;
                    boolean zBooleanValue = ((Boolean) ((InterfaceC53449i1) list2.get(i16)).getValue()).booleanValue();
                    String collapsedLabel = guideline.getAffiliatesSpannableExpandoTextFragment().getTextControl().getEgdsExpandoPeekFragment().getCollapsedLabel();
                    List<AffiliatesSpannableExpandoTextFragment.ExpandedText> listM118661c = guideline.getAffiliatesSpannableExpandoTextFragment().m118661c();
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-867887256, true, new a(i16, collapsedLabel), interfaceC3048aMo12172C, 54);
                    InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(357778537, true, new b(listM118661c, i16), interfaceC3048aMo12172C, 54);
                    interfaceC3048aMo12172C.mo12271u(-1117629535);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list2) | interfaceC3048aMo12172C.mo12283y(i16) | interfaceC3048aMo12172C.mo12203Q(guideline) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: rj1.h0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C65565p0.m205097o(list2, i16, guideline, interfaceC74590vM234673a, ((Boolean) obj2).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zBooleanValue, (Function1) objMo12199O2));
                    i16 = i17;
                }
                listM123527n = arrayList;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            C18460t.m46397a(listM123527n, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), false, false, false, interfaceC3048aMo12172C, 3456, 16);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C65565p0.m205095m(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m205095m(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205094l(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final List m205096n(int i14) {
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(C53513x2.m167685f(Boolean.FALSE, null, 2, null));
        }
        return arrayList;
    }

    /* renamed from: o */
    public static final Unit m205097o(List list, int i14, AffiliatesVideoContentGuidelinesFragment.Guideline guideline, InterfaceC74590v interfaceC74590v, boolean z14) {
        AffiliatesExpandoTextActionFragment.Analytic analytic;
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent;
        AffiliatesExpandoTextActionFragment.Analytic analytic2;
        AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2;
        ((InterfaceC53449i1) list.get(i14)).setValue(Boolean.valueOf(!((Boolean) ((InterfaceC53449i1) list.get(i14)).getValue()).booleanValue()));
        if (((Boolean) ((InterfaceC53449i1) list.get(i14)).getValue()).booleanValue()) {
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment = guideline.getAffiliatesSpannableExpandoTextFragment().getExpandAction().getAffiliatesExpandoTextActionFragment();
            if (affiliatesExpandoTextActionFragment != null && (analytic2 = (AffiliatesExpandoTextActionFragment.Analytic) CollectionsKt.firstOrNull(affiliatesExpandoTextActionFragment.m79411a())) != null && (affiliatesInteractionAnalyticEvent2 = analytic2.getAffiliatesInteractionAnalyticEvent()) != null) {
                C75879b.m237857v(interfaceC74590v, affiliatesInteractionAnalyticEvent2);
            }
        } else {
            AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment2 = guideline.getAffiliatesSpannableExpandoTextFragment().getCollapseAction().getAffiliatesExpandoTextActionFragment();
            if (affiliatesExpandoTextActionFragment2 != null && (analytic = (AffiliatesExpandoTextActionFragment.Analytic) CollectionsKt.firstOrNull(affiliatesExpandoTextActionFragment2.m79411a())) != null && (affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent()) != null) {
                C75879b.m237832o(interfaceC74590v, affiliatesInteractionAnalyticEvent);
            }
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0217  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205098p(final p378kc.AffiliatesSpannableText r24, java.lang.Boolean r25, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C65565p0.m205098p(kc.to, java.lang.Boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m205099q(AffiliatesInlineLink affiliatesInlineLink, InterfaceC53449i1 interfaceC53449i1, Boolean bool, InterfaceC74590v interfaceC74590v) {
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = affiliatesInlineLink.getAction().getAffiliatesOutwardLinkAction();
        if (affiliatesOutwardLinkAction != null) {
            interfaceC53449i1.setValue(affiliatesOutwardLinkAction.getUrl());
            m205106x(affiliatesOutwardLinkAction, bool, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m205100r(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue("");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m205101s(AffiliatesSpannableText affiliatesSpannableText, Boolean bool, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205098p(affiliatesSpannableText, bool, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m205102t(@NotNull final List<AffiliatesSpannableExpandoTextFragment.ExpandedText> expandContent, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(expandContent, "expandContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-951872807);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(expandContent) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-951872807, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.GuidelineContent (AffiliateUploadVideoGuidelines.kt:114)");
            }
            boolean z14 = i14 == 0;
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
            interfaceC3048aMo12172C.mo12271u(578350459);
            Iterator<T> it = expandContent.iterator();
            while (it.hasNext()) {
                m205098p(((AffiliatesSpannableExpandoTextFragment.ExpandedText) it.next()).getAffiliatesSpannableText(), Boolean.valueOf(z14), C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoGuidelineContent" + i14), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65565p0.m205103u(expandContent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m205103u(List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205102t(list, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m205104v(final int i14, @NotNull final String title, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(676612811);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(title) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(676612811, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.GuidelineTitle (AffiliateUploadVideoGuidelines.kt:102)");
            }
            C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoGuidelineItem" + i14), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65565p0.m205105w(i14, title, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m205105w(int i14, String str, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205104v(i14, str, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m205106x(AffiliatesOutwardLinkAction affiliatesOutwardLinkAction, Boolean bool, InterfaceC74590v interfaceC74590v) {
        if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
            AffiliatesOutwardLinkAction.Analytic analytic = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(affiliatesOutwardLinkAction.m118372a());
            if (analytic == null || analytic.getAffiliatesInteractionAnalyticEvent() == null) {
                return;
            }
            C75879b.m237844r(interfaceC74590v, affiliatesOutwardLinkAction);
            return;
        }
        AffiliatesOutwardLinkAction.Analytic analytic2 = (AffiliatesOutwardLinkAction.Analytic) CollectionsKt.firstOrNull(affiliatesOutwardLinkAction.m118372a());
        if (analytic2 == null || analytic2.getAffiliatesInteractionAnalyticEvent() == null) {
            return;
        }
        C75879b.m237698A(interfaceC74590v, affiliatesOutwardLinkAction);
    }
}
