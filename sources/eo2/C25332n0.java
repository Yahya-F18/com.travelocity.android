package eo2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsStandardMessagingCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import ke.HttpURI;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p433mj.LoyaltyRewardsQuery;
import p479oj.LoyaltyRewardsAdditionalInformation;
import p479oj.LoyaltyRewardsAdditionalInformations;
import p659v1.C77024i;
import qq1.C62919e0;
import qr1.C62959d;
import qr1.C62963h;

/* compiled from: RewardsBasePageSlimCardsInfo.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001c\u0010\b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0001¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000b2\u001c\u0010\b\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmj/c$c;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "", "Lke/d;", "", "onClick", "h", "(Lmj/c$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lmj/c$a;", "j", "(Lmj/c$a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lge/b8;", "Lkotlin/Function0;", "m", "(Lge/b8;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, PhoneLaunchActivity.TAG, "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eo2.n0 */
/* loaded from: classes2.dex */
public final class C25332n0 {

    /* compiled from: RewardsBasePageSlimCardsInfo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f91324d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardMessagingCard f91325e;

        public a(Function0<Unit> function0, EgdsStandardMessagingCard egdsStandardMessagingCard) {
            this.f91324d = function0;
            this.f91325e = egdsStandardMessagingCard;
        }

        /* renamed from: a */
        public final void m75190a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-323848367, i14, -1, "com.eg.shareduicomponents.rewardsactivity.RewardsCardContent.<anonymous> (RewardsBasePageSlimCardsInfo.kt:101)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM8471d = C2258n.m8471d(C2043r1.m7573h(companion, 0.0f, 1, null), false, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), this.f91324d, 3, null);
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f91325e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM8471d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C18465v0.m46468a(egdsStandardMessagingCard.getMessage(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7348k(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null), C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), "rewardsSlimCardMessage"), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            EgdsStandardMessagingCard.RightIcon rightIcon = egdsStandardMessagingCard.getRightIcon();
            Icon icon = rightIcon != null ? rightIcon.getIcon() : null;
            interfaceC3048a.mo12271u(2094039478);
            if (icon != null) {
                C25332n0.m75180f(icon, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75190a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m75180f(final Icon icon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1943091751);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1943091751, i15, -1, "com.eg.shareduicomponents.rewardsactivity.ChevronRight (RewardsBasePageSlimCardsInfo.kt:123)");
            }
            String token = icon.getToken();
            uh1 size = icon.getSize();
            if (size == null) {
                size = uh1.MEDIUM;
            }
            C62963h.m195963d(C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "cardIcon"), new C62959d(token, "", size, null, null, null, 56, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25332n0.m75181g(icon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m75181g(Icon icon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75180f(icon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m75182h(@NotNull final LoyaltyRewardsQuery.Data data, Modifier modifier, @NotNull final Function2<? super String, ? super ClickstreamAnalyticsData, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1831394133);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1831394133, i16, -1, "com.eg.shareduicomponents.rewardsactivity.LoyaltyRewardsCards (RewardsBasePageSlimCardsInfo.kt:35)");
            }
            int i18 = i16 >> 3;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            List<LoyaltyRewardsQuery.AdditionalInformation> listM164516a = data.getLoyaltyRewards().m164516a();
            interfaceC3048aMo12172C.mo12271u(-548464292);
            Iterator<T> it = listM164516a.iterator();
            while (it.hasNext()) {
                m75184j((LoyaltyRewardsQuery.AdditionalInformation) it.next(), onClick, interfaceC3048aMo12172C, i18 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25332n0.m75183i(data, modifier2, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m75183i(LoyaltyRewardsQuery.Data data, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75182h(data, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m75184j(@NotNull final LoyaltyRewardsQuery.AdditionalInformation data, @NotNull final Function2<? super String, ? super ClickstreamAnalyticsData, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Object obj;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(293789050);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        int i18 = i17;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(293789050, i18, -1, "com.eg.shareduicomponents.rewardsactivity.RewardsAdditionalInfoSection (RewardsBasePageSlimCardsInfo.kt:48)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifierM7573h, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i19), 1, null), "rewardsAdditionalInfoSection");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i19)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            String title = data.getLoyaltyRewardsAdditionalInformations().getTitle();
            interfaceC3048aMo12172C.mo12271u(-2075835597);
            if (title == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i15 = 0;
                i16 = 1;
                obj = null;
            } else {
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "rewardsCardTitle");
                i15 = 0;
                i16 = 1;
                obj = null;
                C18465v0.m46468a(title, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12262r();
            List<LoyaltyRewardsAdditionalInformations.Subtitle> listM180783b = data.getLoyaltyRewardsAdditionalInformations().m180783b();
            interfaceC3048a2.mo12271u(-2075825072);
            if (listM180783b != null) {
                Iterator<T> it = listM180783b.iterator();
                while (it.hasNext()) {
                    C62919e0.m195855b(null, ((LoyaltyRewardsAdditionalInformations.Subtitle) it.next()).getEgdsStylizedText(), 0, 0, 0, interfaceC3048a2, 0, 29);
                }
            }
            interfaceC3048a2.mo12262r();
            List<LoyaltyRewardsAdditionalInformations.Card> listM180782a = data.getLoyaltyRewardsAdditionalInformations().m180782a();
            ArrayList<LoyaltyRewardsAdditionalInformation> arrayList = new ArrayList(C41064g.m123540y(listM180782a, 10));
            Iterator<T> it4 = listM180782a.iterator();
            while (it4.hasNext()) {
                arrayList.add(((LoyaltyRewardsAdditionalInformations.Card) it4.next()).getLoyaltyRewardsAdditionalInformation());
            }
            interfaceC3048a2.mo12271u(-2075815825);
            for (final LoyaltyRewardsAdditionalInformation loyaltyRewardsAdditionalInformation : arrayList) {
                EgdsStandardMessagingCard egdsStandardMessagingCard = loyaltyRewardsAdditionalInformation.getCard().getEgdsStandardMessagingCard();
                Modifier modifierM15206a3 = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, i16, obj), "rewardsCardContent");
                interfaceC3048a2.mo12271u(203934075);
                int i24 = (interfaceC3048a2.mo12203Q(loyaltyRewardsAdditionalInformation) ? 1 : 0) | ((i18 & 112) == 32 ? i16 : i15);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (i24 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: eo2.j0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25332n0.m75186l(loyaltyRewardsAdditionalInformation, onClick);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                m75187m(egdsStandardMessagingCard, modifierM15206a3, (Function0) objMo12199O, interfaceC3048a3, 48, 0);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C25332n0.m75185k(data, onClick, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m75185k(LoyaltyRewardsQuery.AdditionalInformation additionalInformation, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75184j(additionalInformation, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m75186l(LoyaltyRewardsAdditionalInformation loyaltyRewardsAdditionalInformation, Function2 function2) {
        LoyaltyRewardsAdditionalInformation.OnClickAnalytics onClickAnalytics = loyaltyRewardsAdditionalInformation.getOnClickAnalytics();
        ClickstreamAnalyticsData clickstreamAnalyticsData = onClickAnalytics != null ? onClickAnalytics.getClickstreamAnalyticsData() : null;
        HttpURI httpURI = loyaltyRewardsAdditionalInformation.getOnClick().getUiLinkAction().getResource().getUri().getHttpURI();
        function2.invoke(httpURI != null ? httpURI.getValue() : null, clickstreamAnalyticsData);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75187m(final ge.EgdsStandardMessagingCard r24, androidx.compose.p019ui.Modifier r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eo2.C25332n0.m75187m(ge.b8, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m75188n(EgdsStandardMessagingCard egdsStandardMessagingCard, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75187m(egdsStandardMessagingCard, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
