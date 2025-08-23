package eo2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21573d;
import ge.EgdsLoyaltyBadge;
import ge.EgdsStylizedText;
import iq1.C35322c;
import java.util.Iterator;
import java.util.List;
import ke.Mark;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.wh1;
import md3.AbstractC52073a;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p415lq.UIGraphicFragment;
import p479oj.RewardTierDescriptionFragment;
import p479oj.RewardsTierTripElementDescriptionSectionFragment;
import p479oj.RewardsTripElementsHeaderFragment;
import p479oj.RewardsTripElementsLobSectionFragment;
import p479oj.TripElementFragment;
import p607t1.C71326e;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qq1.C62919e0;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: TripElementsSheet.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u001a\u001a\u00020\u00042\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b!\u0010\u001f\u001a!\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\"\u0010\u001f\u001a!\u0010'\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Loj/r5;", "rewardsTripElementsSheetFragment", "Landroidx/compose/ui/Modifier;", "modifier", "", "u", "(Loj/r5;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loj/z4;", "descriptionSectionFragment", "A", "(Loj/z4;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loj/z4$a;", "footnote", "m", "(Loj/z4$a;Landroidx/compose/runtime/a;I)V", "Loj/l4;", "rewardTierDescriptionFragment", "y", "(Loj/l4;Landroidx/compose/runtime/a;I)V", "Loj/r5$a;", "tripElement", "C", "(Loj/r5$a;Landroidx/compose/runtime/a;I)V", "", "Loj/n5$a;", "brandIcons", "k", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Llq/fi;", "uIGraphicFragment", "o", "(Llq/fi;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "uiGraphFragment", "s", "q", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd3/a;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "w", "(Ljava/lang/String;Lmd3/a;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eo2.c1 */
/* loaded from: classes2.dex */
public final class C25310c1 {

    /* compiled from: TripElementsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.c1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RewardsTripElementsLobSectionFragment f91258d;

        public a(RewardsTripElementsLobSectionFragment rewardsTripElementsLobSectionFragment) {
            this.f91258d = rewardsTripElementsLobSectionFragment;
        }

        /* renamed from: a */
        public final void m75110a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(90275268, i14, -1, "com.eg.shareduicomponents.rewardsactivity.LobSectionCard.<anonymous> (TripElementsSheet.kt:53)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48247R4(interfaceC3048a, i15), c18518c.m48247R4(interfaceC3048a, i15), c18518c.m48247R4(interfaceC3048a, i15), 0.0f, 8, null);
            RewardsTripElementsLobSectionFragment rewardsTripElementsLobSectionFragment = this.f91258d;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<RewardsTripElementsLobSectionFragment.Element> listM180548a = rewardsTripElementsLobSectionFragment.m180548a();
            interfaceC3048a.mo12271u(418558835);
            if (listM180548a != null) {
                Iterator<T> it = listM180548a.iterator();
                while (it.hasNext()) {
                    C25310c1.m75082C((RewardsTripElementsLobSectionFragment.Element) it.next(), interfaceC3048a, 0);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75110a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripElementsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.c1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RewardTierDescriptionFragment f91259d;

        public b(RewardTierDescriptionFragment rewardTierDescriptionFragment) {
            this.f91259d = rewardTierDescriptionFragment;
        }

        /* renamed from: a */
        public final void m75111a(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsStylizedText egdsStylizedText;
            int i15;
            RewardTierDescriptionFragment.Description description;
            RewardTierDescriptionFragment.Subheadline subheadline;
            RewardTierDescriptionFragment.Badge badge;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-673567370, i14, -1, "com.eg.shareduicomponents.rewardsactivity.TierDescription.<anonymous> (TripElementsSheet.kt:141)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48247R4(interfaceC3048a, i16), c18518c.m48247R4(interfaceC3048a, i16), c18518c.m48247R4(interfaceC3048a, i16), c18518c.m48247R4(interfaceC3048a, i16));
            RewardTierDescriptionFragment rewardTierDescriptionFragment = this.f91259d;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7351n);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            EgdsLoyaltyBadge egdsLoyaltyBadge = (rewardTierDescriptionFragment == null || (badge = rewardTierDescriptionFragment.getBadge()) == null) ? null : badge.getEgdsLoyaltyBadge();
            interfaceC3048a.mo12271u(-1805894228);
            if (egdsLoyaltyBadge != null) {
                C35322c.m105599c(null, egdsLoyaltyBadge, interfaceC3048a, 0, 1);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48215N4(interfaceC3048a, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a4);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            EgdsStylizedText egdsStylizedText2 = (rewardTierDescriptionFragment == null || (subheadline = rewardTierDescriptionFragment.getSubheadline()) == null) ? null : subheadline.getEgdsStylizedText();
            interfaceC3048a.mo12271u(-1805881628);
            if (egdsStylizedText2 != null) {
                i15 = 0;
                egdsStylizedText = null;
                C62919e0.m195855b(null, egdsStylizedText2, 0, 0, 0, interfaceC3048a, 0, 29);
            } else {
                egdsStylizedText = null;
                i15 = 0;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, c18518c.m48516z4(interfaceC3048a, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b4 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a, i15);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a, i15);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b4, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            EgdsStylizedText egdsStylizedText3 = (rewardTierDescriptionFragment == null || (description = rewardTierDescriptionFragment.getDescription()) == null) ? egdsStylizedText : description.getEgdsStylizedText();
            interfaceC3048a.mo12271u(-1805868284);
            if (egdsStylizedText3 != null) {
                C62919e0.m195855b(null, egdsStylizedText3, 0, 0, 0, interfaceC3048a, 0, 29);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75111a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75080A(final p479oj.RewardsTierTripElementDescriptionSectionFragment r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eo2.C25310c1.m75080A(oj.z4, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m75081B(RewardsTierTripElementDescriptionSectionFragment rewardsTierTripElementDescriptionSectionFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75080A(rewardsTierTripElementDescriptionSectionFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m75082C(final RewardsTripElementsLobSectionFragment.Element element, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        TripElementFragment tripElementFragment;
        TripElementFragment.Subtitle subtitle;
        TripElementFragment tripElementFragment2;
        TripElementFragment.Title title;
        TripElementFragment tripElementFragment3;
        TripElementFragment.Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(219028457);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(element) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(219028457, i15, -1, "com.eg.shareduicomponents.rewardsactivity.TripElement (TripElementsSheet.kt:180)");
            }
            UIGraphicFragment uIGraphicFragment = (element == null || (tripElementFragment3 = element.getTripElementFragment()) == null || (icon = tripElementFragment3.getIcon()) == null) ? null : icon.getUIGraphicFragment();
            EgdsStylizedText egdsStylizedText = (element == null || (tripElementFragment2 = element.getTripElementFragment()) == null || (title = tripElementFragment2.getTitle()) == null) ? null : title.getEgdsStylizedText();
            EgdsStylizedText egdsStylizedText2 = (element == null || (tripElementFragment = element.getTripElementFragment()) == null || (subtitle = tripElementFragment.getSubtitle()) == null) ? null : subtitle.getEgdsStylizedText();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48247R4(interfaceC3048aMo12172C, i17), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i17), 0.0f, 11, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1606147011);
            if (uIGraphicFragment != null) {
                m75098o(uIGraphicFragment, companion, interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48516z4(interfaceC3048aMo12172C, i17), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-3140844);
            if (egdsStylizedText != null) {
                i16 = 0;
                C62919e0.m195855b(null, egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
            } else {
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, i16);
            int iM167445a5 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a5);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-3135334);
            if (egdsStylizedText2 != null) {
                C62919e0.m195855b(null, egdsStylizedText2, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75083D(element, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m75083D(RewardsTripElementsLobSectionFragment.Element element, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75082C(element, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m75094k(final List<RewardsTripElementsHeaderFragment.BrandIcon> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(351710401);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(351710401, i15, -1, "com.eg.shareduicomponents.rewardsactivity.BrandIcons (TripElementsSheet.kt:217)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48516z4(interfaceC3048aMo12172C, i16), 5, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(352910833);
            if (list != null) {
                for (RewardsTripElementsHeaderFragment.BrandIcon brandIcon : list) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    Modifier modifierM7352o2 = C1998d1.m7352o(companion3, c18518c2.m48516z4(interfaceC3048aMo12172C, i17), 0.0f, c18518c2.m48516z4(interfaceC3048aMo12172C, i17), 0.0f, 10, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                    if (interfaceC3048aMo12172C.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048aMo12172C.mo12250n();
                    if (interfaceC3048aMo12172C.getInserting()) {
                        interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                    } else {
                        interfaceC3048aMo12172C.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2038p1 c2038p12 = C2038p1.f10238a;
                    m75098o(brandIcon != null ? brandIcon.getUIGraphicFragment() : null, companion, interfaceC3048aMo12172C, 48, 0);
                    interfaceC3048aMo12172C.mo12244l();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75095l(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m75095l(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75094k(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m75096m(final RewardsTierTripElementDescriptionSectionFragment.Footnote footnote, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1385384948);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(footnote) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1385384948, i15, -1, "com.eg.shareduicomponents.rewardsactivity.Footnote (TripElementsSheet.kt:110)");
            }
            if (footnote != null) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i16), 5, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                EgdsStylizedText egdsStylizedText = footnote.getEgdsStylizedText();
                m75106w(egdsStylizedText.getText(), C62919e0.m195863j(egdsStylizedText, null, 0, 3, null), interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75097n(footnote, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m75097n(RewardsTierTripElementDescriptionSectionFragment.Footnote footnote, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75096m(footnote, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m75098o(final UIGraphicFragment uIGraphicFragment, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1713532365);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1713532365, i16, -1, "com.eg.shareduicomponents.rewardsactivity.GraphicAsDetected (TripElementsSheet.kt:246)");
            }
            if (uIGraphicFragment != null) {
                if (uIGraphicFragment.getOnIcon() != null) {
                    interfaceC3048aMo12172C.mo12271u(-604298056);
                    m75100q(uIGraphicFragment, modifier, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (uIGraphicFragment.getOnMark() != null) {
                    interfaceC3048aMo12172C.mo12271u(-604173064);
                    m75102s(uIGraphicFragment, modifier, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-604092030);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75099p(uIGraphicFragment, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m75099p(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75098o(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m75100q(final UIGraphicFragment uIGraphicFragment, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Icon icon;
        Icon icon2;
        Icon icon3;
        Icon icon4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-155455804);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-155455804, i16, -1, "com.eg.shareduicomponents.rewardsactivity.GraphicAsIcon (TripElementsSheet.kt:275)");
            }
            UIGraphicFragment.OnIcon onIcon = uIGraphicFragment.getOnIcon();
            wh1 theme = null;
            String id4 = (onIcon == null || (icon4 = onIcon.getIcon()) == null) ? null : icon4.getId();
            interfaceC3048aMo12172C.mo12271u(-400138319);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "IconGraphic");
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                UIGraphicFragment.OnIcon onIcon2 = uIGraphicFragment.getOnIcon();
                EnumC59867a enumC59867aM213507b = C68031g.m213507b((onIcon2 == null || (icon3 = onIcon2.getIcon()) == null) ? null : icon3.getSize());
                UIGraphicFragment.OnIcon onIcon3 = uIGraphicFragment.getOnIcon();
                String description = (onIcon3 == null || (icon2 = onIcon3.getIcon()) == null) ? null : icon2.getDescription();
                if (description == null) {
                    description = "";
                }
                String str = description;
                UIGraphicFragment.OnIcon onIcon4 = uIGraphicFragment.getOnIcon();
                if (onIcon4 != null && (icon = onIcon4.getIcon()) != null) {
                    theme = icon.getTheme();
                }
                C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, modifierM15206a, str, C68032h.m213511b(theme), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75101r(uIGraphicFragment, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m75101r(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75100q(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m75102s(final UIGraphicFragment uIGraphicFragment, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Mark mark;
        Mark mark2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-925027048);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-925027048, i16, -1, "com.eg.shareduicomponents.rewardsactivity.GraphicAsMark (TripElementsSheet.kt:261)");
            }
            UIGraphicFragment.OnMark onMark = uIGraphicFragment.getOnMark();
            String description = null;
            String token = (onMark == null || (mark2 = onMark.getMark()) == null) ? null : mark2.getToken();
            interfaceC3048aMo12172C.mo12271u(-287395099);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "MarkGraphic");
                UIGraphicFragment.OnMark onMark2 = uIGraphicFragment.getOnMark();
                if (onMark2 != null && (mark = onMark2.getMark()) != null) {
                    description = mark.getDescription();
                }
                C18430g0.m45932a(iIntValue, modifierM15206a, description, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75103t(uIGraphicFragment, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m75103t(UIGraphicFragment uIGraphicFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75102s(uIGraphicFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75104u(@org.jetbrains.annotations.NotNull final p479oj.RewardsTripElementsLobSectionFragment r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eo2.C25310c1.m75104u(oj.r5, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m75105v(RewardsTripElementsLobSectionFragment rewardsTripElementsLobSectionFragment, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75104u(rewardsTripElementsLobSectionFragment, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m75106w(final String str, @NotNull final AbstractC52073a textStyle, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1306791725);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(textStyle) : interfaceC3048aMo12172C.mo12203Q(textStyle) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1306791725, i15, -1, "com.eg.shareduicomponents.rewardsactivity.TextWithCenterAlignedRows (TripElementsSheet.kt:288)");
            }
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
                int i16 = AbstractC52073a.f208120e;
                int i17 = (i15 >> 3) & 14;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, null, 0L, textStyle.mo163777b(interfaceC3048aMo12172C, i16 | i17), null, textStyle.getTextWeight().getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String(), abstractC7402nM63398a, 0L, textStyle.getTextDecoration(), C33519j.m99518h(C33519j.INSTANCE.m99525a()), textStyle.mo163778c(interfaceC3048aMo12172C, i16 | i17), 0, false, 0, 0, null, null, interfaceC3048a2, i15 & 14, 0, 129174);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75107x(str, textStyle, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m75107x(String str, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75106w(str, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m75108y(final RewardTierDescriptionFragment rewardTierDescriptionFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-428267897);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(rewardTierDescriptionFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-428267897, i15, -1, "com.eg.shareduicomponents.rewardsactivity.TierDescription (TripElementsSheet.kt:131)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-673567370, true, new b(rewardTierDescriptionFragment), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "RewardsTripElementsTierDescriptionCard"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25310c1.m75109z(rewardTierDescriptionFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m75109z(RewardTierDescriptionFragment rewardTierDescriptionFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75108y(rewardTierDescriptionFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
