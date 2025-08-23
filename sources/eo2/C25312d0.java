package eo2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.location.GeofenceStatusCodes;
import db3.C21573d;
import ge.EgdsButton;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import je3.C36568a;
import ke.ClickstreamAnalyticsData;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C73841a0;
import kotlin.C73869l;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p479oj.ClickstreamAnalyticsDataFragment;
import p479oj.LoyaltyClarityDetailsFragment;
import p479oj.LoyaltyPopoverDialogFragment;
import p479oj.LoyaltySpannableTextFragment;
import p479oj.LoyaltyTierProgressionBarElementFragment;
import p479oj.LoyaltyTierTripElementsDetailsFragment;
import p479oj.PopoverDetailsFragment;
import p479oj.RadialProgressionBarFragment;
import p479oj.TierProgressionFragment;
import p479oj.TierProgressionSectionFragment;
import p479oj.TripProgressionUITertiaryButtonFragment;
import p658v0.C76975c;
import qq1.C62919e0;
import rz2.C66903q;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import wp1.C80145a;

/* compiled from: LoyaltyTierProgression.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aO\u0010\r\u001a\u00020\u000b2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b \u0010!\u001a-\u0010\"\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\"\u0010#\u001a!\u0010$\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b$\u0010%\u001a)\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020\n2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0002¢\u0006\u0004\b'\u0010(¨\u0006+²\u0006\u000e\u0010)\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010*\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Loj/p6$b;", "sections", "Ltz2/v;", "tracking", "Landroidx/compose/ui/Modifier;", "modifier", "", "isLoading", "Lkotlin/Function1;", "", "", "onLinkClick", "m", "(Ljava/util/List;Ltz2/v;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Loj/t6$a;", "loyaltyClarityDetails", "I", "(Loj/t6$a;Ltz2/v;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "y", "(Ltz2/v;Loj/t6$a;Landroidx/compose/runtime/a;I)V", "Loj/j4;", "radialBar", PillElement.JSON_PROPERTY_LABEL, "Lkotlin/Function0;", "u", "(Loj/j4;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Loj/n0;", "popoverDialogFragment", "onDismiss", "o", "(Ltz2/v;Loj/n0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "q", "(Loj/t6$a;Landroidx/compose/runtime/a;I)V", "s", "(Loj/t6$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "w", "(Loj/t6$a;Ltz2/v;Landroidx/compose/runtime/a;I)V", "filterType", "K", "(Ljava/lang/String;Ljava/util/List;)Loj/t6$a;", "showPendingTripElementsPopover", "isOnekeyPendingTripElementsPresentedEventTracked", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eo2.d0 */
/* loaded from: classes2.dex */
public final class C25312d0 {

