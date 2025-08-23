package ao2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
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
import ao2.AbstractC4997p;
import ao2.C4998p0;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import c02.GuestRatingBadgeConfig;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import dq1.C22960f;
import ge.EgdsButton;
import ge.EgdsStandardBadge;
import hb2.C31739k2;
import hq1.C32718a;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryRatingSummary;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import kw.OfferRecommendationCards;
import kw.OffersRecommendationBadges;
import kw.OffersRecommendationCarousel;
import kw.OffersRecommendationImage;
import kw.RecommendationAttribution;
import kw.RecommendationMediaItem;
import l02.C42615t;
import md0.mt0;
import md0.uh1;
import md0.wh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import sy.PropertyPrice;
import t02.C71291s;
import u02.C74620k;
import u02.C74624o;
import vq1.C78219b;
import vq1.C78233p;
import vq1.ComposableSize;
import xa3.C81911b;
import yz1.C86401i;
import yz1.EnumC86395c;
import z20.AdTransparencyButton;
import z20.AdTransparencyTrigger;

/* compiled from: OffersRecommendationSingleCard.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aG\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001aK\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u001a\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010!\u001a\u00020 *\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"\u001a3\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0019\u001a\u00020\u0012H\u0003¢\u0006\u0004\b$\u0010%\u001a9\u0010,\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00022\b\b\u0002\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-\u001a3\u0010.\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b.\u0010/\u001a;\u00102\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u00101\u001a\u0002002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b2\u00103\u001a\u001f\u00106\u001a\u00020\n2\u0006\u00105\u001a\u0002042\u0006\u0010\u0019\u001a\u00020\u0012H\u0003¢\u0006\u0004\b6\u00107\u001aO\u0010<\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010\u00122\b\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u0010;\u001a\u00020:2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b<\u0010=\u001aA\u0010@\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00122\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0>H\u0003¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010D\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\u0006\u0010C\u001a\u00020BH\u0003¢\u0006\u0004\bD\u0010E\u001a3\u0010F\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010\u00122\u0006\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\bF\u0010G\u001a;\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020H2\u0006\u0010+\u001a\u00020*2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0019\u001a\u00020\u0012H\u0003¢\u0006\u0004\bJ\u0010K\u001a\u001f\u0010O\u001a\u0004\u0018\u00010N2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u0016H\u0002¢\u0006\u0004\bO\u0010P*\n\u0010R\"\u00020Q2\u00020Q*\n\u0010T\"\u00020S2\u00020S*\n\u0010V\"\u00020U2\u00020U*\n\u0010X\"\u00020W2\u00020W*\n\u0010Z\"\u00020Y2\u00020Y¨\u0006^²\u0006\u000e\u0010[\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\\\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u00020]8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkw/h0$a;", "cardData", "", "showStarIcon", "", "pageIndex", "Ll2/h;", "missingHeight", "Lkotlin/Function1;", "Lao2/p;", "", "interaction", "W", "(Lkw/h0$a;ZIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "r0", "(Lkotlin/jvm/functions/Function1;Lkw/h0$a;)V", "Lkw/a;", "offersRecommendationCardData", "", "referredId", "M", "(Lkw/a;ZIFLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lkw/a$e;", "details", "singleCardIdentifier", "Q", "(Ljava/util/List;ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "detail", "i0", "(Lkw/a$e;ZLjava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkw/a$q;", "Ljo/r7;", "s0", "(Lkw/a$q;Z)Ljo/r7;", "card", "U", "(Lkw/a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lge/r7;", "data", "type", "isTheFirstOne", "Landroidx/compose/ui/Modifier;", "modifier", "K", "(Lge/r7;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "I", "(Lkw/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkw/a$r;", "imageGallery", "G", "(Lkw/a;Ljava/lang/String;Lkw/a$r;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkw/a$f;", "cardHeading", "k0", "(Lkw/a$f;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "imageUrl", "imageDescription", "Lqc3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "O", "(Lkw/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqc3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "content", "S", "(Lkw/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lkw/a0$e;", "sponsored", "x", "(Landroidx/compose/ui/Modifier;Lkw/a0$e;Landroidx/compose/runtime/a;I)V", "E", "(Ljava/lang/String;Ljava/lang/String;Lqc3/a;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkw/a$x;", "tripSaveItem", "B", "(Lkw/a$x;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lsy/nm$a;", "displayMessages", "Lrx/b8;", "q0", "(Ljava/util/List;)Lrx/b8;", "Lao2/p$a;", "CardClick", "Lao2/p$c;", "CardShow", "Lao2/p$h;", "SaveTripItemResponse", "Lao2/p$g;", "SaveTripItemLoadingState", "Lao2/p$f;", "PersonalizedOffersRecommendationInfoClick", "cardHeight", "cardWidth", "Lkb2/s1;", "recommendations_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ao2.p0 */
/* loaded from: classes2.dex */
public final class C4998p0 {

