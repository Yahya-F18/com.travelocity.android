package eo2;

import androidx.compose.foundation.BorderKt;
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
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ke.ClickstreamAnalyticsData;
import kotlin.C20520z;
import kotlin.C30512k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pt0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nc3.EGDSExpandoListItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p331j0.C35855b;
import p374k8.C38858c;
import p479oj.EGDSExpandoCardFragment;
import p479oj.RewardsTripElementsSheetFragment;
import p479oj.TierProgressionContentFragment;
import p479oj.TripProgressionUITertiaryButtonFragment;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wp1.C80145a;
import za3.C87005e;

/* compiled from: LoyaltyTierProgressionItems.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u001a\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006 ²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Loj/i6$e;", "benefitsDetails", "Lkotlin/Function1;", "", "", "onClick", "k", "(Loj/i6$e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "s", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Loj/b7;", "uITertiaryButtonFragment", "Loj/y5;", "rewardsTripElementsSheetFragment", "Lke/d;", "openAnalytics", "closeAnalytics", "Ltz2/v;", "tracking", "u", "(Loj/b7;Loj/y5;Lke/d;Lke/d;Ltz2/v;Landroidx/compose/runtime/a;I)V", "analytics", "Ltz2/u;", "telemetry", "F", "(Lke/d;Ltz2/v;Ltz2/u;)V", "", "expanded", "headerTitle", "showCenteredSheet", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eo2.q */
/* loaded from: classes2.dex */
public final class C25337q {

