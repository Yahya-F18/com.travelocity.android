package kv1;

import android.content.res.Resources;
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
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.C42204m;
import lt1.C45280m;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.CreditCardRewardsBenefitsQuery;
import p724x1.C81400d;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62931l;
import re.CreditCardApplicationTextField;
import re.CreditCardExpandableText;
import re.CreditCardThemedImage;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import su1.C69748f0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: RewardsBenefitsList.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00102\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001b²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lwb/f0$b;", "benefitsList", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", "i", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "item", "k", "(Landroidx/compose/ui/Modifier;Ltz2/v;Lwb/f0$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lre/eo;", "Lnc3/a;", "q", "(Lre/eo;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lnc3/a;", PhoneLaunchActivity.TAG, "(Lre/eo;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "isExpanded", "", "title", "titleAccessibility", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kv1.m */
/* loaded from: classes18.dex */
public final class C42204m {

    /* compiled from: RewardsBenefitsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kv1.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<CreditCardRewardsBenefitsQuery.Content> f167425d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f167426e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f167427f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<CreditCardRewardsBenefitsQuery.Content> list, InterfaceC74590v interfaceC74590v, Function1<? super UiLinkAction, Unit> function1) {
            this.f167425d = list;
            this.f167426e = interfaceC74590v;
            this.f167427f = function1;
        }

        /* renamed from: a */
        public final void m132925a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1257781964, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.RewardsBenefitsList.<anonymous> (RewardsBenefitsList.kt:65)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            List<CreditCardRewardsBenefitsQuery.Content> list = this.f167425d;
            InterfaceC74590v interfaceC74590v = this.f167426e;
            Function1<UiLinkAction, Unit> function1 = this.f167427f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1701987554);
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                C42204m.m132913k(C1998d1.m7352o(companion2, c18518c.m48163H0(interfaceC3048a, i17), 0.0f, c18518c.m48163H0(interfaceC3048a, i17), c18518c.m48163H0(interfaceC3048a, i17), 2, null), interfaceC74590v2, (CreditCardRewardsBenefitsQuery.Content) obj, function1, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12271u(-1701968577);
                if (i15 != C41063f.m123529p(list)) {
                    C18452r.m46347a(C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048a, 6);
                }
                interfaceC3048a.mo12262r();
                interfaceC74590v = interfaceC74590v2;
                i15 = i16;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m132925a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsBenefitsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kv1.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<String> f167428d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<String> f167429e;

        public b(InterfaceC53426d3<String> interfaceC53426d3, InterfaceC53426d3<String> interfaceC53426d32) {
            this.f167428d = interfaceC53426d3;
            this.f167429e = interfaceC53426d32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m132927h(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241666u0(clearAndSetSemantics, "rewardsBenefitsListItemHeading");
            C77035t.m241670w0(clearAndSetSemantics, new C81400d(C42204m.m132922t(interfaceC53426d3), null, null, 6, null));
            C77035t.m241632d0(clearAndSetSemantics, C42204m.m132923u(interfaceC53426d32));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m132928g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(7094759, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.rewardsBenefitsExpandoListItem.<anonymous> (RewardsBenefitsList.kt:140)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1850570521);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f167428d) | interfaceC3048a.mo12268t(this.f167429e);
            final InterfaceC53426d3<String> interfaceC53426d3 = this.f167428d;
            final InterfaceC53426d3<String> interfaceC53426d32 = this.f167429e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kv1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42204m.b.m132927h(interfaceC53426d3, interfaceC53426d32, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62931l.m195906b(C77028m.m241495c(companion, (Function1) objMo12199O), new EgdsHeading(C42204m.m132922t(this.f167428d), um0.f202306m), null, null, 0, interfaceC3048a, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m132928g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsBenefitsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kv1.m$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardExpandableText f167430d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f167431e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CreditCardExpandableText creditCardExpandableText, Function1<? super UiLinkAction, Unit> function1) {
            this.f167430d = creditCardExpandableText;
            this.f167431e = function1;
        }

        /* renamed from: a */
        public final void m132929a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1479373352, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.rewardsBenefitsExpandoListItem.<anonymous> (RewardsBenefitsList.kt:153)");
            }
            C42204m.m132908f(this.f167430d, this.f167431e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m132929a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m132908f(final CreditCardExpandableText creditCardExpandableText, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1309883876);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(creditCardExpandableText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1309883876, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.RewardsBenefitsExpandoContent (RewardsBenefitsList.kt:166)");
            }
            InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12808k, interfaceC3048aMo12172C, 48);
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
            interfaceC3048aMo12172C.mo12271u(-1973371999);
            List<CreditCardExpandableText.Content> listM200174c = creditCardExpandableText.m200174c();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM200174c, 10));
            Iterator<T> it = listM200174c.iterator();
            while (it.hasNext()) {
                arrayList.add(((CreditCardExpandableText.Content) it.next()).getCreditCardApplicationTextField());
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C69748f0.m217782e(C3519q2.m15206a(Modifier.INSTANCE, "rewardsBenefitsListItemContent"), (CreditCardApplicationTextField) it4.next(), null, function1, interfaceC3048aMo12172C, ((i16 << 6) & 7168) | 6, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            CreditCardExpandableText.BrandImage brandImage = creditCardExpandableText.getBrandImage();
            CreditCardThemedImage creditCardThemedImage = brandImage != null ? brandImage.getCreditCardThemedImage() : null;
            interfaceC3048aMo12172C.mo12271u(-1973362025);
            Image imageM143002a = creditCardThemedImage == null ? null : C45280m.m143002a(creditCardThemedImage, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1973361158);
            if (imageM143002a != null) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1446279063);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: kv1.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C42204m.m132909g((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18399a0.m45666b(new AbstractC62206h.Remote(imageM143002a.m120543g(), false, null, false, 12, null), C2043r1.m7574i(C77028m.m241495c(companion3, (Function1) objMo12199O), C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b)), imageM143002a.m120541e(), new AbstractC62205g.FillMaxHeight(0.0f, 1, null), EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8096);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kv1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42204m.m132910h(creditCardExpandableText, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m132909g(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        C77035t.m241666u0(clearAndSetSemantics, "rewardsBenefitsListItemBrandImage");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m132910h(CreditCardExpandableText creditCardExpandableText, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m132908f(creditCardExpandableText, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m132911i(Modifier modifier, @NotNull final List<CreditCardRewardsBenefitsQuery.Content> benefitsList, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(benefitsList, "benefitsList");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1240929117);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(benefitsList) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1240929117, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.RewardsBenefitsList (RewardsBenefitsList.kt:55)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-1257781964, true, new a(benefitsList, ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking(), onLinkClick), interfaceC3048aMo12172C, 54)), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(modifier3, "rewardsBenefitsList"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kv1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42204m.m132912j(modifier3, benefitsList, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m132912j(Modifier modifier, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m132911i(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m132913k(Modifier modifier, final InterfaceC74590v interfaceC74590v, CreditCardRewardsBenefitsQuery.Content content, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        CreditCardRewardsBenefitsQuery.Content content2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(528726684);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            content2 = content;
        } else {
            content2 = content;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(content2) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(528726684, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.RewardsBenefitsListItem (RewardsBenefitsList.kt:96)");
            }
            CreditCardExpandableText creditCardExpandableText = content2.getCreditCardExpandableText();
            if (creditCardExpandableText != null) {
                C18460t.m46397a(C41062e.m123518e(m132919q(creditCardExpandableText, interfaceC74590v, function1, interfaceC3048aMo12172C, (i16 & 112) | ((i16 >> 3) & 896))), C3519q2.m15206a(modifier, "rewardsBenefitsListItem"), false, false, false, interfaceC3048aMo12172C, 3456, 16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final CreditCardRewardsBenefitsQuery.Content content3 = content2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kv1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42204m.m132914l(modifier2, interfaceC74590v, content3, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m132914l(Modifier modifier, InterfaceC74590v interfaceC74590v, CreditCardRewardsBenefitsQuery.Content content, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m132913k(modifier, interfaceC74590v, content, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[PHI: r3
  0x006b: PHI (r3v10 java.lang.String) = (r3v1 java.lang.String), (r3v11 java.lang.String) binds: [B:23:0x0077, B:17:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final nc3.EGDSExpandoListItem m132919q(re.CreditCardExpandableText r7, final tz2.InterfaceC74590v r8, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r9, androidx.compose.runtime.InterfaceC3048a r10, int r11) {
        /*
            r0 = -330638006(0xffffffffec4add4a, float:-9.809921E26)
            r10.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.benefits.rewardsBenefitsExpandoListItem (RewardsBenefitsList.kt:118)"
            androidx.compose.runtime.C3049b.m12472S(r0, r11, r1, r2)
        L12:
            re.eo$d r11 = r7.getExpandoListItem()
            ge.i3 r11 = r11.getEgdsExpandoListItemFragment()
            r0 = -1915810747(0xffffffff8dcf0c45, float:-1.2760314E-30)
            r10.mo12271u(r0)
            java.lang.Object r0 = r10.mo12199O()
            androidx.compose.runtime.a$a r1 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r2 = r1.m12453a()
            r3 = 0
            if (r0 != r2) goto L3d
            boolean r0 = r11.getExpanded()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2 = 2
            n0.i1 r0 = kotlin.C53493s2.m167624k(r0, r3, r2, r3)
            r10.mo12187I(r0)
        L3d:
            n0.i1 r0 = (kotlin.InterfaceC53449i1) r0
            r10.mo12262r()
            boolean r2 = m132920r(r0)
            if (r2 == 0) goto L4d
            java.lang.String r2 = r11.getExpandedLabel()
            goto L51
        L4d:
            java.lang.String r2 = r11.getCollapsedLabel()
        L51:
            r4 = 0
            n0.d3 r2 = kotlin.C53493s2.m167631r(r2, r10, r4)
            boolean r5 = m132920r(r0)
            java.lang.String r6 = ""
            if (r5 == 0) goto L6d
            re.eo$a r5 = r7.getAccessibility()
            if (r5 == 0) goto L68
            java.lang.String r3 = r5.getExpandedAccessibility()
        L68:
            if (r3 != 0) goto L6b
            goto L79
        L6b:
            r6 = r3
            goto L79
        L6d:
            re.eo$a r5 = r7.getAccessibility()
            if (r5 == 0) goto L77
            java.lang.String r3 = r5.getCollapsedAccessibility()
        L77:
            if (r3 != 0) goto L6b
        L79:
            n0.d3 r3 = kotlin.C53493s2.m167631r(r6, r10, r4)
            boolean r4 = m132920r(r0)
            kv1.m$b r5 = new kv1.m$b
            r5.<init>(r2, r3)
            r2 = 7094759(0x6c41e7, float:9.941875E-39)
            r3 = 1
            r6 = 54
            v0.a r2 = p658v0.C76975c.m241308e(r2, r3, r5, r10, r6)
            kv1.m$c r5 = new kv1.m$c
            r5.<init>(r7, r9)
            r7 = 1479373352(0x582d7228, float:7.6282324E14)
            v0.a r7 = p658v0.C76975c.m241308e(r7, r3, r5, r10, r6)
            r9 = -1915796148(0xffffffff8dcf454c, float:-1.2774043E-30)
            r10.mo12271u(r9)
            boolean r9 = r10.mo12203Q(r11)
            boolean r3 = r10.mo12203Q(r8)
            r9 = r9 | r3
            java.lang.Object r3 = r10.mo12199O()
            if (r9 != 0) goto Lb7
            java.lang.Object r9 = r1.m12453a()
            if (r3 != r9) goto Lbf
        Lb7:
            kv1.j r3 = new kv1.j
            r3.<init>()
            r10.mo12187I(r3)
        Lbf:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r10.mo12262r()
            nc3.a r8 = new nc3.a
            r8.<init>(r2, r7, r4, r3)
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto Ld2
            androidx.compose.runtime.C3049b.m12471R()
        Ld2:
            r10.mo12262r()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kv1.C42204m.m132919q(re.eo, tz2.v, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):nc3.a");
    }

    /* renamed from: r */
    public static final boolean m132920r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m132921s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final String m132922t(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: u */
    public static final String m132923u(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: v */
    public static final Unit m132924v(EgdsExpandoListItemFragment egdsExpandoListItemFragment, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        ClientSideAnalytics clientSideAnalytics = null;
        if (z14) {
            EgdsExpandoListItemFragment.ExpandAnalytics expandAnalytics = egdsExpandoListItemFragment.getExpandAnalytics();
            if (expandAnalytics != null) {
                clientSideAnalytics = expandAnalytics.getClientSideAnalytics();
            }
        } else {
            EgdsExpandoListItemFragment.CollapseAnalytics collapseAnalytics = egdsExpandoListItemFragment.getCollapseAnalytics();
            if (collapseAnalytics != null) {
                clientSideAnalytics = collapseAnalytics.getClientSideAnalytics();
            }
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        m132921s(interfaceC53449i1, z14);
        return Unit.f159932a;
    }
}