    /* compiled from: LoyaltyTierProgression.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.d0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyPopoverDialogFragment f91260d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f91261e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f91262f;

        public a(LoyaltyPopoverDialogFragment loyaltyPopoverDialogFragment, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
            this.f91260d = loyaltyPopoverDialogFragment;
            this.f91261e = interfaceC74590v;
            this.f91262f = interfaceC74589u;
        }

        /* renamed from: a */
        public final void m75158a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1664277399, i14, -1, "com.eg.shareduicomponents.rewardsactivity.PopoverDialog.<anonymous> (LoyaltyTierProgression.kt:236)");
            }
            List<LoyaltyPopoverDialogFragment.Content> listM180425c = this.f91260d.m180425c();
            if (listM180425c != null) {
                for (LoyaltyPopoverDialogFragment.Content content : listM180425c) {
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 6);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    EgdsStylizedText egdsStylizedText = content.getEgdsStylizedText();
                    interfaceC3048a.mo12271u(-464485374);
                    if (egdsStylizedText == null) {
                        interfaceC3048a2 = interfaceC3048a;
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                        C62919e0.m195855b(null, egdsStylizedText, 0, 0, 0, interfaceC3048a2, 0, 29);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a = interfaceC3048a2;
                }
            }
            LoyaltyPopoverDialogFragment.ImpressionAnalytics impressionAnalytics = this.f91260d.getImpressionAnalytics();
            if (impressionAnalytics != null) {
                InterfaceC74590v interfaceC74590v = this.f91261e;
                InterfaceC74589u interfaceC74589u = this.f91262f;
                C80145a.m253205d(C80145a.f331080a, impressionAnalytics.getPayload(), interfaceC74590v, interfaceC74589u, impressionAnalytics.getEventName(), impressionAnalytics.getEventVersion(), null, 32, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75158a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyTierProgression.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eo2.d0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f91263d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f91264e;

        public b(String str, Function0<Unit> function0) {
            this.f91263d = str;
            this.f91264e = function0;
        }

        /* renamed from: a */
        public final void m75159a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1527361942, i14, -1, "com.eg.shareduicomponents.rewardsactivity.RadialProgressBar.<anonymous> (LoyaltyTierProgression.kt:200)");
            }
            C18409b0.m45711a(new AbstractC72106j.a(new EGDSInlineLinks("%@", "%@", C41062e.m123518e(new EGDSInlineLinkModel(this.f91263d, this.f91264e))), 0, EnumC72105i.f289076g, false, (CharSequence) null, 26, (DefaultConstructorMarker) null), C3519q2.m15206a(Modifier.INSTANCE, "PendingTripElementsLink"), null, false, interfaceC3048a, AbstractC72106j.a.f289092m | 48, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75159a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LoyaltyTierProgression.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.d0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TierProgressionSectionFragment.Content f91265d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f91266e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f91267f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(TierProgressionSectionFragment.Content content, InterfaceC74590v interfaceC74590v, Function1<? super String, Unit> function1) {
            this.f91265d = content;
            this.f91266e = interfaceC74590v;
            this.f91267f = function1;
        }

        /* renamed from: a */
        public final void m75160a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1450916691, i14, -1, "com.eg.shareduicomponents.rewardsactivity.TierProgressionCard.<anonymous> (LoyaltyTierProgression.kt:94)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048a, i15)), 0.0f, 1, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            TierProgressionSectionFragment.Content content = this.f91265d;
            InterfaceC74590v interfaceC74590v = this.f91266e;
            Function1<String, Unit> function1 = this.f91267f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C25312d0.m75148q(content, interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48184J5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C25312d0.m75156y(interfaceC74590v, content, interfaceC3048a, 0);
            C25312d0.m75150s(content, function1, interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48184J5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C25312d0.m75154w(content, interfaceC74590v, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m75160a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m75121A(PopoverDetailsFragment popoverDetailsFragment, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1) {
        PopoverDetailsFragment.OpenAnalytics openAnalytics;
        ClickstreamAnalyticsDataFragment clickstreamAnalyticsDataFragment = (popoverDetailsFragment == null || (openAnalytics = popoverDetailsFragment.getOpenAnalytics()) == null) ? null : openAnalytics.getClickstreamAnalyticsDataFragment();
        if (clickstreamAnalyticsDataFragment != null) {
            C80145a.m253207f(C80145a.f331080a, clickstreamAnalyticsDataFragment, interfaceC74590v, interfaceC74589u, null, 8, null);
        }
        m75126F(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m75122B(LoyaltyPopoverDialogFragment.CloseAnalytics closeAnalytics, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        m75126F(interfaceC53449i1, false);
        if (closeAnalytics != null) {
            C80145a.m253205d(C80145a.f331080a, closeAnalytics.getPayload(), interfaceC74590v, interfaceC74589u, closeAnalytics.getEventName(), closeAnalytics.getEventVersion(), null, 32, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m75123C(InterfaceC74590v interfaceC74590v, TierProgressionSectionFragment.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75156y(interfaceC74590v, content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final InterfaceC53449i1 m75124D() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: E */
    public static final boolean m75125E(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: F */
    public static final void m75126F(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: G */
    public static final InterfaceC53449i1 m75127G() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: H */
    public static final boolean m75128H(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: I */
    public static final void m75129I(@NotNull final TierProgressionSectionFragment.Content loyaltyClarityDetails, @NotNull final InterfaceC74590v tracking, @NotNull final Modifier modifier, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(loyaltyClarityDetails, "loyaltyClarityDetails");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2047234155);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyClarityDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2047234155, i15, -1, "com.eg.shareduicomponents.rewardsactivity.TierProgressionCard (LoyaltyTierProgression.kt:88)");
            }
            C18436j.m46020j(true, modifier, null, null, EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(-1450916691, true, new c(loyaltyClarityDetails, tracking, onLinkClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 112) | 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25312d0.m75130J(loyaltyClarityDetails, tracking, modifier, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m75130J(TierProgressionSectionFragment.Content content, InterfaceC74590v interfaceC74590v, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75129I(content, interfaceC74590v, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final TierProgressionSectionFragment.Content m75131K(String str, List<TierProgressionFragment.Section> list) {
        TierProgressionSectionFragment.Content content = null;
        if (list != null) {
            for (TierProgressionFragment.Section section : list) {
                if (Intrinsics.m123810e(section.getTierProgressionSectionFragment().getContent().get__typename(), str)) {
                    content = section.getTierProgressionSectionFragment().getContent();
                }
            }
        }
        return content;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75144m(final java.util.List<p479oj.TierProgressionFragment.Section> r21, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r22, androidx.compose.p019ui.Modifier r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eo2.C25312d0.m75144m(java.util.List, tz2.v, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m75145n(List list, InterfaceC74590v interfaceC74590v, Modifier modifier, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75144m(list, interfaceC74590v, modifier, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m75146o(@NotNull final InterfaceC74590v tracking, @NotNull final LoyaltyPopoverDialogFragment popoverDialogFragment, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function0;
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(popoverDialogFragment, "popoverDialogFragment");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-808842591);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tracking) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(popoverDialogFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-808842591, i15, -1, "com.eg.shareduicomponents.rewardsactivity.PopoverDialog (LoyaltyTierProgression.kt:224)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TierProgressionPendingTripElementsDialog");
            String heading = popoverDialogFragment.getHeading();
            LoyaltyPopoverDialogFragment.CloseButton closeButton = popoverDialogFragment.getCloseButton();
            String primary = (closeButton == null || (egdsButton = closeButton.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            if (primary == null) {
                primary = "";
            }
            function0 = onDismiss;
            C73869l.m232971j(modifierM15206a, heading, new EGDSDialogButtonAttributes(primary, false, onDismiss), function0, C76975c.m241308e(1664277399, true, new a(popoverDialogFragment, tracking, interfaceC74589u), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 24582 | ((i15 << 3) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25312d0.m75147p(tracking, popoverDialogFragment, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m75147p(InterfaceC74590v interfaceC74590v, LoyaltyPopoverDialogFragment loyaltyPopoverDialogFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75146o(interfaceC74590v, loyaltyPopoverDialogFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m75148q(final TierProgressionSectionFragment.Content content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2138369485);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2138369485, i15, -1, "com.eg.shareduicomponents.rewardsactivity.ProgressBarHeading (LoyaltyTierProgression.kt:262)");
            }
            if (content == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                LoyaltyClarityDetailsFragment loyaltyClarityDetailsFragment = content.getTierProgressionContentFragment().getLoyaltyClarityDetailsFragment();
                List<LoyaltyClarityDetailsFragment.Content> listM180626a = loyaltyClarityDetailsFragment != null ? loyaltyClarityDetailsFragment.m180626a() : null;
                interfaceC3048aMo12172C.mo12271u(-1289158681);
                if (listM180626a == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    Iterator<T> it = listM180626a.iterator();
                    while (it.hasNext()) {
                        LoyaltyTierProgressionBarElementFragment loyaltyTierProgressionBarElementFragment = ((LoyaltyClarityDetailsFragment.Content) it.next()).getLoyaltyTierProgressionBarElementFragment();
                        String heading = loyaltyTierProgressionBarElementFragment != null ? loyaltyTierProgressionBarElementFragment.getHeading() : null;
                        interfaceC3048aMo12172C.mo12271u(-430377752);
                        if (heading == null) {
                            interfaceC3048a3 = interfaceC3048aMo12172C;
                        } else {
                            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
                            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "TierProgressionBarHeading"), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
                            int i16 = AbstractC52073a.e.f208129f;
                            long jMo163777b = eVar.mo163777b(interfaceC3048aMo12172C, i16);
                            long jMo163778c = eVar.mo163778c(interfaceC3048aMo12172C, i16);
                            interfaceC3048a3 = interfaceC3048aMo12172C;
                            C2711a4.m10603b(heading, modifierM7352o, 0L, jMo163777b, null, eVar.getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), abstractC7402nM63398a, 0L, eVar.getTextDecoration(), C33519j.m99518h(C33519j.INSTANCE.m99525a()), jMo163778c, 0, false, 0, 0, null, null, interfaceC3048a3, 0, 0, 129172);
                        }
                        interfaceC3048a3.mo12262r();
                        interfaceC3048aMo12172C = interfaceC3048a3;
                    }
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25312d0.m75149r(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m75149r(TierProgressionSectionFragment.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75148q(content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m75150s(final TierProgressionSectionFragment.Content content, @NotNull Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super String, Unit> function1;
        Function1<? super String, Unit> function12;
        LoyaltyTierProgressionBarElementFragment.Description description;
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-141742902);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onLinkClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-141742902, i15, -1, "com.eg.shareduicomponents.rewardsactivity.ProgressBarSubheading (LoyaltyTierProgression.kt:290)");
            }
            if (content == null) {
                function1 = onLinkClick;
            } else {
                LoyaltyClarityDetailsFragment loyaltyClarityDetailsFragment = content.getTierProgressionContentFragment().getLoyaltyClarityDetailsFragment();
                List<LoyaltyClarityDetailsFragment.Content> listM180626a = loyaltyClarityDetailsFragment != null ? loyaltyClarityDetailsFragment.m180626a() : null;
                interfaceC3048aMo12172C.mo12271u(971609587);
                if (listM180626a == null) {
                    function1 = onLinkClick;
                } else {
                    Iterator<T> it = listM180626a.iterator();
                    while (it.hasNext()) {
                        LoyaltyTierProgressionBarElementFragment loyaltyTierProgressionBarElementFragment = ((LoyaltyClarityDetailsFragment.Content) it.next()).getLoyaltyTierProgressionBarElementFragment();
                        LoyaltySpannableTextFragment loyaltySpannableTextFragment = (loyaltyTierProgressionBarElementFragment == null || (description = loyaltyTierProgressionBarElementFragment.getDescription()) == null) ? null : description.getLoyaltySpannableTextFragment();
                        interfaceC3048aMo12172C.mo12271u(837450627);
                        if (loyaltySpannableTextFragment == null) {
                            function12 = onLinkClick;
                        } else {
                            function12 = onLinkClick;
                            C73841a0.m232916d(C3519q2.m15206a(Modifier.INSTANCE, "TierProgressionBarSubheading"), loyaltySpannableTextFragment, C33519j.m99518h(C33519j.INSTANCE.m99525a()), function12, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 6, 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        onLinkClick = function12;
                    }
                    function1 = onLinkClick;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25312d0.m75151t(content, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m75151t(TierProgressionSectionFragment.Content content, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75150s(content, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m75152u(@NotNull final RadialProgressionBarFragment radialBar, @NotNull final String label, @NotNull final Function0<Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(radialBar, "radialBar");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-94545467);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(radialBar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(label) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-94545467, i15, -1, "com.eg.shareduicomponents.rewardsactivity.RadialProgressBar (LoyaltyTierProgression.kt:188)");
            }
            Modifier modifierM7559C = C2043r1.m7559C(C3519q2.m15206a(Modifier.INSTANCE, "TierProgressionRadialProgressBar"), 0.0f, C18518c.f60317a.m48302Y4(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
            String radialTitle = radialBar.getRadialTitle();
            if (radialTitle == null) {
                radialTitle = "";
            }
            String radialSubtitle = radialBar.getRadialSubtitle();
            if (radialSubtitle == null) {
                radialSubtitle = "";
            }
            String theme = radialBar.getTheme();
            String str = theme != null ? theme : "";
            C36568a.m109215a(modifierM7559C, radialTitle, radialSubtitle, str, radialBar.getPercent(), radialBar.getSecondaryPercent(), radialBar.getAccessibilityLabel(), C76975c.m241308e(-1527361942, true, new b(label, onLinkClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25312d0.m75153v(radialBar, label, onLinkClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m75153v(RadialProgressionBarFragment radialProgressionBarFragment, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75152u(radialProgressionBarFragment, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m75154w(final TierProgressionSectionFragment.Content content, @NotNull InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        final InterfaceC74590v interfaceC74590v;
        InterfaceC74590v interfaceC74590v2;
        LoyaltyTierTripElementsDetailsFragment.ModalButton modalButton;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1157981497);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC74590v = tracking;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1157981497, i15, -1, "com.eg.shareduicomponents.rewardsactivity.SheetLink (LoyaltyTierProgression.kt:314)");
            }
            if (content == null) {
                interfaceC74590v = tracking;
            } else {
                LoyaltyClarityDetailsFragment loyaltyClarityDetailsFragment = content.getTierProgressionContentFragment().getLoyaltyClarityDetailsFragment();
                List<LoyaltyClarityDetailsFragment.Content> listM180626a = loyaltyClarityDetailsFragment != null ? loyaltyClarityDetailsFragment.m180626a() : null;
                interfaceC3048aMo12172C.mo12271u(-865517228);
                if (listM180626a == null) {
                    interfaceC74590v = tracking;
                } else {
                    for (LoyaltyClarityDetailsFragment.Content content2 : listM180626a) {
                        LoyaltyTierTripElementsDetailsFragment loyaltyTierTripElementsDetailsFragment = content2.getLoyaltyTierTripElementsDetailsFragment();
                        TripProgressionUITertiaryButtonFragment tripProgressionUITertiaryButtonFragment = (loyaltyTierTripElementsDetailsFragment == null || (modalButton = loyaltyTierTripElementsDetailsFragment.getModalButton()) == null) ? null : modalButton.getTripProgressionUITertiaryButtonFragment();
                        interfaceC3048aMo12172C.mo12271u(1620139335);
                        if (tripProgressionUITertiaryButtonFragment != null) {
                            LoyaltyTierTripElementsDetailsFragment loyaltyTierTripElementsDetailsFragment2 = content2.getLoyaltyTierTripElementsDetailsFragment();
                            LoyaltyTierTripElementsDetailsFragment.OpenAnalytics openAnalytics = loyaltyTierTripElementsDetailsFragment2.getOpenAnalytics();
                            ClickstreamAnalyticsData clickstreamAnalyticsData = openAnalytics != null ? openAnalytics.getClickstreamAnalyticsData() : null;
                            LoyaltyTierTripElementsDetailsFragment.CloseAnalytics closeAnalytics = loyaltyTierTripElementsDetailsFragment2.getCloseAnalytics();
                            ClickstreamAnalyticsData clickstreamAnalyticsData2 = closeAnalytics != null ? closeAnalytics.getClickstreamAnalyticsData() : null;
                            LoyaltyTierTripElementsDetailsFragment.Details details = content2.getLoyaltyTierTripElementsDetailsFragment().getDetails();
                            interfaceC74590v2 = tracking;
                            C25337q.m75220u(tripProgressionUITertiaryButtonFragment, details != null ? details.getRewardsTripElementsSheetFragment() : null, clickstreamAnalyticsData, clickstreamAnalyticsData2, interfaceC74590v2, interfaceC3048aMo12172C, 57344 & (i15 << 9));
                        } else {
                            interfaceC74590v2 = tracking;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        tracking = interfaceC74590v2;
                    }
                    interfaceC74590v = tracking;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25312d0.m75155x(content, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m75155x(TierProgressionSectionFragment.Content content, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75154w(content, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75156y(@org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r19, final p479oj.TierProgressionSectionFragment.Content r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eo2.C25312d0.m75156y(tz2.v, oj.t6$a, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: z */
    public static final void m75157z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