    /* compiled from: LoyaltyTierProgressionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eo2.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSExpandoCardFragment f91338d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f91339e;

        public a(EGDSExpandoCardFragment eGDSExpandoCardFragment, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f91338d = eGDSExpandoCardFragment;
            this.f91339e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m75226a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(902325688, i14, -1, "com.eg.shareduicomponents.rewardsactivity.BenefitsExpandable.<anonymous>.<anonymous>.<anonymous> (LoyaltyTierProgressionItems.kt:77)");
            }
            C25337q.m75218s(C25337q.m75215p(this.f91339e), this.f91338d.getSubtitle(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75226a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyTierProgressionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.q$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TierProgressionContentFragment.OnLoyaltyTierBenefitsDetails f91340d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f91341e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f91342f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TierProgressionContentFragment.OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f91340d = onLoyaltyTierBenefitsDetails;
            this.f91341e = function1;
            this.f91342f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m75227a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(598468153, i14, -1, "com.eg.shareduicomponents.rewardsactivity.BenefitsExpandable.<anonymous>.<anonymous>.<anonymous> (LoyaltyTierProgressionItems.kt:80)");
            }
            TierProgressionContentFragment.OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails = this.f91340d;
            Function1<String, Unit> function1 = this.f91341e;
            InterfaceC74590v interfaceC74590v = this.f91342f;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C25311d.m75117f(onLoyaltyTierBenefitsDetails.m180331d(), function1, interfaceC74590v, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75227a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyTierProgressionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eo2.q$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RewardsTripElementsSheetFragment f91343d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f91344e;

        public c(RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, InterfaceC74590v interfaceC74590v) {
            this.f91343d = rewardsTripElementsSheetFragment;
            this.f91344e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m75228a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1881898553, i14, -1, "com.eg.shareduicomponents.rewardsactivity.ElementsSheetLink.<anonymous>.<anonymous>.<anonymous> (LoyaltyTierProgressionItems.kt:200)");
            }
            C30512k.m91021A(this.f91343d, this.f91344e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75228a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyTierProgressionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eo2.q$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RewardsTripElementsSheetFragment f91345d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f91346e;

        public d(RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, InterfaceC74590v interfaceC74590v) {
            this.f91345d = rewardsTripElementsSheetFragment;
            this.f91346e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m75229a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1759882662, i14, -1, "com.eg.shareduicomponents.rewardsactivity.ElementsSheetLink.<anonymous> (LoyaltyTierProgressionItems.kt:222)");
            }
            C30512k.m91021A(this.f91345d, this.f91346e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75229a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m75194A(ClickstreamAnalyticsData clickstreamAnalyticsData, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1) {
        m75199F(clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u);
        m75223x(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m75195B(ClickstreamAnalyticsData clickstreamAnalyticsData, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1) {
        m75199F(clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u);
        m75223x(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m75196C(TripProgressionUITertiaryButtonFragment tripProgressionUITertiaryButtonFragment, RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, ClickstreamAnalyticsData clickstreamAnalyticsData, ClickstreamAnalyticsData clickstreamAnalyticsData2, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75220u(tripProgressionUITertiaryButtonFragment, rewardsTripElementsSheetFragment, clickstreamAnalyticsData, clickstreamAnalyticsData2, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m75199F(ClickstreamAnalyticsData clickstreamAnalyticsData, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        if (clickstreamAnalyticsData != null) {
            C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
        }
    }

    /* renamed from: k */
    public static final void m75210k(final TierProgressionContentFragment.OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails, @NotNull final Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TierProgressionContentFragment.Expando expando;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1408978520);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onLoyaltyTierBenefitsDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1408978520, i15, -1, "com.eg.shareduicomponents.rewardsactivity.BenefitsExpandable (LoyaltyTierProgressionItems.kt:54)");
            }
            final EGDSExpandoCardFragment eGDSExpandoCardFragment = (onLoyaltyTierBenefitsDetails == null || (expando = onLoyaltyTierBenefitsDetails.getExpando()) == null) ? null : expando.getEGDSExpandoCardFragment();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            if (eGDSExpandoCardFragment != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                long jM47024L3 = C18516a.f60310a.m47024L3(interfaceC3048aMo12172C, C18516a.f60311b);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM6645g = BorderKt.m6645g(companion, c18518c.m48107A0(interfaceC3048aMo12172C, i16), jM47024L3, C18436j.m46035y(interfaceC3048aMo12172C, 0));
                interfaceC3048aMo12172C.mo12271u(247251493);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = new Function1() { // from class: eo2.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25337q.m75211l((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM6645g, true, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
                float fM48163H0 = c18518c.m48163H0(interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12271u(1441272950);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(eGDSExpandoCardFragment.getExpanded()), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1441275489);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = C53513x2.m167685f(m75213n(interfaceC53449i1) ? eGDSExpandoCardFragment.getExpandedLabel() : eGDSExpandoCardFragment.getCollapsedLabel(), null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(902325688, true, new a(eGDSExpandoCardFragment, interfaceC53449i12), interfaceC3048aMo12172C, 54);
                InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(598468153, true, new b(onLoyaltyTierBenefitsDetails, onClick, tracking), interfaceC3048aMo12172C, 54);
                boolean zM75213n = m75213n(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12271u(1441306211);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(eGDSExpandoCardFragment) | interfaceC3048aMo12172C.mo12203Q(onLoyaltyTierBenefitsDetails) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O4 == companion2.m12453a()) {
                    Function1 function1 = new Function1() { // from class: eo2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25337q.m75212m(eGDSExpandoCardFragment, onLoyaltyTierBenefitsDetails, interfaceC53449i1, interfaceC53449i12, tracking, interfaceC74589u, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O4 = function1;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM75213n, (Function1) objMo12199O4)), C1998d1.m7352o(companion, fM48163H0, 0.0f, fM48163H0, fM48163H0, 2, null), eGDSExpandoCardFragment.getTriggerPosition() == pt0.f197929g, false, false, interfaceC3048aMo12172C, 3072, 16);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25337q.m75217r(onLoyaltyTierBenefitsDetails, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m75211l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m75212m(EGDSExpandoCardFragment eGDSExpandoCardFragment, TierProgressionContentFragment.OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, boolean z14) {
        if (m75213n(interfaceC53449i1)) {
            m75216q(interfaceC53449i12, eGDSExpandoCardFragment.getCollapsedLabel());
            m75214o(interfaceC53449i1, false);
            TierProgressionContentFragment.CollapseAnalytics collapseAnalytics = onLoyaltyTierBenefitsDetails.getCollapseAnalytics();
            if (collapseAnalytics != null) {
                C80145a.f331080a.m253208a(collapseAnalytics.getPayload(), interfaceC74590v, interfaceC74589u, collapseAnalytics.getEventName(), collapseAnalytics.getEventVersion(), new C80145a.ClientProvidedAttributes(new C80145a.EventAttributes("Account", "Tier Benefits"), new C80145a.ExperienceAttributes("User Account", "User Account Rewards Activity")));
            }
        } else {
            m75216q(interfaceC53449i12, eGDSExpandoCardFragment.getExpandedLabel());
            m75214o(interfaceC53449i1, true);
            TierProgressionContentFragment.ExpandAnalytics expandAnalytics = onLoyaltyTierBenefitsDetails.getExpandAnalytics();
            if (expandAnalytics != null) {
                C80145a.f331080a.m253208a(expandAnalytics.getPayload(), interfaceC74590v, interfaceC74589u, expandAnalytics.getEventName(), expandAnalytics.getEventVersion(), new C80145a.ClientProvidedAttributes(new C80145a.EventAttributes("Account", "Tier Benefits"), new C80145a.ExperienceAttributes("User Account", "User Account Rewards Activity")));
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m75213n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m75214o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final String m75215p(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m75216q(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: r */
    public static final Unit m75217r(TierProgressionContentFragment.OnLoyaltyTierBenefitsDetails onLoyaltyTierBenefitsDetails, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75210k(onLoyaltyTierBenefitsDetails, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m75218s(String str, String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str3;
        final String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2008557963);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str4 = str;
            str3 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2008557963, i15, -1, "com.eg.shareduicomponents.rewardsactivity.BenefitsHeaderRow (LoyaltyTierProgressionItems.kt:147)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "benefitsHeader");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            C18465v0.m46468a(str, new AbstractC52073a.d(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 60);
            interfaceC3048aMo12172C.mo12271u(1196734582);
            if (str2 == null) {
                str3 = str2;
                str4 = str;
            } else {
                str3 = str2;
                str4 = str;
                C18465v0.m46468a(str3, new AbstractC52073a.b(enumC52076d, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25337q.m75219t(str4, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m75219t(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75218s(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m75220u(@NotNull final TripProgressionUITertiaryButtonFragment uITertiaryButtonFragment, final RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment, final ClickstreamAnalyticsData clickstreamAnalyticsData, final ClickstreamAnalyticsData clickstreamAnalyticsData2, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC74590v interfaceC74590v;
        RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment2;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        Object obj;
        final ClickstreamAnalyticsData clickstreamAnalyticsData3;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(uITertiaryButtonFragment, "uITertiaryButtonFragment");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(734307882);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uITertiaryButtonFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsSheetFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC74590v = tracking;
            rewardsTripElementsSheetFragment2 = rewardsTripElementsSheetFragment;
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(734307882, i15, -1, "com.eg.shareduicomponents.rewardsactivity.ElementsSheetLink (LoyaltyTierProgressionItems.kt:173)");
            }
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            final boolean z14 = !Intrinsics.m123810e(C35855b.m107215b(interfaceC3048aMo12172C, 0).getWindowSizeClass().getWindowWidthSizeClass(), C38858c.f150329c);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-210331456);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: eo2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25337q.m75221v();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            if (rewardsTripElementsSheetFragment != null) {
                interfaceC3048aMo12172C.mo12271u(-210327303);
                final C20520z c20520z = new C20520z();
                c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC72106j.c cVar = new AbstractC72106j.c(String.valueOf(uITertiaryButtonFragment.getPrimary()), EnumC72105i.f289077h, false, false, 0.0f, 0, uITertiaryButtonFragment.getAccessibility(), 60, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ElementsSheetLink");
                interfaceC3048aMo12172C.mo12271u(-210316701);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | interfaceC3048aMo12172C.mo12274v(z14) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData2) | interfaceC3048aMo12172C.mo12203Q(rewardsTripElementsSheetFragment);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    i16 = 0;
                    obj = new Function0() { // from class: eo2.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25337q.m75224y(clickstreamAnalyticsData, tracking, interfaceC74589u, z14, c20520z, interfaceC53449i1, clickstreamAnalyticsData2, rewardsTripElementsSheetFragment);
                        }
                    };
                    rewardsTripElementsSheetFragment2 = rewardsTripElementsSheetFragment;
                    clickstreamAnalyticsData3 = clickstreamAnalyticsData2;
                    interfaceC3048aMo12172C.mo12187I(obj);
                } else {
                    i16 = 0;
                    obj = objMo12199O2;
                    rewardsTripElementsSheetFragment2 = rewardsTripElementsSheetFragment;
                    clickstreamAnalyticsData3 = clickstreamAnalyticsData2;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC74590v = tracking;
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) obj, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
                if (m75222w(interfaceC53449i1)) {
                    EnumC54971t enumC54971t = EnumC54971t.f217476f;
                    String strM223057b = C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, i16);
                    interfaceC3048aMo12172C.mo12271u(-210274564);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData3) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: eo2.m
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C25337q.m75194A(clickstreamAnalyticsData3, interfaceC74590v, interfaceC74589u, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    AbstractC7990d.f fVar = new AbstractC7990d.f("", (Function0) objMo12199O3, strM223057b, enumC54971t, null, null, false, C76975c.m241308e(1759882662, true, new d(rewardsTripElementsSheetFragment2, interfaceC74590v), interfaceC3048aMo12172C, 54), 48, null);
                    EnumC7989c enumC7989c = EnumC7989c.f41017g;
                    interfaceC3048aMo12172C.mo12271u(-210262864);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(clickstreamAnalyticsData3) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: eo2.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C25337q.m75195B(clickstreamAnalyticsData3, interfaceC74590v, interfaceC74589u, interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                    C87005e.m273033a(fVar, null, false, enumC7989c, (Function0) objMo12199O4, interfaceC3048a4, AbstractC7990d.f.f41048q | 3072, 6);
                    interfaceC3048a2 = interfaceC3048a4;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
            } else {
                interfaceC74590v = tracking;
                rewardsTripElementsSheetFragment2 = rewardsTripElementsSheetFragment;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a3 = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                interfaceC3048a3 = interfaceC3048a2;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
            final RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment3 = rewardsTripElementsSheetFragment2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C25337q.m75196C(uITertiaryButtonFragment, rewardsTripElementsSheetFragment3, clickstreamAnalyticsData, clickstreamAnalyticsData2, interfaceC74590v2, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final InterfaceC53449i1 m75221v() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: w */
    public static final boolean m75222w(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m75223x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final Unit m75224y(ClickstreamAnalyticsData clickstreamAnalyticsData, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, boolean z14, C20520z c20520z, final InterfaceC53449i1 interfaceC53449i1, final ClickstreamAnalyticsData clickstreamAnalyticsData2, RewardsTripElementsSheetFragment rewardsTripElementsSheetFragment) {
        m75199F(clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u);
        if (z14) {
            m75223x(interfaceC53449i1, true);
        } else {
            c20520z.m59848h(new FullScreenDialogData(null, null, null, EnumC54975x.f217498g, null, new Function0() { // from class: eo2.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C25337q.m75225z(clickstreamAnalyticsData2, interfaceC74590v, interfaceC74589u, interfaceC53449i1);
                }
            }, C76975c.m241306c(-1881898553, true, new c(rewardsTripElementsSheetFragment, interfaceC74590v)), 0, null, 406, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m75225z(ClickstreamAnalyticsData clickstreamAnalyticsData, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1) {
        m75199F(clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u);
        m75223x(interfaceC53449i1, false);
        return Unit.f159932a;
    }
}
