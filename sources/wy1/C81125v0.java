package wy1;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2022k0;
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
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kb3.EnumC39133a;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.EnumC45615c;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import ma3.C46540c;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.PropertyRecommendationsCard;
import p183dn.PropertyRecommendationsCardAction;
import p183dn.PropertyRecommendationsFooterAction;
import p307i2.C33519j;
import p307i2.C33520k;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.PropertyRecommendationsQuery;
import p724x1.C81400d;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62203e;
import rz2.C66903q;
import s30.TripsSaveItem;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: PropertyRecommendationsView.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\u001aE\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0015\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001aE\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010\"\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0003¢\u0006\u0004\b\"\u0010#\u001a%\u0010$\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0003¢\u0006\u0004\b$\u0010#\u001a\u001f\u0010%\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0003¢\u0006\u0004\b)\u0010*\u001a'\u0010,\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0003¢\u0006\u0004\b,\u0010-\u001a!\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b0\u00101\u001a\u001f\u00102\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b2\u0010&\u001a\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106\u001a\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u000203H\u0007¢\u0006\u0004\b8\u00106\u001a\u0017\u00109\u001a\u00020\b2\u0006\u00107\u001a\u000203H\u0007¢\u0006\u0004\b9\u00106\u001a\u0017\u0010;\u001a\u00020\b2\u0006\u0010:\u001a\u000203H\u0007¢\u0006\u0004\b;\u00106\u001a-\u0010>\u001a\u00020\b2\u0006\u0010<\u001a\u0002032\u0006\u0010=\u001a\u0002032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0007¢\u0006\u0004\b>\u0010?\u001a%\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u0002032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0007¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010C\u001a\u00020\b2\u0006\u0010(\u001a\u000203H\u0007¢\u0006\u0004\bC\u00106\u001a\u001f\u0010D\u001a\u00020\b2\u0006\u0010\u000f\u001a\u0002032\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\bD\u0010E\u001a\u001f\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u0002032\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\bG\u0010E\u001a\u001f\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u0002032\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\bI\u0010E\u001a\u001f\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u0002032\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\bK\u0010E¨\u0006O²\u0006\u000e\u0010M\u001a\u00020L8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010N\u001a\u00020L8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwm/o$c;", "data", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalytics", "Lkotlin/Function1;", "Ls30/zj;", "", "tripSaveItem", "", "isVrboApp", "N0", "(Lwm/o$c;Lly1/m0;Lly1/f0;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/runtime/a;I)V", "Lwm/o$e;", "heading", "L0", "(Lwm/o$e;Landroidx/compose/runtime/a;I)V", "", "Lwm/o$a;", "cards", "G0", "(Ljava/util/List;Lly1/m0;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/runtime/a;I)V", "Lwm/o$d;", "footer", "I0", "(Lwm/o$d;Lly1/m0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "card", "w0", "(Landroidx/compose/ui/Modifier;Lwm/o$a;Lly1/m0;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/runtime/a;II)V", "Ln0/i1;", "showDisclaimerDialog", "p0", "(Lwm/o$a;Ln0/i1;Landroidx/compose/runtime/a;I)V", "n0", "X", "(Lwm/o$a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ldn/o7$d;", AppsFlyerConstants.PRICE, "O", "(Ldn/o7$d;Landroidx/compose/runtime/a;I)V", "disclaimerDialog", "M", "(Ldn/o7$d;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Ldn/p7;", "cardAction", "Q0", "(Ldn/p7;Lly1/m0;)V", "s0", "", "dates", "Q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "priceLegends", "e0", "g0", "priceTotal", "i0", "disclaimer", "close", "I", "(Ljava/lang/String;Ljava/lang/String;Ln0/i1;Landroidx/compose/runtime/a;I)V", "priceMarked", "b0", "(Ljava/lang/String;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Z", "S", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "rating", "k0", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "r0", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "V", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wy1.v0 */
/* loaded from: classes18.dex */
public final class C81125v0 {

    /* compiled from: PropertyRecommendationsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wy1.v0$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyRecommendationsCard.LegacyPrice f335003d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f335004e;

        public a(PropertyRecommendationsCard.LegacyPrice legacyPrice, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f335003d = legacyPrice;
            this.f335004e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m256546a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-832283196, i14, -1, "com.eg.shareduicomponents.destination.propertyrecs.PriceTotalDiscount.<anonymous> (PropertyRecommendationsView.kt:398)");
            }
            PropertyRecommendationsCard.LegacyPrice legacyPrice = this.f335003d;
            String strM143766y0 = legacyPrice != null ? C45622e0.m143766y0(legacyPrice) : null;
            if (strM143766y0 == null) {
                strM143766y0 = "";
            }
            C81125v0.m256493Z(strM143766y0, interfaceC3048a, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048a, i15)), interfaceC3048a, 0);
            PropertyRecommendationsCard.LegacyPrice legacyPrice2 = this.f335003d;
            String strM143769z0 = legacyPrice2 != null ? C45622e0.m143769z0(legacyPrice2) : null;
            C81125v0.m256497b0(strM143769z0 != null ? strM143769z0 : "", this.f335004e, interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48517z5(interfaceC3048a, i15)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m256546a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PropertyRecommendationsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wy1.v0$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyRecommendationsQuery.Card> f335005d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f335006e;

        /* renamed from: f */
        public final /* synthetic */ Function3<TripsSaveItem, InterfaceC3048a, Integer, Unit> f335007f;

        /* renamed from: g */
        public final /* synthetic */ boolean f335008g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<PropertyRecommendationsQuery.Card> list, InterfaceC45644m0 interfaceC45644m0, Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14) {
            this.f335005d = list;
            this.f335006e = interfaceC45644m0;
            this.f335007f = function3;
            this.f335008g = z14;
        }

        /* renamed from: a */
        public final void m256547a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1850355008, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendationsCarousel.<anonymous> (PropertyRecommendationsView.kt:190)");
            }
            C81125v0.m256539w0(null, this.f335005d.get(i14), this.f335006e, this.f335007f, this.f335008g, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m256547a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final void m256452A0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: B0 */
    public static final Unit m256454B0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m256543y0(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m256452A0(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final Unit m256456C0(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m256458D0(PropertyRecommendationsCardAction propertyRecommendationsCardAction, InterfaceC45644m0 interfaceC45644m0, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        m256484Q0(propertyRecommendationsCardAction, interfaceC45644m0);
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m256460E0(PropertyRecommendationsQuery.Card card, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241670w0(semantics, new C81400d(C45622e0.m143756v(card) + ". " + C45622e0.m143641B(card), null, null, 6, null));
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final Unit m256462F0(Modifier modifier, PropertyRecommendationsQuery.Card card, InterfaceC45644m0 interfaceC45644m0, Function3 function3, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m256539w0(modifier, card, interfaceC45644m0, function3, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final void m256464G0(final List<PropertyRecommendationsQuery.Card> list, final InterfaceC45644m0 interfaceC45644m0, final Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> function3, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1148893494);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1148893494, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendationsCarousel (PropertyRecommendationsView.kt:169)");
            }
            int size = list.size();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsContainerCarousel");
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146583h(size, modifierM15206a, cVarM12809l, null, new CarouselFreeScrollItemSpacingStyle(c18518c.m48120B5(interfaceC3048aMo12172C, i16), null), new CarouselFreeScrollVisibleItemStyle(2, 2, 3), new CarouselFreeScrollPeekStyle(c18518c.m48128C5(interfaceC3048aMo12172C, i16), null), new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(1850355008, true, new b(list, interfaceC45644m0, function3, z14), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollItemSpacingStyle.f216060d << 12) | 432 | (CarouselFreeScrollVisibleItemStyle.f216068d << 15) | (CarouselFreeScrollPeekStyle.f216064d << 18) | (AbstractC53901a.a.f216054e << 21), 196608, 32520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256466H0(list, interfaceC45644m0, function3, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H0 */
    public static final Unit m256466H0(List list, InterfaceC45644m0 interfaceC45644m0, Function3 function3, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256464G0(list, interfaceC45644m0, function3, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m256467I(@NotNull String disclaimer, @NotNull final String close, @NotNull final InterfaceC53449i1<Boolean> showDisclaimerDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(showDisclaimerDialog, "showDisclaimerDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-390275220);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(disclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(close) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showDisclaimerDialog) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = disclaimer;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-390275220, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.DialogDisclaimer (PropertyRecommendationsView.kt:496)");
            }
            if (showDisclaimerDialog.getValue().booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-124103873);
                int i16 = i15 & 896;
                boolean z14 = i16 == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wy1.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81125v0.m256469J(showDisclaimerDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(close, false, (Function0) objMo12199O)};
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                interfaceC3048aMo12172C.mo12271u(-124098433);
                boolean z15 = i16 == 256;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: wy1.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81125v0.m256471K(showDisclaimerDialog);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                str = disclaimer;
                C18450q.m46268e(str, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 & 14) | 48 | (EGDSDialogButtonAttributes.f187439d << 6));
            } else {
                str = disclaimer;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256473L(str, close, showDisclaimerDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I0 */
    public static final void m256468I0(final PropertyRecommendationsQuery.Footer footer, final InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2043005128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(footer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2043005128, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendationsFooter (PropertyRecommendationsView.kt:204)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final ClientSideAnalytics clientSideAnalyticsM143685W = C45622e0.m143685W(footer);
            final PropertyRecommendationsFooterAction.Action actionM143683V = C45622e0.m143683V(footer);
            String strM143687X = C45622e0.m143687X(footer);
            if (strM143687X != null) {
                AbstractC72106j.d dVar = new AbstractC72106j.d(strM143687X, EnumC72105i.f289076g, false, false, C18376R.drawable.icon__arrow_forward, null, 44, null);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "PropertyRecsContainerFooter");
                interfaceC3048aMo12172C.mo12271u(-265365146);
                boolean zMo12203Q = ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0))) | interfaceC3048aMo12172C.mo12203Q(actionM143683V) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143685W);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: wy1.p0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81125v0.m256470J0(actionM143683V, tracking, clientSideAnalyticsM143685W, interfaceC45644m0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256472K0(footer, interfaceC45644m0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m256469J(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final Unit m256470J0(PropertyRecommendationsFooterAction.Action action, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC45644m0 interfaceC45644m0) {
        if (action != null) {
            interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(action.getTarget()), action.getResource().getValue());
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m256471K(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m256472K0(PropertyRecommendationsQuery.Footer footer, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256468I0(footer, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m256473L(String str, String str2, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256467I(str, str2, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final void m256474L0(final PropertyRecommendationsQuery.Heading heading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-132464721);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-132464721, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendationsHeading (PropertyRecommendationsView.kt:151)");
            }
            String strM143648D0 = C45622e0.m143648D0(heading);
            if (strM143648D0 != null) {
                C18400a1.m45685a(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsContainerHeading"), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), new EGDSTypographyAttributes(strM143648D0, null, false, null, null, 0, 62, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (AbstractC52077e.g.f208222k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256476M0(heading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final void m256475M(final PropertyRecommendationsCard.LegacyPrice legacyPrice, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1043831199);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legacyPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1043831199, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PriceTotalDiscount (PropertyRecommendationsView.kt:395)");
            }
            if (legacyPrice != null) {
                C45622e0.m143675R(legacyPrice);
            }
            C1997d0.m7318a(null, null, null, 0, 0, null, C76975c.m241308e(-832283196, true, new a(legacyPrice, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 63);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256477N(legacyPrice, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M0 */
    public static final Unit m256476M0(PropertyRecommendationsQuery.Heading heading, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256474L0(heading, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m256477N(PropertyRecommendationsCard.LegacyPrice legacyPrice, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256475M(legacyPrice, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final void m256478N0(@NotNull final PropertyRecommendationsQuery.Data data, @NotNull InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> tripSaveItem, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        int i16;
        final InterfaceC45644m0 linkClickListener = interfaceC45644m0;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(tripSaveItem, "tripSaveItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1967342742);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripSaveItem) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        int i17 = i15;
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1967342742, i17, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendationsView (PropertyRecommendationsView.kt:119)");
            }
            ClientSideAnalytics clientSideAnalyticsM143757v0 = C45622e0.m143757v0(data);
            final DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143743q1 = clientSideAnalyticsM143757v0 != null ? C45622e0.m143743q1(clientSideAnalyticsM143757v0) : null;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            String referrerId = destinationRecommendationAnalyticsM143743q1 != null ? destinationRecommendationAnalyticsM143743q1.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            interfaceC3048aMo12172C.mo12271u(798652626);
            boolean zMo12203Q = ((i17 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalyticsM143743q1) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wy1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81125v0.m256480O0(destinationRecommendationAnalyticsM143743q1, tracking, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(companion, referrerId, false, false, (Function0) objMo12199O, 6, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245677h);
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
            PropertyRecommendationsQuery.RecommendationsModule recommendationsModule = data.getRecommendationsModule();
            PropertyRecommendationsQuery.Heading heading = recommendationsModule != null ? recommendationsModule.getHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-26464421);
            if (heading == null) {
                i16 = 0;
            } else {
                i16 = 0;
                m256474L0(heading, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, i16);
            List<PropertyRecommendationsQuery.Card> listM143645C0 = C45622e0.m143645C0(data);
            interfaceC3048aMo12172C.mo12271u(-26458653);
            if (listM143645C0 == null) {
                linkClickListener = interfaceC45644m0;
            } else {
                int i19 = i17 >> 3;
                m256464G0(listM143645C0, interfaceC45644m0, tripSaveItem, z15, interfaceC3048aMo12172C, (i17 & 112) | (i19 & 896) | (i19 & 7168));
                linkClickListener = interfaceC45644m0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            PropertyRecommendationsQuery.RecommendationsModule recommendationsModule2 = data.getRecommendationsModule();
            PropertyRecommendationsQuery.Footer footer = recommendationsModule2 != null ? recommendationsModule2.getFooter() : null;
            interfaceC3048aMo12172C.mo12271u(-26447538);
            if (footer != null) {
                m256468I0(footer, linkClickListener, interfaceC3048aMo12172C, i17 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256482P0(data, linkClickListener, externalDestinationAnalyticsData, tripSaveItem, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final void m256479O(final PropertyRecommendationsCard.LegacyPrice legacyPrice, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1240651859);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(legacyPrice) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1240651859, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PriceTotalNoDiscount (PropertyRecommendationsView.kt:384)");
            }
            String strM143639A0 = legacyPrice != null ? C45622e0.m143639A0(legacyPrice) : null;
            if (strM143639A0 == null) {
                strM143639A0 = "";
            }
            m256493Z(strM143639A0, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256481P(legacyPrice, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O0 */
    public static final Unit m256480O0(DestinationRecommendationAnalytics destinationRecommendationAnalytics, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m256481P(PropertyRecommendationsCard.LegacyPrice legacyPrice, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256479O(legacyPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final Unit m256482P0(PropertyRecommendationsQuery.Data data, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function3 function3, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256478N0(data, interfaceC45644m0, externalDestinationAnalyticsData, function3, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m256483Q(@NotNull final String dates, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dates, "dates");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-800896303);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dates) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-800896303, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardDates (PropertyRecommendationsView.kt:447)");
            }
            C18465v0.m46468a(dates, new AbstractC52073a.b(null, EnumC52075c.f208135f, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsCardTripDates"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256485R(dates, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final void m256484Q0(PropertyRecommendationsCardAction propertyRecommendationsCardAction, InterfaceC45644m0 interfaceC45644m0) {
        if (propertyRecommendationsCardAction != null) {
            interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(propertyRecommendationsCardAction.getTarget()), propertyRecommendationsCardAction.getResource().getValue());
        }
    }

    /* renamed from: R */
    public static final Unit m256485R(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256483Q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m256486S(String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1919685629);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1919685629, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardHeading (PropertyRecommendationsView.kt:551)");
            }
            AbstractC52077e.i iVar = AbstractC52077e.i.f208233b;
            int iM99527c = C33519j.INSTANCE.m99527c();
            EnumC39133a enumC39133a = EnumC39133a.f151750h;
            interfaceC3048aMo12172C.mo12271u(-1912855766);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wy1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81125v0.m256487T((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            C18400a1.m45686b(str2, iVar, C77028m.m241495c(modifier, (Function1) objMo12199O), null, false, enumC39133a, null, iM99527c, interfaceC3048aMo12172C, (i15 & 14) | 196608 | (AbstractC52077e.i.f208242k << 3), 88);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256488U(str2, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m256487T(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m256488U(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m256486S(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m256489V(final String str, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1948546916);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1948546916, i16, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardImage (PropertyRecommendationsView.kt:580)");
            }
            modifier2 = modifier;
            C18399a0.m45666b(new AbstractC62206h.Remote(str, false, null, false, 14, null), modifier2, null, null, EnumC62199a.f247569f, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), null, 0, false, null, null, null, null, interfaceC3048aMo12172C, (i16 & 112) | 221184, 0, 8140);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256490W(str, modifier2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m256490W(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256489V(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m256491X(final PropertyRecommendationsQuery.Card card, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1037202602);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1037202602, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardInfo (PropertyRecommendationsView.kt:364)");
            }
            String strM143759w = C45622e0.m143759w(card);
            interfaceC3048aMo12172C.mo12271u(-796889097);
            if (strM143759w != null) {
                m256489V(strM143759w, C2043r1.m7568c(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.35f), interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String strM143756v = C45622e0.m143756v(card);
            interfaceC3048aMo12172C.mo12271u(-796882699);
            if (strM143756v != null) {
                m256486S(strM143756v, modifier, interfaceC3048aMo12172C, i15 & 112);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            m256531s0(card, modifier, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256492Y(card, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m256492Y(PropertyRecommendationsQuery.Card card, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m256491X(card, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m256493Z(@NotNull final String price, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(price, "price");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1393552269);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(price) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1393552269, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardPrice (PropertyRecommendationsView.kt:540)");
            }
            C18465v0.m46468a(price, new AbstractC52073a.c(null, EnumC52075c.f208135f, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsCardTripPrice"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256495a0(price, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m256495a0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256493Z(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m256497b0(@NotNull final String priceMarked, @NotNull final InterfaceC53449i1<Boolean> showDisclaimerDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(priceMarked, "priceMarked");
        Intrinsics.checkNotNullParameter(showDisclaimerDialog, "showDisclaimerDialog");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1137163274);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(priceMarked) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showDisclaimerDialog) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1137163274, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardPriceMarked (PropertyRecommendationsView.kt:517)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsCardTripPriceMarked");
            interfaceC3048aMo12172C.mo12271u(1748409373);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wy1.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81125v0.m256499c0(tracking, showDisclaimerDialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null);
            C33520k.Companion companion = C33520k.INSTANCE;
            C18465v0.m46468a(priceMarked, new AbstractC52073a.c(null, null, 0, companion.m99539b().m99537f(companion.m99541d()), 7, null), modifierM8471d, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256501d0(priceMarked, showDisclaimerDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m256499c0(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        C45622e0.m143643B1(interfaceC74590v, new ClientSideAnalytics("price.disclaimer.dialog", "App.Hotels.Infosite.RoomsAndRates.PriceDisclaimerDialog", vr0.f205000g));
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m256501d0(String str, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256497b0(str, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m256503e0(@NotNull final String priceLegends, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(priceLegends, "priceLegends");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1248342034);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(priceLegends) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1248342034, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardPricePerNight (PropertyRecommendationsView.kt:458)");
            }
            C18465v0.m46468a(priceLegends, new AbstractC52073a.b(null, EnumC52075c.f208135f, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsCardTripPerNight"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256505f0(priceLegends, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m256505f0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256503e0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m256507g0(@NotNull final String priceLegends, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(priceLegends, "priceLegends");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1013982560);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(priceLegends) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1013982560, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardPriceTaxes (PropertyRecommendationsView.kt:469)");
            }
            C18465v0.m46468a(priceLegends, new AbstractC52073a.b(null, EnumC52075c.f208135f, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsCardTripTaxes"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256509h0(priceLegends, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m256509h0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256507g0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m256511i0(@NotNull final String priceTotal, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(priceTotal, "priceTotal");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-652020395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(priceTotal) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-652020395, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardPriceTotal (PropertyRecommendationsView.kt:480)");
            }
            C18465v0.m46468a(priceTotal, new AbstractC52073a.b(null, EnumC52075c.f208135f, 0, null, 13, null), C3519q2.m15206a(Modifier.INSTANCE, "PropertyRecsCardTripPriceTotal"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256513j0(priceTotal, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m256513j0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256511i0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m256515k0(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1493728100);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1493728100, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardRating (PropertyRecommendationsView.kt:562)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208150g, null, 0, null, 14, null);
            interfaceC3048aMo12172C.mo12271u(-1567160837);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wy1.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81125v0.m256517l0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, cVar, C77028m.m241495c(modifier, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256519m0(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m256517l0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m256519m0(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256515k0(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m256521n0(final PropertyRecommendationsQuery.Card card, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1390927046);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1390927046, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardReviewAndPrice (PropertyRecommendationsView.kt:330)");
            }
            PropertyRecommendationsCard.LegacyPrice legacyPriceM143768z = C45622e0.m143768z(card);
            if (legacyPriceM143768z == null || !C45622e0.m143682U0(legacyPriceM143768z)) {
                interfaceC3048aMo12172C.mo12271u(-2096934062);
                m256479O(legacyPriceM143768z, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-2097001890);
                m256475M(legacyPriceM143768z, interfaceC53449i1, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143642B0 = legacyPriceM143768z != null ? C45622e0.m143642B0(legacyPriceM143768z) : null;
            if (strM143642B0 == null) {
                strM143642B0 = "";
            }
            m256511i0(strM143642B0, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143763x0 = legacyPriceM143768z != null ? C45622e0.m143763x0(legacyPriceM143768z) : null;
            if (strM143763x0 == null) {
                strM143763x0 = "";
            }
            m256503e0(strM143763x0, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143662K0 = legacyPriceM143768z != null ? C45622e0.m143662K0(legacyPriceM143768z) : null;
            if (strM143662K0 == null) {
                strM143662K0 = "";
            }
            m256507g0(strM143662K0, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143663L = legacyPriceM143768z != null ? C45622e0.m143663L(legacyPriceM143768z) : null;
            if (strM143663L == null) {
                strM143663L = "";
            }
            m256483Q(strM143663L, interfaceC3048aMo12172C, 0);
            String strM143675R = legacyPriceM143768z != null ? C45622e0.m143675R(legacyPriceM143768z) : null;
            if (strM143675R == null) {
                strM143675R = "";
            }
            String strM143655H = legacyPriceM143768z != null ? C45622e0.m143655H(legacyPriceM143768z) : null;
            m256467I(strM143675R, strM143655H != null ? strM143655H : "", interfaceC53449i1, interfaceC3048aMo12172C, (i15 << 3) & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256523o0(card, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m256523o0(PropertyRecommendationsQuery.Card card, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256521n0(card, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final void m256525p0(final PropertyRecommendationsQuery.Card card, final InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(454615599);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(454615599, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardReviewAndPriceVrbo (PropertyRecommendationsView.kt:300)");
            }
            PropertyRecommendationsCard.LegacyPrice legacyPriceM143768z = C45622e0.m143768z(card);
            if (legacyPriceM143768z == null || !C45622e0.m143682U0(legacyPriceM143768z)) {
                interfaceC3048aMo12172C.mo12271u(482837705);
                m256479O(legacyPriceM143768z, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(482769877);
                m256475M(legacyPriceM143768z, interfaceC53449i1, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143763x0 = legacyPriceM143768z != null ? C45622e0.m143763x0(legacyPriceM143768z) : null;
            if (strM143763x0 == null) {
                strM143763x0 = "";
            }
            m256503e0(strM143763x0, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143642B0 = legacyPriceM143768z != null ? C45622e0.m143642B0(legacyPriceM143768z) : null;
            if (strM143642B0 == null) {
                strM143642B0 = "";
            }
            m256511i0(strM143642B0, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            String strM143663L = legacyPriceM143768z != null ? C45622e0.m143663L(legacyPriceM143768z) : null;
            if (strM143663L == null) {
                strM143663L = "";
            }
            m256483Q(strM143663L, interfaceC3048aMo12172C, 0);
            String strM143675R = legacyPriceM143768z != null ? C45622e0.m143675R(legacyPriceM143768z) : null;
            if (strM143675R == null) {
                strM143675R = "";
            }
            String strM143655H = legacyPriceM143768z != null ? C45622e0.m143655H(legacyPriceM143768z) : null;
            m256467I(strM143675R, strM143655H != null ? strM143655H : "", interfaceC53449i1, interfaceC3048aMo12172C, (i15 << 3) & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256527q0(card, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q0 */
    public static final Unit m256527q0(PropertyRecommendationsQuery.Card card, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256525p0(card, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final void m256529r0(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-992271332);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-992271332, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardReviews (PropertyRecommendationsView.kt:571)");
            }
            AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
            interfaceC3048aMo12172C.mo12271u(-1210076125);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wy1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81125v0.m256535u0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, bVar, C77028m.m241495c(modifier, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256537v0(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s0 */
    public static final void m256531s0(final PropertyRecommendationsQuery.Card card, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2020215811);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2020215811, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyCardReviews (PropertyRecommendationsView.kt:428)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strM143638A = C45622e0.m143638A(card);
            interfaceC3048aMo12172C.mo12271u(251316445);
            if (strM143638A != null) {
                m256515k0(strM143638A, modifier, interfaceC3048aMo12172C, i15 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(modifier, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            String strM143644C = C45622e0.m143644C(card);
            interfaceC3048aMo12172C.mo12271u(251323551);
            if (strM143644C != null) {
                m256529r0(strM143644C, modifier, interfaceC3048aMo12172C, i15 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256533t0(card, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t0 */
    public static final Unit m256533t0(PropertyRecommendationsQuery.Card card, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256531s0(card, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m256535u0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m256537v0(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256529r0(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final void m256539w0(Modifier modifier, @NotNull final PropertyRecommendationsQuery.Card card, @NotNull final InterfaceC45644m0 linkClickListener, @NotNull Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> function3, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        InterfaceC53489r2 interfaceC53489r2;
        final Modifier modifier3;
        PropertyRecommendationsCard.TripSaveItem tripSaveItem;
        final Function3<? super TripsSaveItem, ? super InterfaceC3048a, ? super Integer, Unit> tripSaveItem2 = function3;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(linkClickListener, "linkClickListener");
        Intrinsics.checkNotNullParameter(tripSaveItem2, "tripSaveItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-850679076);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(card) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(linkClickListener) : interfaceC3048aMo12172C.mo12203Q(linkClickListener) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripSaveItem2) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-850679076, i16, -1, "com.eg.shareduicomponents.destination.propertyrecs.PropertyRecommendationSaveItem (PropertyRecommendationsView.kt:240)");
            }
            interfaceC3048aMo12172C.mo12271u(-1304481482);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final ClientSideAnalytics clientSideAnalyticsM143762x = C45622e0.m143762x(card);
            final ClientSideAnalytics clientSideAnalyticsM143765y = C45622e0.m143765y(card);
            final PropertyRecommendationsCardAction propertyRecommendationsCardActionM143753u = C45622e0.m143753u(card);
            interfaceC3048aMo12172C.mo12271u(-1304472270);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                interfaceC53489r2 = null;
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            } else {
                interfaceC53489r2 = null;
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1304470734);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(0, interfaceC53489r2, 2, interfaceC53489r2);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            Modifier modifier5 = modifier4;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierMo7508d = c2024l.mo7508d(C3519q2.m15206a(companion2, "PropertyRecsCardContainerSaveItemtTrip"), companion3.m12810m());
            interfaceC3048aMo12172C.mo12271u(2002111791);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: wy1.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81125v0.m256454B0(interfaceC53449i12, interfaceC53449i13, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierMo7508d, (Function1) objMo12199O4);
            String referrerId = clientSideAnalyticsM143762x != null ? clientSideAnalyticsM143762x.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(m256541x0(interfaceC53449i12), m256545z0(interfaceC53449i13));
            interfaceC3048aMo12172C.mo12271u(2002126402);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143762x);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: wy1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81125v0.m256456C0(tracking, clientSideAnalyticsM143762x);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O5, 44, null);
            interfaceC3048aMo12172C.mo12271u(2002130218);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(propertyRecommendationsCardActionM143753u) | ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(linkClickListener))) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalyticsM143765y);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: wy1.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81125v0.m256458D0(propertyRecommendationsCardActionM143753u, linkClickListener, tracking, clientSideAnalyticsM143765y);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM245735z, false, null, null, (Function0) objMo12199O6, 7, null);
            interfaceC3048aMo12172C.mo12271u(2002136825);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: wy1.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81125v0.m256460E0(card, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM8471d, true, (Function1) objMo12199O7);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
            int i18 = (i16 >> 3) & 14;
            m256491X(card, modifier5, interfaceC3048aMo12172C, ((i16 << 3) & 112) | i18);
            C2049t1.m7612a(C2043r1.m7574i(companion2, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            PropertyRecommendationsCard.LegacyPrice legacyPriceM143768z = C45622e0.m143768z(card);
            interfaceC3048aMo12172C.mo12271u(1527490923);
            if (legacyPriceM143768z != null) {
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(1400953327);
                    m256525p0(card, interfaceC53449i1, interfaceC3048aMo12172C, i18 | 48);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1401056371);
                    m256521n0(card, interfaceC53449i1, interfaceC3048aMo12172C, i18 | 48);
                    interfaceC3048aMo12172C.mo12262r();
                }
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierMo7508d2 = c2024l.mo7508d(modifier5, companion3.m12811n());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d2);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            PropertyRecommendationsCard propertyRecommendationsCard = card.getPropertyRecommendationsCard();
            TripsSaveItem tripsSaveItemM143764x1 = (propertyRecommendationsCard == null || (tripSaveItem = propertyRecommendationsCard.getTripSaveItem()) == null) ? null : C45622e0.m143764x1(tripSaveItem);
            interfaceC3048aMo12172C.mo12271u(1527504141);
            if (tripsSaveItemM143764x1 == null) {
                tripSaveItem2 = function3;
            } else {
                tripSaveItem2 = function3;
                tripSaveItem2.invoke(tripsSaveItemM143764x1, interfaceC3048aMo12172C, Integer.valueOf((i16 >> 6) & 112));
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81125v0.m256462F0(modifier3, card, linkClickListener, tripSaveItem2, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x0 */
    public static final int m256541x0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: y0 */
    public static final void m256543y0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: z0 */
    public static final int m256545z0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }
}