    /* compiled from: OffersRecommendationSingleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ao2.p0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f27213d;

        /* renamed from: e */
        public final /* synthetic */ String f27214e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC4997p, Unit> f27215f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<TripsSaveItemVM> f27216g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, Function1<? super AbstractC4997p, Unit> function1, InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3) {
            this.f27213d = modifier;
            this.f27214e = str;
            this.f27215f = function1;
            this.f27216g = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m23731i(Function1 function1, TripsViewData tripsViewData) {
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            function1.invoke(new AbstractC4997p.g(false));
            function1.invoke(new AbstractC4997p.h(tripsViewData));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m23732k(Function1 function1) {
            function1.invoke(new AbstractC4997p.g(true));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m23733h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1433017430, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.FavoriteSection.<anonymous> (OffersRecommendationSingleCard.kt:724)");
            }
            TripsSaveItemVM tripsSaveItemVMM23660C = C4998p0.m23660C(this.f27216g);
            Modifier modifierM15206a = C3519q2.m15206a(this.f27213d, "Recommendation favorite icon " + this.f27214e);
            interfaceC3048a.mo12271u(2143800085);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f27215f);
            final Function1<AbstractC4997p, Unit> function1 = this.f27215f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ao2.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4998p0.a.m23731i(function1, (TripsViewData) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(2143796418);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f27215f);
            final Function1<AbstractC4997p, Unit> function13 = this.f27215f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ao2.o0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C4998p0.a.m23732k(function13);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C31739k2.m94229R(modifierM15206a, tripsSaveItemVMM23660C, false, function12, null, null, (Function0) objMo12199O2, null, interfaceC3048a, TripsSaveItemVM.f151658p << 3, 180);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23733h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersRecommendationSingleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ao2.p0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f27217d;

        /* renamed from: e */
        public final /* synthetic */ OfferRecommendationCards.OnRecommendationImageGallery f27218e;

        /* renamed from: f */
        public final /* synthetic */ List<OfferRecommendationCards.Image> f27219f;

        /* renamed from: g */
        public final /* synthetic */ EnumC62199a f27220g;

        /* compiled from: OffersRecommendationSingleCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ao2.p0$b$a */
        public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<OfferRecommendationCards.Image> f27221d;

            /* renamed from: e */
            public final /* synthetic */ String f27222e;

            /* renamed from: f */
            public final /* synthetic */ EnumC62199a f27223f;

            public a(List<OfferRecommendationCards.Image> list, String str, EnumC62199a enumC62199a) {
                this.f27221d = list;
                this.f27222e = str;
                this.f27223f = enumC62199a;
            }

            /* renamed from: a */
            public final void m23739a(InterfaceC2021k DiscoveryLoopedGalleryWithImagesPrefetching, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                OfferRecommendationCards.OnImage1 onImage;
                OffersRecommendationImage offersRecommendationImage;
                Intrinsics.checkNotNullParameter(DiscoveryLoopedGalleryWithImagesPrefetching, "$this$DiscoveryLoopedGalleryWithImagesPrefetching");
                if ((i15 & 48) == 0) {
                    i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2098293206, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OfferRecommendationMediaGallery.<anonymous>.<anonymous> (OffersRecommendationSingleCard.kt:552)");
                }
                OfferRecommendationCards.Image image = (OfferRecommendationCards.Image) CollectionsKt.m123365x0(this.f27221d, i14);
                if (image == null || (onImage = image.getOnImage()) == null || (offersRecommendationImage = onImage.getOffersRecommendationImage()) == null) {
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                        return;
                    }
                    return;
                }
                C4998p0.m23662E(this.f27222e + FlightsConstants.MINUS_OPERATOR + i14, offersRecommendationImage.getUrl(), this.f27223f, offersRecommendationImage.getDescription(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m23739a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        public b(String str, OfferRecommendationCards.OnRecommendationImageGallery onRecommendationImageGallery, List<OfferRecommendationCards.Image> list, EnumC62199a enumC62199a) {
            this.f27217d = str;
            this.f27218e = onRecommendationImageGallery;
            this.f27219f = list;
            this.f27220g = enumC62199a;
        }

        /* renamed from: i */
        public static final Unit m23736i(OfferRecommendationCards.OnRecommendationImageGallery onRecommendationImageGallery, List list, InterfaceC77038w clearAndSetSemantics) {
            OfferRecommendationCards.OnImage1 onImage;
            OffersRecommendationImage offersRecommendationImage;
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String accessibilityText = onRecommendationImageGallery.getAccessibilityText();
            String description = null;
            if (accessibilityText.length() <= 0) {
                accessibilityText = null;
            }
            if (accessibilityText == null) {
                OfferRecommendationCards.Image image = (OfferRecommendationCards.Image) CollectionsKt.firstOrNull(list);
                if (image != null && (onImage = image.getOnImage()) != null && (offersRecommendationImage = onImage.getOffersRecommendationImage()) != null) {
                    description = offersRecommendationImage.getDescription();
                }
            } else {
                description = accessibilityText;
            }
            if (description != null) {
                C77035t.m241632d0(clearAndSetSemantics, description);
            }
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241448d());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final String m23737k(List list, int i14) {
            OfferRecommendationCards.OnImage1 onImage;
            OffersRecommendationImage offersRecommendationImage;
            OfferRecommendationCards.Image image = (OfferRecommendationCards.Image) CollectionsKt.m123365x0(list, i14);
            if (image == null || (onImage = image.getOnImage()) == null || (offersRecommendationImage = onImage.getOffersRecommendationImage()) == null) {
                return null;
            }
            return offersRecommendationImage.getUrl();
        }

        /* renamed from: h */
        public final void m23738h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(711873380, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OfferRecommendationMediaGallery.<anonymous> (OffersRecommendationSingleCard.kt:534)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Recommendation offer gallery " + this.f27217d);
            interfaceC3048a.mo12271u(-762454378);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f27218e) | interfaceC3048a.mo12203Q(this.f27219f);
            final OfferRecommendationCards.OnRecommendationImageGallery onRecommendationImageGallery = this.f27218e;
            final List<OfferRecommendationCards.Image> list = this.f27219f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ao2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4998p0.b.m23736i(onRecommendationImageGallery, list, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            int size = this.f27219f.size();
            String str = this.f27217d;
            interfaceC3048a.mo12271u(-762437309);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f27219f);
            final List<OfferRecommendationCards.Image> list2 = this.f27219f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ao2.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4998p0.b.m23737k(list2, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C42615t.m134257e(modifierM241495c, modifierM7573h, size, str, (Function1) objMo12199O2, C76975c.m241308e(2098293206, true, new a(this.f27219f, this.f27217d, this.f27220g), interfaceC3048a, 54), interfaceC3048a, 196656, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23738h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersRecommendationSingleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ao2.p0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f27224d;

        /* renamed from: e */
        public final /* synthetic */ String f27225e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC4997p, Unit> f27226f;

        /* renamed from: g */
        public final /* synthetic */ RecommendationMediaItem.Attribution f27227g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC2021k interfaceC2021k, String str, Function1<? super AbstractC4997p, Unit> function1, RecommendationMediaItem.Attribution attribution) {
            this.f27224d = interfaceC2021k;
            this.f27225e = str;
            this.f27226f = function1;
            this.f27227g = attribution;
        }

        /* renamed from: h */
        public static final Unit m23741h(Function1 function1, RecommendationMediaItem.Attribution attribution) {
            function1.invoke(new AbstractC4997p.f(attribution));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m23742g(InterfaceC3048a interfaceC3048a, int i14) {
            EgdsButton egdsButton;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(894687418, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OfferRecommendationMediaItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OffersRecommendationSingleCard.kt:489)");
            }
            int i15 = C18515R.drawable.icon__info_outline;
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            long jM47433am = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            Modifier modifierMo7508d = this.f27224d.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12800c());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierMo7508d, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048a, i16), c18518c.m48517z5(interfaceC3048a, i16), 3, null), "Offers Recommendation InfoIcon " + this.f27225e);
            interfaceC3048a.mo12271u(-1295943734);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f27226f) | interfaceC3048a.mo12203Q(this.f27227g);
            final Function1<AbstractC4997p, Unit> function1 = this.f27226f;
            final RecommendationMediaItem.Attribution attribution = this.f27227g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ao2.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C4998p0.c.m23741h(function1, attribution);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null);
            RecommendationAttribution.ShowContent showContent = this.f27227g.getRecommendationAttribution().getShowContent();
            String accessibility = (showContent == null || (egdsButton = showContent.getEgdsButton()) == null) ? null : egdsButton.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            C18470y.m46503d(i15, enumC59867a, modifierM8471d, accessibility, jM47433am, interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23742g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersRecommendationSingleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f27228d;

        /* renamed from: e */
        public final /* synthetic */ String f27229e;

        /* renamed from: f */
        public final /* synthetic */ EnumC62199a f27230f;

        /* renamed from: g */
        public final /* synthetic */ String f27231g;

        public d(String str, String str2, EnumC62199a enumC62199a, String str3) {
            this.f27228d = str;
            this.f27229e = str2;
            this.f27230f = enumC62199a;
            this.f27231g = str3;
        }

        /* renamed from: a */
        public final void m23743a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1139417178, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationCardImage.<anonymous> (OffersRecommendationSingleCard.kt:622)");
            }
            C4998p0.m23662E(this.f27228d, this.f27229e, this.f27230f, this.f27231g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23743a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersRecommendationSingleCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.p0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersRecommendationCarousel.Card f27232d;

        /* renamed from: e */
        public final /* synthetic */ boolean f27233e;

        /* renamed from: f */
        public final /* synthetic */ int f27234f;

        /* renamed from: g */
        public final /* synthetic */ float f27235g;

        /* renamed from: h */
        public final /* synthetic */ String f27236h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC4997p, Unit> f27237i;

        /* JADX WARN: Multi-variable type inference failed */
        public e(OffersRecommendationCarousel.Card card, boolean z14, int i14, float f14, String str, Function1<? super AbstractC4997p, Unit> function1) {
            this.f27232d = card;
            this.f27233e = z14;
            this.f27234f = i14;
            this.f27235g = f14;
            this.f27236h = str;
            this.f27237i = function1;
        }

        /* renamed from: a */
        public final void m23744a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(275713650, i14, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationSingleCard.<anonymous> (OffersRecommendationSingleCard.kt:147)");
            }
            C4998p0.m23670M(this.f27232d.getOfferRecommendationCards(), this.f27233e, this.f27234f, this.f27235g, this.f27236h, this.f27237i, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m23744a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m23658A(Modifier modifier, OffersRecommendationBadges.Sponsored sponsored, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23726x(modifier, sponsored, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m23659B(final OfferRecommendationCards.TripSaveItem tripSaveItem, final Modifier modifier, final Function1<? super AbstractC4997p, Unit> function1, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-279799634);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripSaveItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-279799634, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.FavoriteSection (OffersRecommendationSingleCard.kt:721)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(1433017430, true, new a(modifier, str, function1, C39129y1.m116916t(tripSaveItem.getTripsSaveItem(), mt0.f195973o, interfaceC3048aMo12172C, 48)), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23661D(tripSaveItem, modifier, function1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final TripsSaveItemVM m23660C(InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: D */
    public static final Unit m23661D(OfferRecommendationCards.TripSaveItem tripSaveItem, Modifier modifier, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23659B(tripSaveItem, modifier, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m23662E(final String str, final String str2, final EnumC62199a enumC62199a, final String str3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1525304968);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC62199a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1525304968, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.Image (OffersRecommendationSingleCard.kt:701)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(str2 == null ? "" : str2, false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "Recommendation offer image " + str), str3 == null ? "" : str3, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), enumC62199a, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, (57344 & (i15 << 6)) | 1572864, 0, 8096);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23663F(str, str2, enumC62199a, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m23663F(String str, String str2, EnumC62199a enumC62199a, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23662E(str, str2, enumC62199a, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m23664G(@NotNull OfferRecommendationCards card, @NotNull String singleCardIdentifier, @NotNull final OfferRecommendationCards.OnRecommendationImageGallery imageGallery, @NotNull Function1<? super AbstractC4997p, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        final OfferRecommendationCards offerRecommendationCards;
        final Function1<? super AbstractC4997p, Unit> function1;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(singleCardIdentifier, "singleCardIdentifier");
        Intrinsics.checkNotNullParameter(imageGallery, "imageGallery");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(852401515);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(singleCardIdentifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(imageGallery) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = singleCardIdentifier;
            function1 = interaction;
            offerRecommendationCards = card;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(852401515, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OfferRecommendationMediaGallery (OffersRecommendationSingleCard.kt:523)");
            }
            str = singleCardIdentifier;
            m23676S(card, str, interaction, C76975c.m241308e(711873380, true, new b(singleCardIdentifier, imageGallery, imageGallery.m133020c(), C32718a.m96930d(imageGallery.getGalleryAspectRatio(), C4973d.f27114a.m23626a())), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 3072 | (i15 & 112) | ((i15 >> 3) & 896));
            offerRecommendationCards = card;
            function1 = interaction;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str2 = str;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23665H(offerRecommendationCards, str2, imageGallery, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m23665H(OfferRecommendationCards offerRecommendationCards, String str, OfferRecommendationCards.OnRecommendationImageGallery onRecommendationImageGallery, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23664G(offerRecommendationCards, str, onRecommendationImageGallery, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m23666I(@NotNull final OfferRecommendationCards card, @NotNull final String singleCardIdentifier, @NotNull final Function1<? super AbstractC4997p, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsButton egdsButton;
        RecommendationMediaItem recommendationMediaItem;
        RecommendationMediaItem recommendationMediaItem2;
        RecommendationMediaItem.Media media;
        RecommendationMediaItem.OnImage onImage;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(singleCardIdentifier, "singleCardIdentifier");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(12544035);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(singleCardIdentifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(12544035, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OfferRecommendationMediaItem (OffersRecommendationSingleCard.kt:453)");
            }
            OfferRecommendationCards.OnRecommendationMediaItem onRecommendationMediaItem = card.getMedia().getOnRecommendationMediaItem();
            Image image = (onRecommendationMediaItem == null || (recommendationMediaItem2 = onRecommendationMediaItem.getRecommendationMediaItem()) == null || (media = recommendationMediaItem2.getMedia()) == null || (onImage = media.getOnImage()) == null) ? null : onImage.getImage();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m23672O(card, singleCardIdentifier, image != null ? image.m120543g() : null, image != null ? image.m120541e() : null, C32718a.m96930d(image != null ? image.m120540d() : null, C4973d.f27114a.m23626a()), interaction, interfaceC3048aMo12172C, (i15 & WebSocketProtocol.PAYLOAD_SHORT) | ((i15 << 9) & 458752));
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            OfferRecommendationCards.OnRecommendationMediaItem onRecommendationMediaItem2 = card.getMedia().getOnRecommendationMediaItem();
            RecommendationMediaItem.Attribution attribution = (onRecommendationMediaItem2 == null || (recommendationMediaItem = onRecommendationMediaItem2.getRecommendationMediaItem()) == null) ? null : recommendationMediaItem.getAttribution();
            interfaceC3048aMo12172C.mo12271u(1817895410);
            if (attribution != null) {
                RecommendationAttribution.CloseContent closeContent = attribution.getRecommendationAttribution().getCloseContent();
                String primary = (closeContent == null || (egdsButton = closeContent.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
                boolean z14 = primary == null || StringsKt.m130339n0(primary);
                interfaceC3048aMo12172C.mo12271u(1817903704);
                if (!z14) {
                    C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C4969b.f27103a.m23622a())), c2024l.mo7508d(C2043r1.m7571f(companion, 0.0f, 1, null), companion2.m12799b()), C76975c.m241308e(894687418, true, new c(c2024l, singleCardIdentifier, interaction, attribution), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.a.f33425b | 384, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23667J(card, singleCardIdentifier, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m23667J(OfferRecommendationCards offerRecommendationCards, String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23666I(offerRecommendationCards, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23668K(@org.jetbrains.annotations.NotNull final ge.EgdsStandardBadge r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, final boolean r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ao2.C4998p0.m23668K(ge.r7, java.lang.String, java.lang.String, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m23669L(EgdsStandardBadge egdsStandardBadge, String str, String str2, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23668K(egdsStandardBadge, str, str2, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m23670M(final OfferRecommendationCards offerRecommendationCards, final boolean z14, final int i14, final float f14, final String str, final Function1<? super AbstractC4997p, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Modifier.Companion companion;
        C18518c c18518c;
        int i17;
        OffersRecommendationBadges.Price price;
        String str2;
        OffersRecommendationBadges offersRecommendationBadges;
        OffersRecommendationBadges.Price price2;
        float fM48120B5;
        OffersRecommendationBadges offersRecommendationBadges2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(80623675);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(offerRecommendationCards) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(80623675, i16, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationCardContent (OffersRecommendationSingleCard.kt:190)");
            }
            PropertyPrice propertyPrice = offerRecommendationCards.getPrice().getPropertyPrice();
            List<PropertyPrice.DisplayMessage> listM221057c = propertyPrice.m221057c();
            boolean z15 = listM221057c == null || listM221057c.isEmpty();
            String str3 = str + "_" + i14;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 7, null);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m23678U(offerRecommendationCards, function1, str3, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 12) & 112));
            m23705k0(offerRecommendationCards.getHeading(), str3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(391349523);
            if (z15) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, f14), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m23674Q(offerRecommendationCards.m132968c(), z14, str3, interfaceC3048aMo12172C, i16 & 112);
            interfaceC3048aMo12172C.mo12271u(391356852);
            if (!z15) {
                C2049t1.m7612a(C2043r1.m7574i(companion2, f14), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<PropertyPrice.DisplayMessage> listM221057c2 = propertyPrice.m221057c();
            DisplayPrice displayPriceM23717q0 = listM221057c2 != null ? m23717q0(listM221057c2) : null;
            interfaceC3048aMo12172C.mo12271u(391361483);
            if (displayPriceM23717q0 == null) {
                c18518c = c18518c2;
                str2 = str3;
                i17 = i18;
                companion = companion2;
                price = null;
            } else {
                OfferRecommendationCards.Badges badges = offerRecommendationCards.getBadges();
                EgdsStandardBadge egdsStandardBadge = (badges == null || (offersRecommendationBadges = badges.getOffersRecommendationBadges()) == null || (price2 = offersRecommendationBadges.getPrice()) == null) ? null : price2.getEgdsStandardBadge();
                interfaceC3048aMo12172C.mo12271u(391365379);
                if (egdsStandardBadge == null) {
                    c18518c = c18518c2;
                    str2 = str3;
                    i17 = i18;
                    companion = companion2;
                    price = null;
                } else {
                    companion = companion2;
                    c18518c = c18518c2;
                    i17 = i18;
                    price = null;
                    C86401i.m271128c(egdsStandardBadge, EnumC86395c.f356560e, str3, 0, companion3.m12807j(), C1998d1.m7352o(companion2, c18518c2.m48120B5(interfaceC3048aMo12172C, i18), c18518c2.m48120B5(interfaceC3048aMo12172C, i18), c18518c2.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 8, null), interfaceC3048aMo12172C, 27696, 0);
                    str2 = str3;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.b bVarM12807j = companion3.m12807j();
            OfferRecommendationCards.Badges badges2 = offerRecommendationCards.getBadges();
            if (((badges2 == null || (offersRecommendationBadges2 = badges2.getOffersRecommendationBadges()) == null) ? price : offersRecommendationBadges2.getPrice()) != null) {
                interfaceC3048aMo12172C.mo12271u(-751621949);
                fM48120B5 = c18518c.m48517z5(interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-751548541);
                fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            }
            C71291s.m222963f(propertyPrice, str2, bVarM12807j, null, null, C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), fM48120B5, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 8, null), C42759h.m134760k(C42759h.m134762p(c18518c.m48517z5(interfaceC3048aMo12172C, i17) + c18518c.m48469t5(interfaceC3048aMo12172C, i17))), null, null, null, null, null, null, false, null, null, interfaceC3048aMo12172C, 384, 0, 65432);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23671N(offerRecommendationCards, z14, i14, f14, str, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m23671N(OfferRecommendationCards offerRecommendationCards, boolean z14, int i14, float f14, String str, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23670M(offerRecommendationCards, z14, i14, f14, str, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m23672O(OfferRecommendationCards offerRecommendationCards, String str, final String str2, final String str3, final EnumC62199a enumC62199a, Function1<? super AbstractC4997p, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str4;
        final OfferRecommendationCards offerRecommendationCards2;
        final Function1<? super AbstractC4997p, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1482437075);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offerRecommendationCards) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC62199a) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str4 = str;
            function12 = function1;
            offerRecommendationCards2 = offerRecommendationCards;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1482437075, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationCardImage (OffersRecommendationSingleCard.kt:616)");
            }
            str4 = str;
            m23676S(offerRecommendationCards, str4, function1, C76975c.m241308e(-1139417178, true, new d(str, str2, enumC62199a, str3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 3072 | (i15 & 112) | ((i15 >> 9) & 896));
            offerRecommendationCards2 = offerRecommendationCards;
            function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str5 = str4;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23673P(offerRecommendationCards2, str5, str2, str3, enumC62199a, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m23673P(OfferRecommendationCards offerRecommendationCards, String str, String str2, String str3, EnumC62199a enumC62199a, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23672O(offerRecommendationCards, str, str2, str3, enumC62199a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m23674Q(final List<OfferRecommendationCards.Detail> list, final boolean z14, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1323418320);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1323418320, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationDetailSection (OffersRecommendationSingleCard.kt:269)");
            }
            if (list.isEmpty()) {
                interfaceC3048aMo12172C.mo12271u(757241748);
                C2049t1.m7612a(C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), "Recommendation offer details spacer"), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(757456361);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m23701i0((OfferRecommendationCards.Detail) it.next(), z14, str, interfaceC3048aMo12172C, i15 & 1008);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23675R(list, z14, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m23675R(List list, boolean z14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23674Q(list, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m23676S(final OfferRecommendationCards offerRecommendationCards, final String str, final Function1<? super AbstractC4997p, Unit> function1, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        OfferRecommendationCards offerRecommendationCards2;
        int i15;
        Function1<? super AbstractC4997p, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        OffersRecommendationBadges offersRecommendationBadges;
        OffersRecommendationBadges offersRecommendationBadges2;
        OffersRecommendationBadges offersRecommendationBadges3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1234185065);
        if ((i14 & 6) == 0) {
            offerRecommendationCards2 = offerRecommendationCards;
            i15 = (interfaceC3048aMo12172C.mo12203Q(offerRecommendationCards2) ? 4 : 2) | i14;
        } else {
            offerRecommendationCards2 = offerRecommendationCards;
            i15 = i14;
        }
        String str2 = str;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        } else {
            function12 = function1;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1234185065, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationMediaBox (OffersRecommendationSingleCard.kt:637)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 9) & 14));
            OfferRecommendationCards.Badges badges = offerRecommendationCards2.getBadges();
            List<OffersRecommendationBadges.Heading> listM133034a = (badges == null || (offersRecommendationBadges3 = badges.getOffersRecommendationBadges()) == null) ? null : offersRecommendationBadges3.m133034a();
            interfaceC3048aMo12172C.mo12271u(-520796415);
            List<OffersRecommendationBadges.Heading> list = listM133034a;
            if (list != null) {
                list.isEmpty();
            }
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12812o());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            OfferRecommendationCards.Badges badges2 = offerRecommendationCards.getBadges();
            List<OffersRecommendationBadges.Heading> listM133034a2 = (badges2 == null || (offersRecommendationBadges2 = badges2.getOffersRecommendationBadges()) == null) ? null : offersRecommendationBadges2.m133034a();
            interfaceC3048aMo12172C.mo12271u(828960932);
            if (listM133034a2 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i17 = 0;
                for (Object obj : listM133034a2) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        C41063f.m123537x();
                    }
                    EgdsStandardBadge egdsStandardBadge = ((OffersRecommendationBadges.Heading) obj).getEgdsStandardBadge();
                    String str3 = "Heading_" + i17;
                    boolean z14 = i17 == 0;
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                    m23668K(egdsStandardBadge, str3, str2, z14, null, interfaceC3048a3, (i15 << 3) & 896, 16);
                    str2 = str;
                    interfaceC3048aMo12172C = interfaceC3048a3;
                    i17 = i18;
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            Unit unit2 = Unit.f159932a;
            interfaceC3048a2.mo12262r();
            OfferRecommendationCards.TripSaveItem tripSaveItem = offerRecommendationCards.getTripSaveItem();
            interfaceC3048a2.mo12271u(-520773039);
            if (tripSaveItem != null) {
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                m23659B(tripSaveItem, c2024l.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12811n()), function12, str, interfaceC3048a4, (i15 & 896) | ((i15 << 6) & 7168));
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a2.mo12262r();
            OfferRecommendationCards.Badges badges3 = offerRecommendationCards.getBadges();
            OffersRecommendationBadges.Sponsored sponsored = (badges3 == null || (offersRecommendationBadges = badges3.getOffersRecommendationBadges()) == null) ? null : offersRecommendationBadges.getSponsored();
            interfaceC3048a2.mo12271u(-520765087);
            if (sponsored != null) {
                m23726x(c2024l.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12801d()), sponsored, interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C4998p0.m23677T(offerRecommendationCards, str, function1, function2, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m23677T(OfferRecommendationCards offerRecommendationCards, String str, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23676S(offerRecommendationCards, str, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m23678U(OfferRecommendationCards offerRecommendationCards, Function1<? super AbstractC4997p, Unit> function1, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final OfferRecommendationCards offerRecommendationCards2;
        final Function1<? super AbstractC4997p, Unit> function12;
        final String str2;
        List<OfferRecommendationCards.Image> listM133020c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1718963208);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offerRecommendationCards) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            offerRecommendationCards2 = offerRecommendationCards;
            function12 = function1;
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1718963208, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationMediaSection (OffersRecommendationSingleCard.kt:366)");
            }
            OfferRecommendationCards.Media media = offerRecommendationCards.getMedia();
            OfferRecommendationCards.OnImage onImage = media.getOnImage();
            OfferRecommendationCards.OnRecommendationMediaItem onRecommendationMediaItem = media.getOnRecommendationMediaItem();
            OfferRecommendationCards.OnRecommendationImageGallery onRecommendationImageGallery = media.getOnRecommendationImageGallery();
            if (onImage != null) {
                interfaceC3048aMo12172C.mo12271u(1170915940);
                offerRecommendationCards2 = offerRecommendationCards;
                function12 = function1;
                str2 = str;
                m23672O(offerRecommendationCards2, str2, onImage.getOffersRecommendationImage().getUrl(), onImage.getOffersRecommendationImage().getDescription(), C32718a.m96930d(onImage.getOffersRecommendationImage().getAspectRatio(), C4973d.f27114a.m23626a()), function12, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112) | ((i15 << 12) & 458752));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                offerRecommendationCards2 = offerRecommendationCards;
                function12 = function1;
                if (onRecommendationMediaItem != null) {
                    interfaceC3048aMo12172C.mo12271u(1171473165);
                    m23666I(offerRecommendationCards2, str, function12, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112) | ((i15 << 3) & 896));
                    interfaceC3048aMo12172C.mo12262r();
                    str2 = str;
                } else if (onRecommendationImageGallery == null || (listM133020c = onRecommendationImageGallery.m133020c()) == null || listM133020c.size() != 1) {
                    str2 = str;
                    if (onRecommendationImageGallery == null || onRecommendationImageGallery.m133020c().isEmpty()) {
                        interfaceC3048aMo12172C.mo12271u(1172696208);
                        m23672O(offerRecommendationCards2, str2, null, null, C4973d.f27114a.m23626a(), function12, interfaceC3048aMo12172C, (i15 & 14) | 28032 | ((i15 >> 3) & 112) | ((i15 << 12) & 458752));
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1172416495);
                        m23664G(offerRecommendationCards2, str2, onRecommendationImageGallery, function12, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112) | ((i15 << 6) & 7168));
                        function12 = function12;
                        interfaceC3048aMo12172C.mo12262r();
                    }
                } else {
                    interfaceC3048aMo12172C.mo12271u(1171741315);
                    OffersRecommendationImage offersRecommendationImage = ((OfferRecommendationCards.Image) CollectionsKt.m123361v0(onRecommendationImageGallery.m133020c())).getOnImage().getOffersRecommendationImage();
                    str2 = str;
                    m23672O(offerRecommendationCards2, str2, offersRecommendationImage.getUrl(), offersRecommendationImage.getDescription(), C32718a.m96930d(offersRecommendationImage.getAspectRatio(), C4973d.f27114a.m23626a()), function12, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112) | ((i15 << 12) & 458752));
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23679V(offerRecommendationCards2, function12, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m23679V(OfferRecommendationCards offerRecommendationCards, Function1 function1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23678U(offerRecommendationCards, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018e  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23680W(@org.jetbrains.annotations.NotNull final kw.OffersRecommendationCarousel.Card r29, boolean r30, final int r31, float r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ao2.AbstractC4997p, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ao2.C4998p0.m23680W(kw.h0$a, boolean, int, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final int m23681X(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: Y */
    public static final Modifier m23682Y(String str, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, final Function1 function1, final OffersRecommendationCarousel.Card card, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78233p.m245735z(C3343t0.m14150a(conditional, new Function1() { // from class: ao2.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4998p0.m23683Z(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
            }
        }), str, new ComposableSize(m23681X(interfaceC53449i1), m23693e0(interfaceC53449i12)), false, false, false, null, new Function0() { // from class: ao2.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4998p0.m23685a0(function1, card);
            }
        }, 60, null);
    }

    /* renamed from: Z */
    public static final Unit m23683Z(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m23691d0(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m23695f0(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m23685a0(Function1 function1, OffersRecommendationCarousel.Card card) {
        m23719r0(function1, card);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m23687b0(Function1 function1, OffersRecommendationCarousel.Card card) {
        function1.invoke(new AbstractC4997p.a(card.getOfferRecommendationCards().getCardAction()));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m23689c0(OffersRecommendationCarousel.Card card, boolean z14, int i14, float f14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m23680W(card, z14, i14, f14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m23691d0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: e0 */
    public static final int m23693e0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: f0 */
    public static final void m23695f0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: g0 */
    public static final Modifier m23697g0(String str, final Function1 function1, final OffersRecommendationCarousel.Card card, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78219b.m245650d(conditional, str, null, 0.0f, true, 0L, new Function0() { // from class: ao2.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4998p0.m23699h0(function1, card);
            }
        }, 22, null);
    }

    /* renamed from: h0 */
    public static final Unit m23699h0(Function1 function1, OffersRecommendationCarousel.Card card) {
        m23719r0(function1, card);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m23701i0(final OfferRecommendationCards.Detail detail, final boolean z14, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2 = str;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1427202638);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(detail) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1427202638, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.Rating (OffersRecommendationSingleCard.kt:295)");
            }
            OfferRecommendationCards.OnProductRatingSummary onProductRatingSummary = detail.getContent().getOnProductRatingSummary();
            if (onProductRatingSummary != null) {
                DiscoveryRatingSummary discoveryRatingSummaryM23721s0 = m23721s0(onProductRatingSummary, z14);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
                if (discoveryRatingSummaryM23721s0.getTheme() != null) {
                    interfaceC3048aMo12172C.mo12271u(428711880);
                    C74620k.m234715m(discoveryRatingSummaryM23721s0, str2, modifierM7352o, new GuestRatingBadgeConfig(null, null, true, 3, null), null, false, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | (GuestRatingBadgeConfig.f38009d << 9), 48);
                    interfaceC3048aMo12172C.mo12262r();
                    str2 = str;
                } else {
                    interfaceC3048aMo12172C.mo12271u(429062459);
                    str2 = str;
                    C74624o.m234728d(discoveryRatingSummaryM23721s0, str2, modifierM7352o, null, null, null, interfaceC3048aMo12172C, (i15 >> 3) & 112, 56);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23703j0(detail, z14, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m23703j0(OfferRecommendationCards.Detail detail, boolean z14, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23701i0(detail, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m23705k0(final OfferRecommendationCards.Heading heading, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(81176258);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(81176258, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.TitleAndSubTitleSection (OffersRecommendationSingleCard.kt:568)");
            }
            String title = heading.getTitle();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            EnumC52075c enumC52075c = EnumC52075c.f208135f;
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d, enumC52075c, 0, null, 12, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16)), "Recommendation offer title " + str);
            C33529t.Companion companion2 = C33529t.INSTANCE;
            C18465v0.m46468a(title, dVar, modifierM15206a, companion2.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 27648, 32);
            String subTitle = heading.getSubTitle();
            if (subTitle == null || subTitle.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C4998p0.m23707l0(heading, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            C18465v0.m46468a(subTitle, new AbstractC52073a.c(EnumC52076d.f208148e, enumC52075c, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7350m(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), "Recommendation offer subtitle " + str), companion2.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ao2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23709m0(heading, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m23707l0(OfferRecommendationCards.Heading heading, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23705k0(heading, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m23709m0(OfferRecommendationCards.Heading heading, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23705k0(heading, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final DisplayPrice m23717q0(List<PropertyPrice.DisplayMessage> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, ((PropertyPrice.DisplayMessage) it.next()).getPriceDisplayMessage().m208341b());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            DisplayPrice displayPrice = ((PriceDisplayMessage.LineItem) obj).getDisplayPrice();
            if (C41405k.m130399B(displayPrice != null ? displayPrice.getRole() : null, "LEAD", false, 2, null)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((PriceDisplayMessage.LineItem) it4.next()).getDisplayPrice());
        }
        return (DisplayPrice) CollectionsKt.firstOrNull(arrayList3);
    }

    /* renamed from: r0 */
    public static final void m23719r0(Function1<? super AbstractC4997p, Unit> function1, OffersRecommendationCarousel.Card card) {
        function1.invoke(new AbstractC4997p.c(card.getOfferRecommendationCards().getImpression().getOffersRecommendationClientSideAnalytics()));
    }

    /* renamed from: s0 */
    public static final DiscoveryRatingSummary m23721s0(OfferRecommendationCards.OnProductRatingSummary onProductRatingSummary, boolean z14) {
        String primary = onProductRatingSummary.getPrimary();
        String secondary = onProductRatingSummary.getSecondary();
        List<OfferRecommendationCards.SupportingMessage> listM133016d = onProductRatingSummary.m133016d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM133016d, 10));
        Iterator<T> it = listM133016d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OfferRecommendationCards.OnEGDSPlainText onEGDSPlainText = ((OfferRecommendationCards.SupportingMessage) it.next()).getOnEGDSPlainText();
            String text = onEGDSPlainText != null ? onEGDSPlainText.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new DiscoveryRatingSummary.SupportingMessage("", new DiscoveryRatingSummary.OnEGDSPlainText(text), null));
        }
        return new DiscoveryRatingSummary(onProductRatingSummary.getAccessibilityLabel(), z14 ? new DiscoveryRatingSummary.Icon("", new Icon(Constants.HOTEL_FILTER_RATING_KEY, "rating icon", uh1.EXTRA_SMALL, Constants.HOTEL_FILTER_RATING_KEY, wh1.f368260default, null, null)) : null, primary, secondary, arrayList, onProductRatingSummary.getTheme());
    }

    /* renamed from: x */
    public static final void m23726x(final Modifier modifier, final OffersRecommendationBadges.Sponsored sponsored, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-362884775);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(sponsored) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-362884775, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.AdBadge (OffersRecommendationSingleCard.kt:674)");
            }
            OffersRecommendationBadges.OnEGDSStandardBadge onEGDSStandardBadge = sponsored.getOnEGDSStandardBadge();
            final EgdsStandardBadge egdsStandardBadge = onEGDSStandardBadge != null ? onEGDSStandardBadge.getEgdsStandardBadge() : null;
            OffersRecommendationBadges.OnAdTransparencyTrigger onAdTransparencyTrigger = sponsored.getOnAdTransparencyTrigger();
            final AdTransparencyTrigger adTransparencyTrigger = onAdTransparencyTrigger != null ? onAdTransparencyTrigger.getAdTransparencyTrigger() : null;
            String text = egdsStandardBadge != null ? egdsStandardBadge.getText() : null;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(348312770);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardBadge);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ao2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4998p0.m23727y(egdsStandardBadge, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null);
            Modifier modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null);
            interfaceC3048aMo12172C.mo12271u(348319398);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(adTransparencyTrigger);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ao2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4998p0.m23728z(adTransparencyTrigger, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C22960f.m67283b(adTransparencyTrigger, text, modifierM241498f, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4998p0.m23658A(modifier, sponsored, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m23727y(EgdsStandardBadge egdsStandardBadge, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = egdsStandardBadge != null ? egdsStandardBadge.getAccessibility() : null;
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m23728z(AdTransparencyTrigger adTransparencyTrigger, InterfaceC77038w semantics) {
        AdTransparencyTrigger.AdTransparencyButton adTransparencyButton;
        AdTransparencyButton adTransparencyButton2;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = (adTransparencyTrigger == null || (adTransparencyButton = adTransparencyTrigger.getAdTransparencyButton()) == null || (adTransparencyButton2 = adTransparencyButton.getAdTransparencyButton()) == null) ? null : adTransparencyButton2.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }
}
