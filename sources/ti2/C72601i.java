package ti2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import q30.UILinkActionFragment;
import qr1.C62963h;
import re.EGDSGraphicFragment;
import re.EGDSMarkFragment;
import re.LoyaltyBlockingScreenButtonFragment;
import re.LoyaltyHeritageBlockingScreenFragment;
import re.UIPrimaryButtonFragment;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: NonDismissibleBanner.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\t\u001a;\u0010\r\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lre/h00;", "data", "Lkotlin/Function0;", "", "onPrimaryButtonClicked", "onPrimaryLinkClicked", "i", "(Lre/h00;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "m", "(Lre/h00;Landroidx/compose/runtime/a;I)V", "s", "Ltz2/v;", "tracking", "o", "(Lre/h00;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ti2.i */
/* loaded from: classes.dex */
public final class C72601i {

    /* compiled from: NonDismissibleBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ti2.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyHeritageBlockingScreenFragment f293233d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f293234e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f293235f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f293236g;

        public a(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function0<Unit> function02) {
            this.f293233d = loyaltyHeritageBlockingScreenFragment;
            this.f293234e = interfaceC74590v;
            this.f293235f = function0;
            this.f293236g = function02;
        }

        /* renamed from: a */
        public final void m228779a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(226454924, i14, -1, "com.eg.shareduicomponents.nondismissablebanner.NonDismissibleBanner.<anonymous> (NonDismissibleBanner.kt:51)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(companion, 0.0f, 1, null), ColorKt.Color(4279056512L), null, 2, null);
            LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment = this.f293233d;
            InterfaceC74590v interfaceC74590v = this.f293234e;
            Function0<Unit> function0 = this.f293235f;
            Function0<Unit> function02 = this.f293236g;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7571f(companion, 0.0f, 1, null), C18518c.f60317a.m48295X4(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048a, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C72601i.m228768m(loyaltyHeritageBlockingScreenFragment, interfaceC3048a, 0);
            C72601i.m228774s(loyaltyHeritageBlockingScreenFragment, interfaceC3048a, 0);
            C72601i.m228770o(loyaltyHeritageBlockingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m228779a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m228764i(@NotNull final LoyaltyHeritageBlockingScreenFragment data, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1392499749);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(539724744);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ti2.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C72601i.m228765j();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(539726120);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ti2.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C72601i.m228766k();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                function02 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1392499749, i16, -1, "com.eg.shareduicomponents.nondismissablebanner.NonDismissibleBanner (NonDismissibleBanner.kt:45)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C9068b.m35798d(true, true, null, C76975c.m241308e(226454924, true, new a(data, tracking, function0, function02), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3126, 4);
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = data.getImpressionEvent().getClientSideImpressionEventAnalytics();
            String referrerId = clientSideImpressionEventAnalytics.getReferrerId();
            String linkName = clientSideImpressionEventAnalytics.getLinkName();
            if (linkName == null) {
                linkName = "";
            }
            C68042r.m213549l(tracking, new ClientSideAnalytics(linkName, referrerId, vr0.f205001h));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function0<Unit> function03 = function0;
        final Function0<Unit> function04 = function02;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ti2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72601i.m228767l(data, function03, function04, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m228765j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m228766k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m228767l(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m228764i(loyaltyHeritageBlockingScreenFragment, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m228768m(final LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-460553185);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyHeritageBlockingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-460553185, i15, -1, "com.eg.shareduicomponents.nondismissablebanner.ShowBrandLogo (NonDismissibleBanner.kt:80)");
            }
            EGDSGraphicFragment.OnMark onMark = loyaltyHeritageBlockingScreenFragment.getBrandLogo().getEGDSGraphicFragment().getOnMark();
            EGDSMarkFragment eGDSMarkFragment = onMark != null ? onMark.getEGDSMarkFragment() : null;
            String id4 = eGDSMarkFragment != null ? eGDSMarkFragment.getId() : null;
            interfaceC3048aMo12172C.mo12271u(-1642819709);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                C18430g0.m45932a(numM195972m.intValue(), C3519q2.m15206a(C2043r1.m7557A(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48428o4(interfaceC3048aMo12172C, C18518c.f60318b)), C42759h.m134762p(247)), "blockingScreenMark"), eGDSMarkFragment.getDescription(), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ti2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72601i.m228769n(loyaltyHeritageBlockingScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m228769n(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228768m(loyaltyHeritageBlockingScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m228770o(final LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment2;
        int i15;
        UILinkActionFragment uILinkActionFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1566221195);
        if ((i14 & 6) == 0) {
            loyaltyHeritageBlockingScreenFragment2 = loyaltyHeritageBlockingScreenFragment;
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyHeritageBlockingScreenFragment2) ? 4 : 2) | i14;
        } else {
            loyaltyHeritageBlockingScreenFragment2 = loyaltyHeritageBlockingScreenFragment;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1566221195, i16, -1, "com.eg.shareduicomponents.nondismissablebanner.ShowCTAs (NonDismissibleBanner.kt:126)");
            }
            UIPrimaryButtonFragment uIPrimaryButtonFragment = loyaltyHeritageBlockingScreenFragment2.getPrimaryButton().getLoyaltyBlockingScreenButtonFragment().getButton().getUIPrimaryButtonFragment();
            String primary = uIPrimaryButtonFragment != null ? uIPrimaryButtonFragment.getPrimary() : null;
            String text = loyaltyHeritageBlockingScreenFragment2.getPrimaryLink().getLoyaltyEgdsStandardLinkFragment().getText();
            String accessibility = loyaltyHeritageBlockingScreenFragment2.getPrimaryLink().getLoyaltyEgdsStandardLinkFragment().getAction().getUILinkActionFragment().getAccessibility();
            LoyaltyBlockingScreenButtonFragment.Action action = loyaltyHeritageBlockingScreenFragment2.getPrimaryButton().getLoyaltyBlockingScreenButtonFragment().getAction();
            UILinkActionFragment.Analytics analytics = (action == null || (uILinkActionFragment = action.getUILinkActionFragment()) == null) ? null : uILinkActionFragment.getAnalytics();
            final UILinkActionFragment.Analytics analytics2 = loyaltyHeritageBlockingScreenFragment2.getPrimaryLink().getLoyaltyEgdsStandardLinkFragment().getAction().getUILinkActionFragment().getAnalytics();
            AbstractC72106j.c cVar = new AbstractC72106j.c(text, EnumC72105i.f289077h, true, false, 0.0f, 0, accessibility == null ? text : accessibility, 56, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "blockingScreenLink");
            interfaceC3048aMo12172C.mo12271u(-1650699706);
            boolean zMo12203Q = ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(analytics2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ti2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72601i.m228773r(function02, interfaceC74590v, analytics2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str = primary;
            final UILinkActionFragment.Analytics analytics3 = analytics;
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48295X4(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), "blockingScreenButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, str == null ? "Click here to go to Expedia" : str, true, false, false, null, 114, null);
            interfaceC3048aMo12172C.mo12271u(-1650672582);
            boolean zMo12203Q2 = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(analytics3);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ti2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C72601i.m228771p(function0, interfaceC74590v, analytics3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a2, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ti2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72601i.m228772q(loyaltyHeritageBlockingScreenFragment, interfaceC74590v, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m228771p(Function0 function0, InterfaceC74590v interfaceC74590v, UILinkActionFragment.Analytics analytics) {
        String referrerId;
        String linkName;
        function0.invoke();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m228772q(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, InterfaceC74590v interfaceC74590v, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228770o(loyaltyHeritageBlockingScreenFragment, interfaceC74590v, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m228773r(Function0 function0, InterfaceC74590v interfaceC74590v, UILinkActionFragment.Analytics analytics) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m228774s(final LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56626699);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyHeritageBlockingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(56626699, i15, -1, "com.eg.shareduicomponents.nondismissablebanner.ShowTexts (NonDismissibleBanner.kt:95)");
            }
            String title = loyaltyHeritageBlockingScreenFragment.getTitle();
            EnumC52076d enumC52076d = EnumC52076d.f208150g;
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            AbstractC52073a.h hVar = new AbstractC52073a.h(enumC52076d, enumC52075c, 0, null, 12, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(title, hVar, C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "blockingScreenTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.h.f208132f << 3, 56);
            C18465v0.m46468a((String) CollectionsKt.m123361v0(loyaltyHeritageBlockingScreenFragment.m200610e()), new AbstractC52073a.e(EnumC52076d.f208149f, enumC52075c, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "blockingScreenSubTitle"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ti2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72601i.m228775t(loyaltyHeritageBlockingScreenFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m228775t(LoyaltyHeritageBlockingScreenFragment loyaltyHeritageBlockingScreenFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m228774s(loyaltyHeritageBlockingScreenFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
