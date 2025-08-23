package m02;

import a02.C0047d;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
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
import b02.CollectionTabCarouselUIConfiguration;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dd3.EnumC21643f;
import ge.EgdsStandardBadge;
import i02.C33459m;
import i02.C33462p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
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
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.InterfaceC45785n0;
import n02.InterfaceC53526a;
import na3.AbstractC53901a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryFlightCollectionQuery;
import p189du.CollectionHeroTile;
import p189du.CollectionOfferTile;
import p189du.IncentivesActionLinkFragment;
import p189du.OnTermsAndConditions;
import p189du.TermsAndConditionsDialog;
import p396l2.C42769r;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: DiscoveryFlightModule.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aY\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001ae\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u00172\u0006\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u001fH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00020\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b#\u0010$\u001a1\u0010%\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*\u001a3\u0010,\u001a\u00020\t2\u0006\u0010'\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b,\u0010-\u001aa\u0010/\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u00072\b\u0010.\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u000fH\u0003¢\u0006\u0004\b/\u00100\u001aM\u00103\u001a\u00020\t2\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¢\u0006\u0004\b3\u00104\u001a\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00105\u001a\u00020 H\u0002¢\u0006\u0004\b7\u00108\u001a\u001f\u00109\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b9\u0010:¨\u0006=²\u0006\u000e\u0010;\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010<\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lbu/b$e;", "result", "Lb02/g;", "uiConfiguration", "Lkotlin/Function1;", "Ln02/a;", "", "onClickstreamEvent", "Lm02/n0;", "onInteraction", "G", "(Landroidx/compose/ui/Modifier;Luz2/d;Lb02/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "c0", "(Luz2/d;)Z", "Ldu/s;", "cardContent", "", "tabIndex", "carouselIndex", "", "carouselItems", "isV2Design", "S", "(Ldu/s;IILjava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Z", "(Ljava/util/List;)Ljava/lang/String;", "Luz2/d$c;", "Lbu/b$b;", "f0", "(Luz2/d$c;)Lbu/b$b;", "a0", "(Luz2/d;)Ljava/lang/String;", "X", "(Luz2/d;Lkotlin/jvm/functions/Function1;)V", "data", "Ldu/b;", "b0", "(Lbu/b$b;)Ldu/b;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "e0", "(Lbu/b$b;ILkotlin/jvm/functions/Function1;)V", "badgeSize", "u", "(Ldu/s;Lkotlin/jvm/functions/Function1;IILkotlin/jvm/functions/Function1;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Lbu/b$l;", "contentHolders", "d0", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "carousel", "Lm02/d2;", "Y", "(Lbu/b$b;)Lm02/d2;", "U", "(Landroidx/compose/ui/Modifier;Lb02/g;Landroidx/compose/runtime/a;I)V", "cardHeight", "cardWidth", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.m0 */
/* loaded from: classes19.dex */
public final class C45781m0 {

    /* compiled from: DiscoveryFlightModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.m0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f183833d;

        /* renamed from: e */
        public final /* synthetic */ CollectionTabCarouselUIConfiguration f183834e;

        public a(Modifier modifier, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration) {
            this.f183833d = modifier;
            this.f183834e = collectionTabCarouselUIConfiguration;
        }

