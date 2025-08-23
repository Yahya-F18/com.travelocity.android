package zz1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.ContentSizeConfig;
import c02.EnumC7309j;
import c02.GuestRatingBadgeConfig;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import dq1.C22960f;
import e02.C23804p;
import ge.EgdsBadge;
import ge.EgdsStandardBadge;
import j02.C35893h;
import jo.DiscoveryCard;
import jo.DiscoveryCardBadges;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryDetailsList;
import jo.DiscoveryHeading;
import jo.DiscoveryRatingSummary;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l02.C42587f;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s30.TripsSaveItem;
import sy.PropertyPrice;
import t02.C71291s;
import u02.C74624o;
import vq1.C78219b;
import vq1.C78233p;
import vq1.ComposableSize;
import vq1.ScreenBorderRatio;
import x02.C81263e;
import yz1.C86394b;
import yz1.EnumC86395c;
import z20.AdTransparencyTrigger;
import zz1.InterfaceC89010v;

/* compiled from: GenericDiscoveryCard.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a{\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a3\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aK\u0010 \u001a\u00020\b*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b \u0010!\u001a7\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010$\u001a\u00020\b*\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b$\u0010%\u001a/\u0010(\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u001bH\u0003¢\u0006\u0004\b(\u0010)\u001a/\u0010*\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001bH\u0003¢\u0006\u0004\b*\u0010+\u001a'\u0010,\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001a7\u00100\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001bH\u0003¢\u0006\u0004\b0\u00101\u001a/\u00102\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001bH\u0003¢\u0006\u0004\b2\u0010+\u001a;\u00103\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b3\u00104\u001a'\u00105\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001bH\u0001¢\u0006\u0004\b5\u00106\u001aA\u0010:\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0001¢\u0006\u0004\b:\u0010;¨\u0006>²\u0006\u000e\u0010<\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010=\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzz1/w;", "cardsProperties", "Ljo/b2;", "cardData", "", "pageIndex", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Landroidx/compose/ui/Modifier;", "modifier", "tabIndex", "Lzz1/v;", "missingHeight", "Lkotlin/Function0;", "onImageLoaded", "onImageError", "G", "(Lzz1/w;Ljo/b2;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Lzz1/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ljo/b2$p;", "uniqueness", "W", "(Ljo/b2$p;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "s0", "(Ljo/b2;ILkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/layout/q;", "", "withRatingTheme", "Lc02/f;", "config", "withPrice", "b0", "(Landroidx/compose/foundation/layout/q;ZLc02/f;Ljo/b2;ILzz1/w;ZLzz1/v;Landroidx/compose/runtime/a;I)V", "Z", "(Lc02/f;ZLjo/b2;ILzz1/w;Landroidx/compose/runtime/a;I)V", "j0", "(Landroidx/compose/foundation/layout/q;Lzz1/v;Landroidx/compose/runtime/a;I)V", "cardConfig", "shouldFocusIndividualComponents", "d0", "(Ljo/b2;Lc02/f;IZLandroidx/compose/runtime/a;I)V", "C", "(Ljo/b2;ILc02/f;ZLandroidx/compose/runtime/a;I)V", "f0", "(Ljo/b2;Lc02/f;ILandroidx/compose/runtime/a;I)V", "Lc02/j;", ListElement.JSON_PROPERTY_ORIENTATION, "E", "(Ljo/b2;Lc02/j;ILc02/f;ZLandroidx/compose/runtime/a;I)V", "U", "l0", "(Ljo/b2;Lkotlin/jvm/functions/Function1;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "y", "(Landroidx/compose/ui/Modifier;Ljo/b2;ZLandroidx/compose/runtime/a;I)V", "Lc02/u;", "guestRatingBadgeConfig", "shouldShowRatingAndPriceInSingleLine", "h0", "(Landroidx/compose/ui/Modifier;Ljo/b2;ILc02/u;ZZLandroidx/compose/runtime/a;II)V", "cardHeight", "cardWidth", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zz1.f1 */
/* loaded from: classes19.dex */
public final class C88979f1 {

    /* compiled from: GenericDiscoveryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zz1.f1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryCardsProperties f367936d;

        /* renamed from: e */
        public final /* synthetic */ ContentSizeConfig f367937e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryCard f367938f;

