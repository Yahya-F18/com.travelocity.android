package uu1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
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
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ge.EgdsInlineLink;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45279l;
import md0.pa0;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qc3.AbstractC62205g;
import qc3.EnumC62201c;
import qq1.C62938s;
import re.CreditCardApplicationBenefit;
import re.CreditCardPlainText;
import vu1.C78376g0;
import vu1.C78396q0;
import vu1.EnumC78360a;

/* compiled from: BenefitsSectionContent.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ag\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\t2\u0016\u0010\r\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a=\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001ai\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00162\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/nj;", "data", "Lkotlin/Function2;", "Lke/s3;", "Lmd0/pa0;", "", "onApplyClick", "Lkotlin/Function1;", "onLinkClick", "", "Lcom/eg/shareduicomponents/creditcard/presentation/composables/pillarpage/common/ReferrerId;", "onTrackEvent", "g", "(Landroidx/compose/ui/Modifier;Lre/nj;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/np;", "title", "Lge/y4;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "l", "(Landroidx/compose/ui/Modifier;Lre/np;Lge/y4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lre/nj$g;", OTUXParamsKeys.OT_UX_LINKS, "Lre/nj$a;", "button", "Lre/nj$f;", "disclaimer", "j", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lre/nj$a;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uu1.g */
/* loaded from: classes18.dex */
public final class C76456g {
    /* renamed from: g */
    public static final void m239574g(Modifier modifier, @NotNull final CreditCardApplicationBenefit data, @NotNull final Function2<? super UiLinkAction, ? super pa0, Unit> onApplyClick, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, @NotNull final Function1<? super String, Unit> onTrackEvent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        Intrinsics.checkNotNullParameter(onTrackEvent, "onTrackEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-854349903);
        int i17 = i15 & 1;
        if (i17 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onApplyClick) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTrackEvent) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-854349903, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.benefits.BenefitsSectionContent (BenefitsSectionContent.kt:50)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(modifier4, "pillarPageBenefit"), null, false, 3, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G);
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
            interfaceC3048aMo12172C.mo12271u(-207630634);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            int i18 = i16;
            C78396q0.m246258c(null, data.getBackgroundImage().getImage(), data.getCardImage().getImage(), EnumC62201c.f247587e, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), C42759h.m134762p(400), C42759h.m134762p(266), interfaceC3048a2, 1772544, 1);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion3, c18518c.m48477u5(interfaceC3048a2, i19), c18518c.m48501x5(interfaceC3048a2, i19));
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48501x5(interfaceC3048a2, i19)), companion.m12804g(), interfaceC3048a2, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7349l);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            int i24 = i18 & 7168;
            Modifier modifier5 = modifier4;
            m239579l(null, data.getTitle().getCreditCardPlainText(), data.getCardFeeLink().getEgdsInlineLink(), onLinkClick, interfaceC3048a2, i24, 1);
            interfaceC3048a2.mo12271u(-1521497363);
            Iterator<T> it = data.m201903c().iterator();
            while (it.hasNext()) {
                C78376g0.m246150C(null, ((CreditCardApplicationBenefit.BenefitDetail) it.next()).getCreditCardApplicationBenefitDetail(), EnumC78360a.f320980f, onLinkClick, onTrackEvent, interfaceC3048a2, i24 | 384 | (57344 & i18), 1);
            }
            interfaceC3048a2.mo12262r();
            List<CreditCardApplicationBenefit.Link> listM201908h = data.m201908h();
            CreditCardApplicationBenefit.ApplyButton applyButton = data.getApplyButton();
            List<CreditCardApplicationBenefit.Disclaimer> listM201907g = data.m201907g();
            interfaceC3048a2.mo12271u(-1521480949);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(data) | ((i18 & 896) == 256);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uu1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76456g.m239575h(onApplyClick, data, (UiLinkAction) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            m239577j(null, listM201908h, applyButton, listM201907g, (Function1) objMo12199O, onLinkClick, interfaceC3048a2, (i18 << 6) & 458752, 1);
            interfaceC3048a2.mo12244l();
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76456g.m239576i(modifier3, data, onApplyClick, onLinkClick, onTrackEvent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m239575h(Function2 function2, CreditCardApplicationBenefit creditCardApplicationBenefit, UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, creditCardApplicationBenefit.getCardType());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m239576i(Modifier modifier, CreditCardApplicationBenefit creditCardApplicationBenefit, Function2 function2, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239574g(modifier, creditCardApplicationBenefit, function2, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bf  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m239577j(androidx.compose.p019ui.Modifier r18, final java.util.List<re.CreditCardApplicationBenefit.Link> r19, re.CreditCardApplicationBenefit.ApplyButton r20, final java.util.List<re.CreditCardApplicationBenefit.Disclaimer> r21, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uu1.C76456g.m239577j(androidx.compose.ui.Modifier, java.util.List, re.nj$a, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m239578k(Modifier modifier, List list, CreditCardApplicationBenefit.ApplyButton applyButton, List list2, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239577j(modifier, list, applyButton, list2, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m239579l(Modifier modifier, CreditCardPlainText creditCardPlainText, final EgdsInlineLink egdsInlineLink, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        CreditCardPlainText creditCardPlainText2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1383314244);
        int i17 = i15 & 1;
        if (i17 != 0) {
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
            creditCardPlainText2 = creditCardPlainText;
        } else {
            creditCardPlainText2 = creditCardPlainText;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(creditCardPlainText2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1383314244, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.benefits.TopContent (BenefitsSectionContent.kt:107)");
            }
            final UiLinkAction uiLinkAction = egdsInlineLink.getLinkAction().getUiLinkAction();
            Modifier modifierM7573h = C2043r1.m7573h(modifier4, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "pillarPageBenefitDetailTitle");
            AbstractC52077e.e eVar = AbstractC52077e.e.f208193b;
            EGDSTypographyAttributes eGDSTypographyAttributesM142998a = C45279l.m142998a(creditCardPlainText2.getText(), true);
            String accessibility = creditCardPlainText2.getAccessibility();
            if (accessibility == null) {
                accessibility = creditCardPlainText2.getText();
            }
            C18400a1.m45685a(modifierM15206a, EGDSTypographyAttributes.m46565b(eGDSTypographyAttributesM142998a, null, accessibility, false, null, null, 0, 61, null), eVar, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | 6 | (AbstractC52077e.e.f208202k << 6), 0);
            interfaceC3048aMo12172C.mo12271u(-791822063);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) | interfaceC3048aMo12172C.mo12203Q(uiLinkAction);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uu1.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76456g.m239581n(egdsInlineLink, uiLinkAction, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion2, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-791811568);
            boolean zMo12203Q2 = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(uiLinkAction);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: uu1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76456g.m239580m(function1, uiLinkAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            C62938s.m195917d(egdsInlineLink, (Function0) objMo12199O2, modifierM241495c, interfaceC3048aMo12172C, (i16 >> 6) & 14, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final CreditCardPlainText creditCardPlainText3 = creditCardPlainText2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uu1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76456g.m239582o(modifier3, creditCardPlainText3, egdsInlineLink, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m239580m(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(uiLinkAction);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m239581n(EgdsInlineLink egdsInlineLink, UiLinkAction uiLinkAction, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "pillarPageBenefitDetailSubtitle");
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(egdsInlineLink.getText(), null, null, 6, null));
        String accessibility = uiLinkAction.getAccessibility();
        if (accessibility == null) {
            accessibility = egdsInlineLink.getText();
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m239582o(Modifier modifier, CreditCardPlainText creditCardPlainText, EgdsInlineLink egdsInlineLink, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239579l(modifier, creditCardPlainText, egdsInlineLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