        /* renamed from: a */
        public final void m144249a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2024002428, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryFlightModule.<anonymous> (DiscoveryFlightModule.kt:111)");
            }
            C45781m0.m144211U(this.f183833d, this.f183834e, interfaceC3048a, AbstractC53901a.f216053a << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144249a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryFlightModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.m0$b */
    public static final class b implements Function6<CollectionOfferTile, Integer, Integer, List<? extends CollectionOfferTile>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f183835d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f183836e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC45785n0, Unit> f183837f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(boolean z14, Function1<? super InterfaceC53526a, Unit> function1, Function1<? super InterfaceC45785n0, Unit> function12) {
            this.f183835d = z14;
            this.f183836e = function1;
            this.f183837f = function12;
        }

        /* renamed from: a */
        public final void m144250a(CollectionOfferTile cardContent, int i14, int i15, List<CollectionOfferTile> carouselItems, InterfaceC3048a interfaceC3048a, int i16) {
            Intrinsics.checkNotNullParameter(cardContent, "cardContent");
            Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
            if (C3049b.m12463J()) {
                C3049b.m12472S(55683416, i16, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryFlightModule.<anonymous> (DiscoveryFlightModule.kt:87)");
            }
            C45781m0.m144209S(cardContent, i14, i15, carouselItems, this.f183835d, this.f183836e, this.f183837f, interfaceC3048a, i16 & 8190);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(CollectionOfferTile collectionOfferTile, Integer num, Integer num2, List<? extends CollectionOfferTile> list, InterfaceC3048a interfaceC3048a, Integer num3) {
            m144250a(collectionOfferTile, num.intValue(), num2.intValue(), list, interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m144191A(CollectionOfferTile collectionOfferTile, Function1 function1) {
        IncentivesActionLinkFragment.PresentedAnalytics presentedAnalytics = collectionOfferTile.getCardLink().getIncentivesActionLinkFragment().getPresentedAnalytics();
        function1.invoke(new InterfaceC53526a.e(presentedAnalytics != null ? presentedAnalytics.getCollectionClickstreamAnalytics() : null));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m144192B(CollectionOfferTile collectionOfferTile, Function1 function1, Function1 function12) {
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = collectionOfferTile.getCardLink().getIncentivesActionLinkFragment().getSelectedAnalytics();
        function1.invoke(new InterfaceC53526a.f(selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null));
        function12.invoke(new InterfaceC45785n0.b(collectionOfferTile));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m144193C(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m144245w(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m144247y(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m144194D(CollectionOfferTile collectionOfferTile, Function1 function1) {
        IncentivesActionLinkFragment.PresentedAnalytics presentedAnalytics = collectionOfferTile.getCardLink().getIncentivesActionLinkFragment().getPresentedAnalytics();
        function1.invoke(new InterfaceC53526a.e(presentedAnalytics != null ? presentedAnalytics.getCollectionClickstreamAnalytics() : null));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m144195E(CollectionOfferTile collectionOfferTile, Function1 function1, Function1 function12) {
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = collectionOfferTile.getCardLink().getIncentivesActionLinkFragment().getSelectedAnalytics();
        function1.invoke(new InterfaceC53526a.f(selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null));
        function12.invoke(new InterfaceC45785n0.b(collectionOfferTile));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m144196F(CollectionOfferTile collectionOfferTile, Function1 function1, int i14, int i15, Function1 function12, String str, boolean z14, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144243u(collectionOfferTile, function1, i14, i15, function12, str, z14, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144197G(androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p046bu.DiscoveryFlightCollectionQuery.Data> r27, b02.CollectionTabCarouselUIConfiguration r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super n02.InterfaceC53526a, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super m02.InterfaceC45785n0, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45781m0.m144197G(androidx.compose.ui.Modifier, uz2.d, b02.g, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m144198H(AbstractC76863d abstractC76863d, Function1 function1) {
        m144214X(abstractC76863d, function1);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final List m144199I(List contentHolders) {
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        List list = contentHolders;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DiscoveryFlightCollectionQuery.Tile) it.next()).getCollectionHeroTile().getContent().getCollectionTileContent());
        }
        return arrayList;
    }

    /* renamed from: J */
    public static final List m144200J(List contentHolders, int i14) {
        CollectionHeroTile collectionHeroTile;
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        DiscoveryFlightCollectionQuery.Tile tile = (DiscoveryFlightCollectionQuery.Tile) CollectionsKt.m123365x0(contentHolders, i14);
        List<CollectionHeroTile.Offer> listM67855d = (tile == null || (collectionHeroTile = tile.getCollectionHeroTile()) == null) ? null : collectionHeroTile.m67855d();
        if (listM67855d == null) {
            listM67855d = C41063f.m123527n();
        }
        List<CollectionHeroTile.Offer> list = listM67855d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CollectionHeroTile.Offer) it.next()).getCollectionOfferTile());
        }
        return arrayList;
    }

    /* renamed from: K */
    public static final CollectionHeroTile.CarouselCTAButton m144201K(List contentHolders, int i14) {
        CollectionHeroTile collectionHeroTile;
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        DiscoveryFlightCollectionQuery.Tile tile = (DiscoveryFlightCollectionQuery.Tile) CollectionsKt.m123365x0(contentHolders, i14);
        if (tile == null || (collectionHeroTile = tile.getCollectionHeroTile()) == null) {
            return null;
        }
        return collectionHeroTile.getCarouselCTAButton();
    }

    /* renamed from: L */
    public static final Unit m144202L(Function1 function1, Function1 function12, List contentHolders, int i14) {
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        m144224d0(contentHolders, i14, function1, function12);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final TermsAndConditionsDialog m144203M(DiscoveryFlightCollectionQuery.CollectionFlightsCarousel data, int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        return m144220b0(data);
    }

    /* renamed from: N */
    public static final Unit m144204N(Function1 function1, DiscoveryFlightCollectionQuery.CollectionFlightsCarousel data, int i14) {
        Intrinsics.checkNotNullParameter(data, "data");
        m144226e0(data, i14, function1);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m144205O(Modifier modifier, AbstractC76863d abstractC76863d, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144197G(modifier, abstractC76863d, collectionTabCarouselUIConfiguration, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final DiscoveryFlightCollectionQuery.CollectionFlightsCarousel m144206P(AbstractC76863d.Success DiscoveryTabbedModule) {
        Intrinsics.checkNotNullParameter(DiscoveryTabbedModule, "$this$DiscoveryTabbedModule");
        return m144228f0(DiscoveryTabbedModule);
    }

    /* renamed from: Q */
    public static final List m144207Q(DiscoveryFlightCollectionQuery.CollectionFlightsCarousel data) {
        DiscoveryFlightCollectionQuery.OnCollectionCarouselHeroTilesBody onCollectionCarouselHeroTilesBody;
        Intrinsics.checkNotNullParameter(data, "data");
        DiscoveryFlightCollectionQuery.CollectionBody collectionBody = data.getCollectionBody();
        List<DiscoveryFlightCollectionQuery.Tile> listM29986b = (collectionBody == null || (onCollectionCarouselHeroTilesBody = collectionBody.getOnCollectionCarouselHeroTilesBody()) == null) ? null : onCollectionCarouselHeroTilesBody.m29986b();
        return listM29986b == null ? C41063f.m123527n() : listM29986b;
    }

    /* renamed from: R */
    public static final DiscoveryTabbedModuleHeading m144208R(DiscoveryFlightCollectionQuery.CollectionFlightsCarousel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m144215Y(it);
    }

    /* renamed from: S */
    public static final void m144209S(@NotNull final CollectionOfferTile cardContent, final int i14, final int i15, @NotNull final List<CollectionOfferTile> carouselItems, final boolean z14, @NotNull final Function1<? super InterfaceC53526a, Unit> onClickstreamEvent, @NotNull final Function1<? super InterfaceC45785n0, Unit> onInteraction, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(cardContent, "cardContent");
        Intrinsics.checkNotNullParameter(carouselItems, "carouselItems");
        Intrinsics.checkNotNullParameter(onClickstreamEvent, "onClickstreamEvent");
        Intrinsics.checkNotNullParameter(onInteraction, "onInteraction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1186795755);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(cardContent) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(carouselItems) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            z15 = z14;
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onClickstreamEvent) ? 131072 : 65536;
        }
        if ((1572864 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onInteraction) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i17) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1186795755, i17, -1, "com.eg.shareduicomponents.discovery.modules.FlightCard (DiscoveryFlightModule.kt:147)");
            }
            int i18 = i17 << 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m144243u(cardContent, onClickstreamEvent, i14, i15, onInteraction, m144216Z(carouselItems), z15, interfaceC3048a2, (i17 & 14) | ((i17 >> 12) & 112) | (i18 & 896) | (i18 & 7168) | ((i17 >> 6) & 57344) | ((i17 << 6) & 3670016));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45781m0.m144210T(cardContent, i14, i15, carouselItems, z14, onClickstreamEvent, onInteraction, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m144210T(CollectionOfferTile collectionOfferTile, int i14, int i15, List list, boolean z14, Function1 function1, Function1 function12, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m144209S(collectionOfferTile, i14, i15, list, z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m144211U(final Modifier modifier, final CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1311022416);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(collectionTabCarouselUIConfiguration) : interfaceC3048aMo12172C.mo12203Q(collectionTabCarouselUIConfiguration) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1311022416, i15, -1, "com.eg.shareduicomponents.discovery.modules.LoadingContent (DiscoveryFlightModule.kt:366)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null), "Discovery Module - Tabbed Collection loading");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion.m12808k(), interfaceC3048aMo12172C, 0);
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
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, collectionTabCarouselUIConfiguration.getNonCarouselHorizontalPadding(), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            EnumC21643f enumC21643f = EnumC21643f.f74846d;
            C18449p0.m46231a(enumC21643f, null, null, interfaceC3048aMo12172C, 6, 6);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            C18449p0.m46231a(enumC21643f, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            C0047d.m124d(null, 5, null, null, null, null, false, C45780m.f183828a.m144188b(), interfaceC3048aMo12172C, 12582960, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45781m0.m144212V(modifier, collectionTabCarouselUIConfiguration, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m144212V(Modifier modifier, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144211U(modifier, collectionTabCarouselUIConfiguration, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m144214X(AbstractC76863d<DiscoveryFlightCollectionQuery.Data> abstractC76863d, Function1<? super InterfaceC53526a, Unit> function1) {
        DiscoveryFlightCollectionQuery.CollectionFlightsCarousel collectionFlightsCarousel;
        DiscoveryFlightCollectionQuery.PresentedAnalytics presentedAnalytics;
        DiscoveryFlightCollectionQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        function1.invoke(new InterfaceC53526a.g((dataMo240752a == null || (collectionFlightsCarousel = dataMo240752a.getCollectionFlightsCarousel()) == null || (presentedAnalytics = collectionFlightsCarousel.getPresentedAnalytics()) == null) ? null : presentedAnalytics.getCollectionClickstreamAnalytics()));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final m02.DiscoveryTabbedModuleHeading m144215Y(p046bu.DiscoveryFlightCollectionQuery.CollectionFlightsCarousel r11) {
        /*
            bu.b$c r0 = r11.getCollectionHeader()
            r1 = 0
            if (r0 == 0) goto L53
            java.lang.String r2 = r0.getTitle()
            java.lang.String r3 = ""
            if (r2 != 0) goto L11
            r5 = r3
            goto L12
        L11:
            r5 = r2
        L12:
            java.lang.String r7 = r0.getSubtitle()
            java.lang.String r9 = r0.getDescription()
            java.lang.String r2 = r0.getTitle()
            if (r2 != 0) goto L22
            r6 = r3
            goto L23
        L22:
            r6 = r2
        L23:
            java.lang.String r8 = r0.getSubtitle()
            java.lang.String r10 = r0.getDescription()
            jo.a5 r4 = new jo.a5
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.String r0 = r4.getTitle()
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            goto L54
        L3b:
            java.lang.String r0 = r4.getSubTitle()
            if (r0 == 0) goto L47
            int r0 = r0.length()
            if (r0 != 0) goto L54
        L47:
            java.lang.String r0 = r4.getHighlight()
            if (r0 == 0) goto L53
            int r0 = r0.length()
            if (r0 != 0) goto L54
        L53:
            r4 = r1
        L54:
            bu.b$a r11 = r11.getCollectionBody()
            if (r11 == 0) goto L6b
            bu.b$g r11 = r11.getOnCollectionCarouselHeroTilesBody()
            if (r11 == 0) goto L6b
            bu.b$j r11 = r11.getSummary()
            if (r11 == 0) goto L6b
            du.i0 r11 = r11.getCollectionResultSummary()
            goto L6c
        L6b:
            r11 = r1
        L6c:
            m02.d2 r0 = new m02.d2
            r0.<init>(r4, r11)
            jo.a5 r11 = r0.getDiscoveryHeading()
            if (r11 != 0) goto L7f
            du.i0 r11 = r0.getSummary()
            if (r11 == 0) goto L7e
            goto L7f
        L7e:
            return r1
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45781m0.m144215Y(bu.b$b):m02.d2");
    }

    /* renamed from: Z */
    public static final String m144216Z(List<CollectionOfferTile> list) {
        CollectionOfferTile.Badge badge;
        EgdsStandardBadge egdsStandardBadge;
        if (list != null) {
            for (CollectionOfferTile collectionOfferTile : list) {
                String size = (collectionOfferTile.getTimeFoundAgo() == null || (badge = collectionOfferTile.getBadge()) == null || (egdsStandardBadge = badge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getSize();
                if (size != null) {
                    return size;
                }
            }
        }
        return null;
    }

    /* renamed from: a0 */
    public static final String m144218a0(AbstractC76863d<DiscoveryFlightCollectionQuery.Data> abstractC76863d) {
        DiscoveryFlightCollectionQuery.CollectionFlightsCarousel collectionFlightsCarousel;
        DiscoveryFlightCollectionQuery.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        DiscoveryFlightCollectionQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        String referrerId = (dataMo240752a == null || (collectionFlightsCarousel = dataMo240752a.getCollectionFlightsCarousel()) == null || (impressionAnalytics = collectionFlightsCarousel.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null) ? null : clientSideImpressionEventAnalytics.getReferrerId();
        return referrerId == null ? "" : referrerId;
    }

    /* renamed from: b0 */
    public static final TermsAndConditionsDialog m144220b0(DiscoveryFlightCollectionQuery.CollectionFlightsCarousel collectionFlightsCarousel) {
        DiscoveryFlightCollectionQuery.TermsAndConditionsDialog termsAndConditionsDialog;
        DiscoveryFlightCollectionQuery.CollectionHeader collectionHeader = collectionFlightsCarousel.getCollectionHeader();
        if (collectionHeader == null || (termsAndConditionsDialog = collectionHeader.getTermsAndConditionsDialog()) == null) {
            return null;
        }
        return new TermsAndConditionsDialog(termsAndConditionsDialog.get__typename(), new OnTermsAndConditions(termsAndConditionsDialog.getOnTermsAndConditions().getLinkText(), termsAndConditionsDialog.getOnTermsAndConditions().getTitle(), termsAndConditionsDialog.getOnTermsAndConditions().getBody()));
    }

    /* renamed from: c0 */
    public static final boolean m144222c0(@NotNull AbstractC76863d<DiscoveryFlightCollectionQuery.Data> result) {
        DiscoveryFlightCollectionQuery.CollectionFlightsCarousel collectionFlightsCarousel;
        DiscoveryFlightCollectionQuery.CollectionBody collectionBody;
        DiscoveryFlightCollectionQuery.OnCollectionCarouselHeroTilesBody onCollectionCarouselHeroTilesBody;
        List<DiscoveryFlightCollectionQuery.Tile> listM29986b;
        Intrinsics.checkNotNullParameter(result, "result");
        DiscoveryFlightCollectionQuery.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a != null && (collectionFlightsCarousel = dataMo240752a.getCollectionFlightsCarousel()) != null && (collectionBody = collectionFlightsCarousel.getCollectionBody()) != null && (onCollectionCarouselHeroTilesBody = collectionBody.getOnCollectionCarouselHeroTilesBody()) != null && (listM29986b = onCollectionCarouselHeroTilesBody.m29986b()) != null) {
            List<DiscoveryFlightCollectionQuery.Tile> list = listM29986b;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<CollectionHeroTile.Offer> listM67855d = ((DiscoveryFlightCollectionQuery.Tile) it.next()).getCollectionHeroTile().m67855d();
                if (!(listM67855d instanceof Collection) || !listM67855d.isEmpty()) {
                    Iterator<T> it4 = listM67855d.iterator();
                    while (it4.hasNext()) {
                        List<CollectionOfferTile.Option> listM68051e = ((CollectionHeroTile.Offer) it4.next()).getCollectionOfferTile().m68051e();
                        if (!(listM68051e instanceof Collection) || !listM68051e.isEmpty()) {
                            Iterator<T> it5 = listM68051e.iterator();
                            while (it5.hasNext()) {
                                if (((CollectionOfferTile.Option) it5.next()).getCollectionOfferTileOption().getStops() != null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: d0 */
    public static final void m144224d0(List<DiscoveryFlightCollectionQuery.Tile> list, int i14, Function1<? super InterfaceC53526a, Unit> function1, Function1<? super InterfaceC45785n0, Unit> function12) {
        CollectionHeroTile collectionHeroTile;
        CollectionHeroTile.CarouselCTAButton carouselCTAButton;
        IncentivesActionLinkFragment incentivesActionLinkFragment;
        IncentivesActionLinkFragment.Resource resource;
        CollectionHeroTile collectionHeroTile2;
        CollectionHeroTile.CarouselCTAButton carouselCTAButton2;
        IncentivesActionLinkFragment incentivesActionLinkFragment2;
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics;
        DiscoveryFlightCollectionQuery.Tile tile = (DiscoveryFlightCollectionQuery.Tile) CollectionsKt.m123365x0(list, i14);
        if (tile == null || (collectionHeroTile = tile.getCollectionHeroTile()) == null || (carouselCTAButton = collectionHeroTile.getCarouselCTAButton()) == null || (incentivesActionLinkFragment = carouselCTAButton.getIncentivesActionLinkFragment()) == null || (resource = incentivesActionLinkFragment.getResource()) == null) {
            return;
        }
        DiscoveryFlightCollectionQuery.Tile tile2 = (DiscoveryFlightCollectionQuery.Tile) CollectionsKt.m123365x0(list, i14);
        function1.invoke(new InterfaceC53526a.h((tile2 == null || (collectionHeroTile2 = tile2.getCollectionHeroTile()) == null || (carouselCTAButton2 = collectionHeroTile2.getCarouselCTAButton()) == null || (incentivesActionLinkFragment2 = carouselCTAButton2.getIncentivesActionLinkFragment()) == null || (selectedAnalytics = incentivesActionLinkFragment2.getSelectedAnalytics()) == null) ? null : selectedAnalytics.getCollectionClickstreamAnalytics()));
        function12.invoke(new InterfaceC45785n0.a(resource));
    }

    /* renamed from: e0 */
    public static final void m144226e0(DiscoveryFlightCollectionQuery.CollectionFlightsCarousel collectionFlightsCarousel, int i14, Function1<? super InterfaceC53526a, Unit> function1) {
        DiscoveryFlightCollectionQuery.OnCollectionCarouselHeroTilesBody onCollectionCarouselHeroTilesBody;
        List<DiscoveryFlightCollectionQuery.Tile> listM29986b;
        DiscoveryFlightCollectionQuery.Tile tile;
        CollectionHeroTile collectionHeroTile;
        CollectionHeroTile.SelectedAnalytics selectedAnalytics;
        DiscoveryFlightCollectionQuery.CollectionBody collectionBody = collectionFlightsCarousel.getCollectionBody();
        function1.invoke(new InterfaceC53526a.d((collectionBody == null || (onCollectionCarouselHeroTilesBody = collectionBody.getOnCollectionCarouselHeroTilesBody()) == null || (listM29986b = onCollectionCarouselHeroTilesBody.m29986b()) == null || (tile = (DiscoveryFlightCollectionQuery.Tile) CollectionsKt.m123365x0(listM29986b, i14)) == null || (collectionHeroTile = tile.getCollectionHeroTile()) == null || (selectedAnalytics = collectionHeroTile.getSelectedAnalytics()) == null) ? null : selectedAnalytics.getCollectionClickstreamAnalytics()));
    }

    /* renamed from: f0 */
    public static final DiscoveryFlightCollectionQuery.CollectionFlightsCarousel m144228f0(AbstractC76863d.Success<DiscoveryFlightCollectionQuery.Data> success) {
        DiscoveryFlightCollectionQuery.CollectionFlightsCarousel collectionFlightsCarousel = success.mo240752a().getCollectionFlightsCarousel();
        if (collectionFlightsCarousel.getCollectionBody() != null) {
            return collectionFlightsCarousel;
        }
        return null;
    }

    /* renamed from: u */
    public static final void m144243u(final CollectionOfferTile collectionOfferTile, final Function1<? super InterfaceC53526a, Unit> function1, final int i14, final int i15, final Function1<? super InterfaceC45785n0, Unit> function12, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-948005508);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(collectionOfferTile) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(str) ? 131072 : 65536;
        }
        if ((1572864 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i17) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-948005508, i17, -1, "com.eg.shareduicomponents.discovery.modules.Card (DiscoveryFlightModule.kt:239)");
            }
            String referrerId = collectionOfferTile.getCardLink().getIncentivesActionLinkFragment().getImpressionAnalytics().getIncentivesAnalytics().getReferrerId();
            interfaceC3048aMo12172C.mo12271u(146251510);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(146253270);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(238985384);
                int i18 = i17;
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(146259321);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: m02.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C45781m0.m144248z(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM7573h, (Function1) objMo12199O3);
                ComposableSize composableSize = new ComposableSize(m144244v(interfaceC53434f1), m144246x(interfaceC53434f12));
                interfaceC3048aMo12172C.mo12271u(146274549);
                int i19 = i18 & 112;
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(collectionOfferTile) | (i19 == 32);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: m02.x
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45781m0.m144191A(collectionOfferTile, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
                String str2 = i14 + FlightsConstants.MINUS_OPERATOR + i15;
                interfaceC3048aMo12172C.mo12271u(146291610);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(collectionOfferTile) | (i19 == 32) | ((i18 & 57344) == 16384);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: m02.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45781m0.m144192B(collectionOfferTile, function1, function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C33462p.m99197c(modifierM245735z, collectionOfferTile, str2, (Function0) objMo12199O5, str, interfaceC3048aMo12172C, ((i18 >> 3) & 57344) | ((i18 << 3) & 112), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                int i24 = i17;
                interfaceC3048aMo12172C.mo12271u(240551690);
                Modifier modifierM7573h2 = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(146309785);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: m02.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C45781m0.m144193C(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a2 = C3343t0.m14150a(modifierM7573h2, (Function1) objMo12199O6);
                ComposableSize composableSize2 = new ComposableSize(m144244v(interfaceC53434f1), m144246x(interfaceC53434f12));
                interfaceC3048aMo12172C.mo12271u(146325013);
                int i25 = i24 & 112;
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(collectionOfferTile) | (i25 == 32);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: m02.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45781m0.m144194D(collectionOfferTile, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM245735z2 = C78233p.m245735z(modifierM14150a2, referrerId, composableSize2, false, false, true, null, (Function0) objMo12199O7, 44, null);
                String str3 = i14 + FlightsConstants.MINUS_OPERATOR + i15;
                interfaceC3048aMo12172C.mo12271u(146342074);
                boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(collectionOfferTile) | (i25 == 32) | ((i24 & 57344) == 16384);
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q4 || objMo12199O8 == companion.m12453a()) {
                    objMo12199O8 = new Function0() { // from class: m02.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45781m0.m144195E(collectionOfferTile, function1, function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O8);
                }
                interfaceC3048aMo12172C.mo12262r();
                C33459m.m99183p(modifierM245735z2, collectionOfferTile, str3, (Function0) objMo12199O8, str, interfaceC3048aMo12172C, ((i24 >> 3) & 57344) | ((i24 << 3) & 112), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45781m0.m144196F(collectionOfferTile, function1, i14, i15, function12, str, z14, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final int m144244v(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: w */
    public static final void m144245w(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: x */
    public static final int m144246x(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: y */
    public static final void m144247y(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: z */
    public static final Unit m144248z(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m144245w(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m144247y(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }
}