        /* renamed from: g */
        public final /* synthetic */ int f367939g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f367940h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f367941i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f367942j;

        /* renamed from: k */
        public final /* synthetic */ boolean f367943k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC89010v f367944l;

        /* renamed from: m */
        public final /* synthetic */ boolean f367945m;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DiscoveryCardsProperties discoveryCardsProperties, ContentSizeConfig contentSizeConfig, DiscoveryCard discoveryCard, int i14, Function0<Unit> function0, Function0<Unit> function02, Function1<? super AbstractC7318s, Unit> function1, boolean z14, InterfaceC89010v interfaceC89010v, boolean z15) {
            this.f367936d = discoveryCardsProperties;
            this.f367937e = contentSizeConfig;
            this.f367938f = discoveryCard;
            this.f367939g = i14;
            this.f367940h = function0;
            this.f367941i = function02;
            this.f367942j = function1;
            this.f367943k = z14;
            this.f367944l = interfaceC89010v;
            this.f367945m = z15;
        }

        /* renamed from: a */
        public final void m279582a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(978125452, i14, -1, "com.eg.shareduicomponents.discovery.card.GenericDiscoveryCard.<anonymous> (GenericDiscoveryCard.kt:138)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            DiscoveryCardsProperties discoveryCardsProperties = this.f367936d;
            ContentSizeConfig contentSizeConfig = this.f367937e;
            DiscoveryCard discoveryCard = this.f367938f;
            int i15 = this.f367939g;
            Function0<Unit> function0 = this.f367940h;
            Function0<Unit> function02 = this.f367941i;
            Function1<AbstractC7318s, Unit> function1 = this.f367942j;
            boolean z14 = this.f367943k;
            InterfaceC89010v interfaceC89010v = this.f367944l;
            boolean z15 = this.f367945m;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C42587f.m134182e(discoveryCard, contentSizeConfig.getImageBorder(), null, null, discoveryCardsProperties.getDefaultAspectRatio(), i15, function0, function02, null, discoveryCardsProperties.getShouldFocusIndividualComponents(), interfaceC3048a, 0, 268);
            C88979f1.m279560l0(discoveryCard, function1, i15, c2024l.mo7508d(companion, companion2.m12811n()), interfaceC3048a, 0);
            C88979f1.m279580y(c2024l.mo7508d(companion, companion2.m12801d()), discoveryCard, discoveryCardsProperties.getShouldFocusIndividualComponents(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier cardPaddingModifier = discoveryCardsProperties.getCardPaddingModifier();
            if (cardPaddingModifier == null) {
                cardPaddingModifier = contentSizeConfig.getContentSizePadding().getCardPadding();
            }
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, cardPaddingModifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            boolean shouldFocusIndividualComponents = discoveryCardsProperties.getShouldFocusIndividualComponents();
            int i16 = AbstractC52073a.f208120e;
            C88979f1.m279531U(discoveryCard, i15, contentSizeConfig, shouldFocusIndividualComponents, interfaceC3048a, i16 << 6);
            interfaceC3048a.mo12271u(-185276829);
            if (!z14) {
                C88979f1.m279556j0(c2044s, interfaceC89010v, interfaceC3048a, 6);
            }
            interfaceC3048a.mo12262r();
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
            DiscoveryCard.Uniqueness uniqueness = onGenericDiscoveryCard != null ? onGenericDiscoveryCard.getUniqueness() : null;
            Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C88979f1.m279533W(uniqueness, C1998d1.m7351n(modifierM7573h2, c18518c.m48120B5(interfaceC3048a, i17), c18518c.m48120B5(interfaceC3048a, i17), c18518c.m48120B5(interfaceC3048a, i17), c18518c.m48517z5(interfaceC3048a, i17)), interfaceC3048a, 0, 0);
            C88979f1.m279515E(discoveryCard, discoveryCardsProperties.getDetailsListOrientation(), i15, contentSizeConfig, discoveryCardsProperties.getShouldFocusIndividualComponents(), interfaceC3048a, i16 << 9);
            if (discoveryCardsProperties.getShouldShowRatingAndPriceInSingleLine()) {
                interfaceC3048a.mo12271u(-1447537337);
                C88979f1.m279536Z(contentSizeConfig, z15, discoveryCard, i15, discoveryCardsProperties, interfaceC3048a, i16 | ((ScreenBorderRatio.f320522e | i16) << 12));
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1447190478);
                C88979f1.m279540b0(c2044s, z15, contentSizeConfig, discoveryCard, i15, discoveryCardsProperties, z14, interfaceC89010v, interfaceC3048a, (i16 << 6) | 6 | ((ScreenBorderRatio.f320522e | i16) << 15));
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279582a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GenericDiscoveryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zz1.f1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f367946d;

        public b(String str) {
            this.f367946d = str;
        }

        /* renamed from: a */
        public final void m279583a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(179697854, i14, -1, "com.eg.shareduicomponents.discovery.card.HighLight.<anonymous> (GenericDiscoveryCard.kt:233)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b));
            C18465v0.m46468a(this.f367946d, new AbstractC52073a.b(null, null, 0, null, 15, null), modifierM7348k, C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048a, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279583a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m279511A(DiscoveryCardBadges.AdBadge adBadge, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsStandardBadge egdsStandardBadge = adBadge.getEgdsStandardBadge();
        String text = egdsStandardBadge != null ? egdsStandardBadge.getText() : null;
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(semantics, text);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m279512B(Modifier modifier, DiscoveryCard discoveryCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279580y(modifier, discoveryCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m279513C(final DiscoveryCard discoveryCard, final int i14, final ContentSizeConfig contentSizeConfig, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        DiscoveryCard.Badges badges;
        DiscoveryCardBadges discoveryCardBadges;
        DiscoveryCardBadges.Price price;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-927297952);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-927297952, i16, -1, "com.eg.shareduicomponents.discovery.card.BadgePrice (GenericDiscoveryCard.kt:372)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
            EgdsBadge egdsBadge = (onGenericDiscoveryCard == null || (badges = onGenericDiscoveryCard.getBadges()) == null || (discoveryCardBadges = badges.getDiscoveryCardBadges()) == null || (price = discoveryCardBadges.getPrice()) == null) ? null : price.getEgdsBadge();
            if (egdsBadge != null) {
                C86394b.m271118b(egdsBadge, EnumC86395c.f356560e, String.valueOf(i14), 0, contentSizeConfig.getAlignment(), FocusableKt.m6657c(contentSizeConfig.getContentSizePadding().getBadgePricePadding(), z14, null, 2, null), interfaceC3048aMo12172C, 3120, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279514D(discoveryCard, i14, contentSizeConfig, z14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m279514D(DiscoveryCard discoveryCard, int i14, ContentSizeConfig contentSizeConfig, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279513C(discoveryCard, i14, contentSizeConfig, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m279515E(final DiscoveryCard discoveryCard, EnumC7309j enumC7309j, final int i14, final ContentSizeConfig contentSizeConfig, boolean z14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        EnumC7309j enumC7309j2;
        final boolean z15;
        DiscoveryCard.DetailsList detailsList;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1586399970);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC7309j) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= (i15 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            enumC7309j2 = enumC7309j;
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1586399970, i16, -1, "com.eg.shareduicomponents.discovery.card.DetailsList (GenericDiscoveryCard.kt:410)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
            DiscoveryDetailsList discoveryDetailsList = (onGenericDiscoveryCard == null || (detailsList = onGenericDiscoveryCard.getDetailsList()) == null) ? null : detailsList.getDiscoveryDetailsList();
            if (discoveryDetailsList == null) {
                enumC7309j2 = enumC7309j;
                z15 = z14;
            } else {
                enumC7309j2 = enumC7309j;
                C23804p.m69888A(discoveryDetailsList, enumC7309j2, String.valueOf(i14), contentSizeConfig.getContentSizePadding().getDetailsListPadding(), z14, interfaceC3048aMo12172C, i16 & 57456, 0);
                z15 = z14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final EnumC7309j enumC7309j3 = enumC7309j2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279516F(discoveryCard, enumC7309j3, i14, contentSizeConfig, z15, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m279516F(DiscoveryCard discoveryCard, EnumC7309j enumC7309j, int i14, ContentSizeConfig contentSizeConfig, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279515E(discoveryCard, enumC7309j, i14, contentSizeConfig, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279517G(@org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r33, @org.jetbrains.annotations.NotNull final jo.DiscoveryCard r34, int r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r36, androidx.compose.p019ui.Modifier r37, java.lang.Integer r38, zz1.InterfaceC89010v r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.C88979f1.m279517G(zz1.w, jo.b2, int, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, java.lang.Integer, zz1.v, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m279518H() {
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m279519I(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: J */
    public static final Modifier m279520J(String str, final DiscoveryCard discoveryCard, final int i14, final Function1 function1, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78219b.m245650d(conditional, str, null, 0.0f, true, 0L, new Function0() { // from class: zz1.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C88979f1.m279521K(discoveryCard, i14, function1);
            }
        }, 22, null);
    }

    /* renamed from: K */
    public static final Unit m279521K(DiscoveryCard discoveryCard, int i14, Function1 function1) {
        m279574s0(discoveryCard, i14, function1);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Modifier m279522L(DiscoveryCardsProperties discoveryCardsProperties, String str, final InterfaceC53434f1 interfaceC53434f1, final InterfaceC53434f1 interfaceC53434f12, final DiscoveryCard discoveryCard, final int i14, final Function1 function1, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78233p.m245735z(C78233p.m245708A(C3343t0.m14150a(conditional, new Function1() { // from class: zz1.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C88979f1.m279523M(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
            }
        })), str, new ComposableSize(m279528R(interfaceC53434f1), m279530T(interfaceC53434f12)), false, discoveryCardsProperties.getReportOnNewRecomposition(), discoveryCardsProperties.getShouldBeFullyVisibleForTracking(), discoveryCardsProperties.getScreenBorderRatio(), new Function0() { // from class: zz1.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C88979f1.m279524N(discoveryCard, i14, function1);
            }
        }, 4, null);
    }

    /* renamed from: M */
    public static final Unit m279523M(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m279529S(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m279519I(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m279524N(DiscoveryCard discoveryCard, int i14, Function1 function1) {
        m279574s0(discoveryCard, i14, function1);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m279525O(DiscoveryCard discoveryCard, Function1 function1, int i14) {
        DiscoveryCard.CardAction cardAction;
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
        if (onGenericDiscoveryCard != null && (cardAction = onGenericDiscoveryCard.getCardAction()) != null) {
            function1.invoke(new AbstractC7318s.j(cardAction, i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m279526P(DiscoveryCardsProperties discoveryCardsProperties, DiscoveryCard discoveryCard, int i14, Function1 function1, Modifier modifier, Integer num, InterfaceC89010v interfaceC89010v, Function0 function0, Function0 function02, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m279517G(discoveryCardsProperties, discoveryCard, i14, function1, modifier, num, interfaceC89010v, function0, function02, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m279527Q() {
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final int m279528R(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: S */
    public static final void m279529S(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: T */
    public static final int m279530T(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: U */
    public static final void m279531U(DiscoveryCard discoveryCard, final int i14, final ContentSizeConfig contentSizeConfig, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15) {
        final DiscoveryCard discoveryCard2;
        int i16;
        DiscoveryCard.StarRating starRating;
        DiscoveryCard.Heading heading;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(565063520);
        if ((i15 & 6) == 0) {
            discoveryCard2 = discoveryCard;
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard2) ? 4 : 2) | i15;
        } else {
            discoveryCard2 = discoveryCard;
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(565063520, i16, -1, "com.eg.shareduicomponents.discovery.card.Heading (GenericDiscoveryCard.kt:428)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard2.getOnGenericDiscoveryCard();
            DiscoveryHeading discoveryHeading = (onGenericDiscoveryCard == null || (heading = onGenericDiscoveryCard.getHeading()) == null) ? null : heading.getDiscoveryHeading();
            if (discoveryHeading != null) {
                DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard2 = discoveryCard2.getOnGenericDiscoveryCard();
                C35893h.m107272q(discoveryHeading, String.valueOf(i14), FocusableKt.m6657c(contentSizeConfig.getContentSizePadding().getHeadingPadding(), z14, null, 2, null), contentSizeConfig.getContentSizeStyle().getTitleStyle(), null, null, (onGenericDiscoveryCard2 == null || (starRating = onGenericDiscoveryCard2.getStarRating()) == null) ? null : starRating.getEgdsIconRating(), false, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 9, 176);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279532V(discoveryCard2, i14, contentSizeConfig, z14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m279532V(DiscoveryCard discoveryCard, int i14, ContentSizeConfig contentSizeConfig, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279531U(discoveryCard, i14, contentSizeConfig, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279533W(final jo.DiscoveryCard.Uniqueness r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.C88979f1.m279533W(jo.b2$p, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m279534X(DiscoveryCard.Uniqueness uniqueness, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279533W(uniqueness, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m279535Y(DiscoveryCard.Uniqueness uniqueness, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279533W(uniqueness, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m279536Z(@NotNull final ContentSizeConfig config, final boolean z14, @NotNull final DiscoveryCard cardData, final int i14, @NotNull final DiscoveryCardsProperties cardsProperties, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        DiscoveryCard discoveryCard;
        int i17;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(cardsProperties, "cardsProperties");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2067816127);
        if ((i15 & 6) == 0) {
            i16 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(config) : interfaceC3048aMo12172C.mo12203Q(config) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(cardData) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= (32768 & i15) == 0 ? interfaceC3048aMo12172C.mo12268t(cardsProperties) : interfaceC3048aMo12172C.mo12203Q(cardsProperties) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2067816127, i16, -1, "com.eg.shareduicomponents.discovery.card.LoadRatingAndPriceAlignedInALine (GenericDiscoveryCard.kt:290)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(companion2, "rating badge and price row"), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, c2038p1.mo7513c(C2043r1.m7571f(C3519q2.m15206a(companion2, "discovery rating badge section"), 0.0f, 1, null), companion3.m12798a()), 0.4f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-608968881);
                i17 = 0;
                discoveryCard = cardData;
                companion = companion2;
                m279552h0(C1998d1.m7352o(companion2, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), discoveryCard, i14, cardsProperties.getGuestRatingBadgeConfig(), cardsProperties.getShouldShowRatingAndPriceInSingleLine(), cardsProperties.getShouldFocusIndividualComponents(), interfaceC3048aMo12172C, ((i16 >> 3) & 1008) | (AbstractC52073a.f208120e << 9), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                discoveryCard = cardData;
                i17 = 0;
                companion = companion2;
                interfaceC3048aMo12172C.mo12271u(-608449600);
                m279548f0(discoveryCard, config, i14, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (AbstractC52073a.f208120e << 3) | ((i16 << 3) & 112) | ((i16 >> 3) & 896));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(companion, "discovery price details section"), 0.6f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, i17);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e2);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            boolean shouldFocusIndividualComponents = cardsProperties.getShouldFocusIndividualComponents();
            int i18 = i16 >> 6;
            int i19 = i18 & 14;
            int i24 = i18 & WebSocketProtocol.PAYLOAD_SHORT;
            int i25 = AbstractC52073a.f208120e;
            int i26 = i16;
            m279513C(discoveryCard, i14, config, shouldFocusIndividualComponents, interfaceC3048aMo12172C, i24 | (i25 << 6) | ((i16 << 6) & 896));
            m279544d0(cardData, config, i14, cardsProperties.getShouldFocusIndividualComponents(), interfaceC3048aMo12172C, (i25 << 3) | i19 | ((i26 << 3) & 112) | ((i26 >> 3) & 896));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279538a0(config, z14, cardData, i14, cardsProperties, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m279538a0(ContentSizeConfig contentSizeConfig, boolean z14, DiscoveryCard discoveryCard, int i14, DiscoveryCardsProperties discoveryCardsProperties, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279536Z(contentSizeConfig, z14, discoveryCard, i14, discoveryCardsProperties, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m279540b0(final InterfaceC2039q interfaceC2039q, final boolean z14, final ContentSizeConfig contentSizeConfig, final DiscoveryCard discoveryCard, final int i14, final DiscoveryCardsProperties discoveryCardsProperties, final boolean z15, final InterfaceC89010v interfaceC89010v, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        DiscoveryCard discoveryCard2 = discoveryCard;
        int i18 = i14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2079654954);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(discoveryCard2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i18) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= (262144 & i15) == 0 ? interfaceC3048aMo12172C.mo12268t(discoveryCardsProperties) : interfaceC3048aMo12172C.mo12203Q(discoveryCardsProperties) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i15) == 0) {
            i16 |= (16777216 & i15) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC89010v) : interfaceC3048aMo12172C.mo12203Q(interfaceC89010v) ? 8388608 : 4194304;
        }
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2079654954, i16, -1, "com.eg.shareduicomponents.discovery.card.LoadRatingAndPriceInAColumn (GenericDiscoveryCard.kt:264)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(525073257);
                i17 = i16;
                m279552h0(contentSizeConfig.getContentSizePadding().getRatingPadding(), discoveryCard2, i18, discoveryCardsProperties.getGuestRatingBadgeConfig(), false, discoveryCardsProperties.getShouldFocusIndividualComponents(), interfaceC3048aMo12172C, ((i16 >> 6) & 1008) | (AbstractC52073a.f208120e << 9), 16);
                discoveryCard2 = discoveryCard2;
                i18 = i18;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                i17 = i16;
                interfaceC3048aMo12172C.mo12271u(525415218);
                m279548f0(discoveryCard2, contentSizeConfig, i18, interfaceC3048aMo12172C, ((i17 >> 9) & 14) | (AbstractC52073a.f208120e << 3) | ((i17 >> 3) & 112) | ((i17 >> 6) & 896));
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12271u(-2061259311);
            if (z15) {
                m279556j0(interfaceC2039q, interfaceC89010v, interfaceC3048aMo12172C, (i17 & 14) | ((i17 >> 18) & 112));
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean shouldFocusIndividualComponents = discoveryCardsProperties.getShouldFocusIndividualComponents();
            int i19 = i17 >> 9;
            int i24 = i19 & 14;
            int i25 = i19 & WebSocketProtocol.PAYLOAD_SHORT;
            int i26 = AbstractC52073a.f208120e;
            m279513C(discoveryCard2, i18, contentSizeConfig, shouldFocusIndividualComponents, interfaceC3048aMo12172C, i25 | (i26 << 6) | (i17 & 896));
            m279544d0(discoveryCard, contentSizeConfig, i14, discoveryCardsProperties.getShouldFocusIndividualComponents(), interfaceC3048aMo12172C, (i26 << 3) | i24 | ((i17 >> 3) & 112) | ((i17 >> 6) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279542c0(interfaceC2039q, z14, contentSizeConfig, discoveryCard, i14, discoveryCardsProperties, z15, interfaceC89010v, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m279542c0(InterfaceC2039q interfaceC2039q, boolean z14, ContentSizeConfig contentSizeConfig, DiscoveryCard discoveryCard, int i14, DiscoveryCardsProperties discoveryCardsProperties, boolean z15, InterfaceC89010v interfaceC89010v, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279540b0(interfaceC2039q, z14, contentSizeConfig, discoveryCard, i14, discoveryCardsProperties, z15, interfaceC89010v, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m279544d0(DiscoveryCard discoveryCard, final ContentSizeConfig contentSizeConfig, final int i14, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15) {
        DiscoveryCard discoveryCard2;
        int i16;
        int i17;
        Modifier priceWithoutBadgePadding;
        InterfaceC3048a interfaceC3048a2;
        DiscoveryCard.Badges badges;
        DiscoveryCardBadges discoveryCardBadges;
        DiscoveryCard.LegacyPrice legacyPrice;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-189363079);
        if ((i15 & 6) == 0) {
            discoveryCard2 = discoveryCard;
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard2) ? 4 : 2) | i15;
        } else {
            discoveryCard2 = discoveryCard;
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 256 : 128;
        } else {
            i17 = i14;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-189363079, i16, -1, "com.eg.shareduicomponents.discovery.card.Price (GenericDiscoveryCard.kt:344)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard2.getOnGenericDiscoveryCard();
            PropertyPrice propertyPrice = (onGenericDiscoveryCard == null || (legacyPrice = onGenericDiscoveryCard.getLegacyPrice()) == null) ? null : legacyPrice.getPropertyPrice();
            if (propertyPrice == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard2 = discoveryCard2.getOnGenericDiscoveryCard();
                boolean z15 = ((onGenericDiscoveryCard2 == null || (badges = onGenericDiscoveryCard2.getBadges()) == null || (discoveryCardBadges = badges.getDiscoveryCardBadges()) == null) ? null : discoveryCardBadges.getPrice()) != null;
                if (z15) {
                    priceWithoutBadgePadding = contentSizeConfig.getContentSizePadding().getPriceWithBadgePadding();
                } else {
                    if (z15) {
                        throw new NoWhenBranchMatchedException();
                    }
                    priceWithoutBadgePadding = contentSizeConfig.getContentSizePadding().getPriceWithoutBadgePadding();
                }
                String strValueOf = String.valueOf(i17);
                InterfaceC3070c.b alignment = contentSizeConfig.getAlignment();
                Modifier modifierM6657c = FocusableKt.m6657c(priceWithoutBadgePadding, z14, null, 2, null);
                C42759h c42759hM134760k = C42759h.m134760k(contentSizeConfig.getContentSizePadding().getStrikeOutPriceTopPadding());
                AbstractC52073a leadPriceStyle = contentSizeConfig.getContentSizeStyle().getLeadPriceStyle();
                AbstractC52073a sharedUiLeadPriceStyle = contentSizeConfig.getContentSizeStyle().getSharedUiLeadPriceStyle();
                int i18 = AbstractC52073a.f208120e;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C71291s.m222963f(propertyPrice, strValueOf, alignment, null, null, modifierM6657c, c42759hM134760k, null, leadPriceStyle, null, null, null, null, false, null, sharedUiLeadPriceStyle, interfaceC3048a2, i18 << 24, i18 << 15, 32408);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final DiscoveryCard discoveryCard3 = discoveryCard2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279546e0(discoveryCard3, contentSizeConfig, i14, z14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m279546e0(DiscoveryCard discoveryCard, ContentSizeConfig contentSizeConfig, int i14, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279544d0(discoveryCard, contentSizeConfig, i14, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m279548f0(final DiscoveryCard discoveryCard, final ContentSizeConfig contentSizeConfig, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        DiscoveryCard.Rating rating;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1200146459);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(contentSizeConfig) : interfaceC3048aMo12172C.mo12203Q(contentSizeConfig) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1200146459, i16, -1, "com.eg.shareduicomponents.discovery.card.Rating (GenericDiscoveryCard.kt:392)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
            DiscoveryRatingSummary discoveryRatingSummary = (onGenericDiscoveryCard == null || (rating = onGenericDiscoveryCard.getRating()) == null) ? null : rating.getDiscoveryRatingSummary();
            if (discoveryRatingSummary != null) {
                C74624o.m234728d(discoveryRatingSummary, String.valueOf(i14), contentSizeConfig.getContentSizePadding().getRatingPadding(), contentSizeConfig.getContentSizeStyle().getRatingStyle(), null, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 9, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279550g0(discoveryCard, contentSizeConfig, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m279550g0(DiscoveryCard discoveryCard, ContentSizeConfig contentSizeConfig, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279548f0(discoveryCard, contentSizeConfig, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279552h0(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final jo.DiscoveryCard r19, final int r20, @org.jetbrains.annotations.NotNull final c02.GuestRatingBadgeConfig r21, boolean r22, final boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.C88979f1.m279552h0(androidx.compose.ui.Modifier, jo.b2, int, c02.u, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i0 */
    public static final Unit m279554i0(Modifier modifier, DiscoveryCard discoveryCard, int i14, GuestRatingBadgeConfig guestRatingBadgeConfig, boolean z14, boolean z15, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m279552h0(modifier, discoveryCard, i14, guestRatingBadgeConfig, z14, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m279556j0(@NotNull InterfaceC2039q interfaceC2039q, @NotNull final InterfaceC89010v missingHeight, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC2039q interfaceC2039q2;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        Intrinsics.checkNotNullParameter(missingHeight, "missingHeight");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-297561584);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(missingHeight) : interfaceC3048aMo12172C.mo12203Q(missingHeight) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC2039q2 = interfaceC2039q;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-297561584, i15, -1, "com.eg.shareduicomponents.discovery.card.Spacer (GenericDiscoveryCard.kt:331)");
            }
            if (Intrinsics.m123810e(missingHeight, InterfaceC89010v.a.f368051a)) {
                interfaceC3048aMo12172C.mo12271u(1060071047);
                interfaceC2039q2 = interfaceC2039q;
                C2049t1.m7612a(InterfaceC2039q.m7546b(interfaceC2039q2, Modifier.INSTANCE, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC2039q2 = interfaceC2039q;
                if (!(missingHeight instanceof InterfaceC89010v.Static)) {
                    interfaceC3048aMo12172C.mo12271u(1060069008);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1060073497);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, ((InterfaceC89010v.Static) missingHeight).getHeight()), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279558k0(interfaceC2039q2, missingHeight, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m279558k0(InterfaceC2039q interfaceC2039q, InterfaceC89010v interfaceC89010v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279556j0(interfaceC2039q, interfaceC89010v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m279560l0(final DiscoveryCard discoveryCard, Function1<? super AbstractC7318s, Unit> function1, final int i14, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Function1<? super AbstractC7318s, Unit> function12;
        final Modifier modifier2;
        DiscoveryCard.TripSaveItem tripSaveItem;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2038658109);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(discoveryCard) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2038658109, i16, -1, "com.eg.shareduicomponents.discovery.card.TripSaveItem (GenericDiscoveryCard.kt:447)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
            TripsSaveItem tripsSaveItem = (onGenericDiscoveryCard == null || (tripSaveItem = onGenericDiscoveryCard.getTripSaveItem()) == null) ? null : tripSaveItem.getTripsSaveItem();
            if (tripsSaveItem == null) {
                function12 = function1;
                modifier2 = modifier;
            } else {
                function12 = function1;
                C81263e.m256927c(tripsSaveItem, modifier, function12, null, String.valueOf(i14), interfaceC3048aMo12172C, ((i16 >> 6) & 112) | ((i16 << 3) & 896), 8);
                modifier2 = modifier;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super AbstractC7318s, Unit> function13 = function12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279562m0(discoveryCard, function13, i14, modifier2, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m279562m0(DiscoveryCard discoveryCard, Function1 function1, int i14, Modifier modifier, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279560l0(discoveryCard, function1, i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final void m279574s0(DiscoveryCard discoveryCard, int i14, Function1<? super AbstractC7318s, Unit> function1) {
        DiscoveryCard.Impression impression;
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
        if (onGenericDiscoveryCard == null || (impression = onGenericDiscoveryCard.getImpression()) == null || (discoveryClientSideAnalytics = impression.getDiscoveryClientSideAnalytics()) == null) {
            return;
        }
        function1.invoke(new AbstractC7318s.l(discoveryClientSideAnalytics, i14));
    }

    /* renamed from: y */
    public static final void m279580y(@NotNull final Modifier modifier, @NotNull final DiscoveryCard cardData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DiscoveryCard.Badges badges;
        DiscoveryCardBadges discoveryCardBadges;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1270294270);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cardData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1270294270, i15, -1, "com.eg.shareduicomponents.discovery.card.AdBadge (GenericDiscoveryCard.kt:463)");
            }
            DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = cardData.getOnGenericDiscoveryCard();
            final DiscoveryCardBadges.AdBadge adBadge = (onGenericDiscoveryCard == null || (badges = onGenericDiscoveryCard.getBadges()) == null || (discoveryCardBadges = badges.getDiscoveryCardBadges()) == null) ? null : discoveryCardBadges.getAdBadge();
            if (adBadge != null) {
                AdTransparencyTrigger adTransparencyTrigger = adBadge.getAdTransparencyTrigger();
                EgdsStandardBadge egdsStandardBadge = adBadge.getEgdsStandardBadge();
                String text = egdsStandardBadge != null ? egdsStandardBadge.getText() : null;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7348k = C1998d1.m7348k(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
                interfaceC3048aMo12172C.mo12271u(-962907300);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(adBadge);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: zz1.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C88979f1.m279581z(adBadge, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null), z14, null, 2, null);
                Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048aMo12172C.mo12271u(-962900068);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(adBadge);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: zz1.d1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C88979f1.m279511A(adBadge, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C22960f.m67283b(adTransparencyTrigger, text, modifierM6657c, FocusableKt.m6657c(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null), z14, null, 2, null), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zz1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88979f1.m279512B(modifier, cardData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m279581z(DiscoveryCardBadges.AdBadge adBadge, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsStandardBadge egdsStandardBadge = adBadge.getEgdsStandardBadge();
        String text = egdsStandardBadge != null ? egdsStandardBadge.getText() : null;
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(semantics, text);
        return Unit.f159932a;
    }
}
