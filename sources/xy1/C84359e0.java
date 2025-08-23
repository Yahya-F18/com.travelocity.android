package xy1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kb3.EnumC39133a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.C45635i1;
import ly1.C45638j1;
import ly1.C45670z0;
import ly1.EnumC45615c;
import ly1.ExternalDestinationAnalyticsData;
import ly1.InterfaceC45644m0;
import ly1.LoginResultHandler;
import ly1.TravelGuideRecommendationHandler;
import ma3.C46540c;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCard;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationRecommendationCardMedia;
import p183dn.DestinationRecommendationHeading;
import p183dn.DestinationUILinkAction;
import p307i2.C33529t;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p709wm.DestinationTravelGuideRecommendationQuery;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import rz2.C66892f0;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import w12.EnumC78671a;

/* compiled from: DestinationTravelGuideRecommendationContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001az\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001at\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u000f\u0010\u001e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001c\u001a\u000f\u0010\u001f\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001f\u0010\u001c\u001a\u000f\u0010 \u001a\u00020\bH\u0003¢\u0006\u0004\b \u0010\u001c\u001a!\u0010#\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a\u008a\u0001\u0010-\u001a\u00020\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020(2\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\b0+0*2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b-\u0010.\u001a\u0096\u0001\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u00020&2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020(2\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\b0+0*2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103\u001a\u0086\u0001\u00106\u001a\u00020\r2\u0006\u0010/\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u0001042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010)\u001a\u00020(2\u0018\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\b0+0*2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b6\u00107\u001a)\u0010;\u001a\u00020\r2\u0006\u00108\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010:\u001a\u0004\u0018\u000109H\u0003¢\u0006\u0004\b;\u0010<\u001a\u0017\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=H\u0003¢\u0006\u0004\b?\u0010@\u001a)\u0010C\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010B\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\bC\u0010D¨\u0006H²\u0006\u000e\u0010F\u001a\u00020E8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010G\u001a\u00020E8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010F\u001a\u00020E8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010G\u001a\u00020E8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxy1/f0;", "data", "Lly1/m0;", "linkClickListener", "Lly1/f0;", "externalAnalyticsData", "", "isTravelGuideScreen", "Lly1/p0;", "handler", "Lkotlin/Function0;", "", "refresh", "Lkotlin/Function1;", "Lly1/l0;", "Lkotlin/ParameterName;", "name", "onLoginResult", "onLoginFlow", "A", "(Landroidx/compose/ui/Modifier;Lxy1/f0;Lly1/m0;Lly1/f0;ZLly1/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "j0", "(Landroidx/compose/ui/Modifier;Lxy1/f0;Lly1/f0;Lly1/m0;ZLly1/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "v0", "(ZLandroidx/compose/runtime/a;I)Z", "u0", "(Landroidx/compose/runtime/a;I)Z", "t0", "x0", "w0", "y0", "", "title", "d0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "", "Lwm/i$h;", "cards", "Lly1/z0;", "wishlistViewModel", "Ln0/d3;", "", "savedDestinations", "b0", "(Ljava/util/List;Lly1/m0;Lly1/f0;Lly1/z0;Ln0/d3;Lly1/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "card", "", "itemIdex", "I", "(Lwm/i$h;Landroidx/compose/ui/Modifier;Lly1/m0;Lly1/f0;Lly1/z0;Ln0/d3;Lly1/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/a;II)V", "Lxy1/i1;", "wishlistToggleData", "S", "(Lwm/i$h;Lxy1/i1;Lly1/f0;Lly1/z0;Ln0/d3;Lly1/p0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "superTitle", "Ldn/n2$e;", "badge", "f0", "(Ljava/lang/String;Ljava/lang/String;Ldn/n2$e;Landroidx/compose/runtime/a;I)V", "Ldn/j3;", "cardMedia", "Y", "(Ldn/j3;Landroidx/compose/runtime/a;I)V", "Lwm/i$d;", "bottomLink", "E", "(Landroidx/compose/ui/Modifier;Lwm/i$d;Lly1/m0;Landroidx/compose/runtime/a;II)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xy1.e0 */
/* loaded from: classes18.dex */
public final class C84359e0 {

    /* compiled from: DestinationTravelGuideRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.e0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationTravelGuideRecommendationQuery.Card f347579d;

        /* renamed from: e */
        public final /* synthetic */ WishlistButton f347580e;

        /* renamed from: f */
        public final /* synthetic */ ExternalDestinationAnalyticsData f347581f;

        /* renamed from: g */
        public final /* synthetic */ C45670z0 f347582g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f347583h;

        /* renamed from: i */
        public final /* synthetic */ TravelGuideRecommendationHandler f347584i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f347585j;

        /* renamed from: k */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f347586k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DestinationTravelGuideRecommendationQuery.Card card, WishlistButton wishlistButton, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C45670z0 c45670z0, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0<Unit> function0, Function1<? super LoginResultHandler, Unit> function1) {
            this.f347579d = card;
            this.f347580e = wishlistButton;
            this.f347581f = externalDestinationAnalyticsData;
            this.f347582g = c45670z0;
            this.f347583h = interfaceC53426d3;
            this.f347584i = travelGuideRecommendationHandler;
            this.f347585j = function0;
            this.f347586k = function1;
        }

        /* renamed from: a */
        public final void m265504a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2121330945, i14, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCard.<anonymous> (DestinationTravelGuideRecommendationContainer.kt:333)");
            }
            C84359e0.m265445S(this.f347579d, this.f347580e, this.f347581f, this.f347582g, this.f347583h, this.f347584i, this.f347585j, this.f347586k, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m265504a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationTravelGuideRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.e0$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationTravelGuideRecommendationQuery.Card> f347587d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f347588e;

        /* renamed from: f */
        public final /* synthetic */ ExternalDestinationAnalyticsData f347589f;

        /* renamed from: g */
        public final /* synthetic */ C45670z0 f347590g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f347591h;

        /* renamed from: i */
        public final /* synthetic */ TravelGuideRecommendationHandler f347592i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f347593j;

        /* renamed from: k */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f347594k;

        /* renamed from: l */
        public final /* synthetic */ Ref.FloatRef f347595l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<DestinationTravelGuideRecommendationQuery.Card> list, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C45670z0 c45670z0, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0<Unit> function0, Function1<? super LoginResultHandler, Unit> function1, Ref.FloatRef floatRef) {
            this.f347587d = list;
            this.f347588e = interfaceC45644m0;
            this.f347589f = externalDestinationAnalyticsData;
            this.f347590g = c45670z0;
            this.f347591h = interfaceC53426d3;
            this.f347592i = travelGuideRecommendationHandler;
            this.f347593j = function0;
            this.f347594k = function1;
            this.f347595l = floatRef;
        }

        /* renamed from: a */
        public final void m265505a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-289797404, i16, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCarousel.<anonymous> (DestinationTravelGuideRecommendationContainer.kt:290)");
            }
            C84359e0.m265435I(this.f347587d.get(i14), null, this.f347588e, this.f347589f, this.f347590g, this.f347591h, this.f347592i, this.f347593j, this.f347594k, this.f347595l.f160325d, interfaceC3048a, 0, 2);
            this.f347595l.f160325d += 1.0f;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m265505a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265427A(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final xy1.DestinationTravelGuideRecommendationData r18, @org.jetbrains.annotations.NotNull final ly1.InterfaceC45644m0 r19, final ly1.ExternalDestinationAnalyticsData r20, final boolean r21, ly1.TravelGuideRecommendationHandler r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xy1.C84359e0.m265427A(androidx.compose.ui.Modifier, xy1.f0, ly1.m0, ly1.f0, boolean, ly1.p0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m265428B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m265429C(LoginResultHandler it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m265430D(Modifier modifier, DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m265427A(modifier, destinationTravelGuideRecommendationData, interfaceC45644m0, externalDestinationAnalyticsData, z14, travelGuideRecommendationHandler, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m265431E(Modifier modifier, final DestinationTravelGuideRecommendationQuery.BottomLink bottomLink, final InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(737202283);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(bottomLink) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(737202283, i16, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideGalleryBottomLink (DestinationTravelGuideRecommendationContainer.kt:529)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC72106j.d dVar = new AbstractC72106j.d(C45622e0.m143734n1(bottomLink), EnumC72105i.f289076g, false, true, C45622e0.m143688X0(bottomLink, interfaceC3048aMo12172C, (i16 >> 3) & 14), C45622e0.m143696b(bottomLink));
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "TravelGuideGalleryBottomLink");
            interfaceC3048aMo12172C.mo12271u(-1987371808);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: xy1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84359e0.m265432F((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z14 = false;
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1987382755);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(bottomLink);
            if ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0))) {
                z14 = true;
            }
            boolean z15 = zMo12203Q | z14;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xy1.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84359e0.m265433G(tracking, bottomLink, interfaceC45644m0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM241498f, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84359e0.m265434H(modifier3, bottomLink, interfaceC45644m0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m265432F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m265433G(InterfaceC74590v interfaceC74590v, DestinationTravelGuideRecommendationQuery.BottomLink bottomLink, InterfaceC45644m0 interfaceC45644m0) {
        C45622e0.m143643B1(interfaceC74590v, C45622e0.m143705e(bottomLink));
        interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(C45622e0.m143731m1(bottomLink)), C45622e0.m143646C1(bottomLink));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m265434H(Modifier modifier, DestinationTravelGuideRecommendationQuery.BottomLink bottomLink, InterfaceC45644m0 interfaceC45644m0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265431E(modifier, bottomLink, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0109  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265435I(final p709wm.DestinationTravelGuideRecommendationQuery.Card r34, androidx.compose.p019ui.Modifier r35, ly1.InterfaceC45644m0 r36, ly1.ExternalDestinationAnalyticsData r37, final ly1.C45670z0 r38, final kotlin.InterfaceC53426d3<? extends java.util.Map<java.lang.String, java.lang.Boolean>> r39, final ly1.TravelGuideRecommendationHandler r40, final kotlin.jvm.functions.Function0<kotlin.Unit> r41, final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r42, final float r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xy1.C84359e0.m265435I(wm.i$h, androidx.compose.ui.Modifier, ly1.m0, ly1.f0, ly1.z0, n0.d3, ly1.p0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final int m265436J(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: K */
    public static final void m265437K(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: L */
    public static final int m265438L(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: M */
    public static final void m265439M(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: N */
    public static final Unit m265440N(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m265439M(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m265437K(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m265441O(float f14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, f14);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m265442P(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, WishlistButton wishlistButton) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a = C45638j1.m143805a(wishlistButton != null ? wishlistButton.getAnalytics() : null);
        if (destinationRecommendationAnalyticsM143805a != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143805a, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m265443Q(DestinationUILinkAction destinationUILinkAction, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0) {
        C45622e0.m143640A1(interfaceC74590v, destinationUILinkAction.getAnalytics().getDestinationRecommendationAnalytics(), externalDestinationAnalyticsData);
        interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(destinationUILinkAction.getTarget()), destinationUILinkAction.getResource().getValue());
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m265444R(DestinationTravelGuideRecommendationQuery.Card card, Modifier modifier, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C45670z0 c45670z0, InterfaceC53426d3 interfaceC53426d3, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0 function0, Function1 function1, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265435I(card, modifier, interfaceC45644m0, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m265445S(final DestinationTravelGuideRecommendationQuery.Card card, final WishlistButton wishlistButton, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, final C45670z0 c45670z0, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final TravelGuideRecommendationHandler travelGuideRecommendationHandler, final Function0<Unit> function0, final Function1<? super LoginResultHandler, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        DestinationRecommendationHeading destinationRecommendationHeading;
        Modifier.Companion companion;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(194605412);
        int iMo12223a = interfaceC3048aMo12172C.mo12223a();
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(wishlistButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45670z0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(travelGuideRecommendationHandler) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 8388608 : 4194304;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(194605412, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCardContainer (DestinationTravelGuideRecommendationContainer.kt:390)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(2045744686);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: xy1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84359e0.m265446T((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion4.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(450282013);
            DestinationRecommendationCard.Heading heading = card.getDestinationRecommendationCard().getHeading();
            if (heading == null || (destinationRecommendationHeading = heading.getDestinationRecommendationHeading()) == null) {
                interfaceC3048aMo12172C.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.m
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C84359e0.m265447U(card, wishlistButton, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String superTitle = destinationRecommendationHeading.getSuperTitle();
            if (superTitle == null) {
                superTitle = "";
            }
            DestinationRecommendationCard.Badge badgeM265573c = C84365g0.m265573c(card);
            String title = destinationRecommendationHeading.getTitle();
            String subTitle = destinationRecommendationHeading.getSubTitle();
            String str = subTitle == null ? "" : subTitle;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            String str2 = str;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion4.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            m265464f0(superTitle, title, badgeM265573c, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1655863604);
            if (wishlistButton == null) {
                i17 = i18;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                companion = companion2;
            } else {
                C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 11, null);
                companion = companion2;
                interfaceC3048aMo12172C.mo12271u(-630607929);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion3.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: xy1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C84359e0.m265448V((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f2 = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O2, 1, null);
                interfaceC3048aMo12172C.mo12271u(-630599075);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c45670z0) | interfaceC3048aMo12172C.mo12203Q(wishlistButton) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(contextInputM209675E) | ((3670016 & i15) == 1048576) | ((458752 & i15) == 131072) | ((29360128 & i15) == 8388608);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                    i16 = i15;
                    i17 = i18;
                    Function0 function02 = new Function0() { // from class: xy1.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84359e0.m265449W(c45670z0, wishlistButton, tracking, externalDestinationAnalyticsData, contextInputM209675E, function0, travelGuideRecommendationHandler, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function02);
                    objMo12199O3 = function02;
                } else {
                    i16 = i15;
                    i17 = i18;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C45635i1.m143789q(modifierM241498f2, wishlistButton, interfaceC53426d3, (Function0) objMo12199O3, interfaceC3048a2, (i16 >> 6) & 896, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a2, i17)), interfaceC3048a2, 0);
            C18465v0.m46468a(str2, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48120B5(interfaceC3048a2, i17), 0.0f, c18518c.m48120B5(interfaceC3048a2, i17), 0.0f, 10, null), "TravelGuideRecommendationCardHeadingSubTitle"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a2, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a2, i17)), interfaceC3048a2, 0);
            m265451Y(card.getDestinationRecommendationCard().getMedia().getDestinationRecommendationCardMedia(), interfaceC3048a2, 0);
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xy1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84359e0.m265450X(card, wishlistButton, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m265446T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m265447U(DestinationTravelGuideRecommendationQuery.Card card, WishlistButton wishlistButton, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C45670z0 c45670z0, InterfaceC53426d3 interfaceC53426d3, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m265445S(card, wishlistButton, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m265448V(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m265449W(C45670z0 c45670z0, WishlistButton wishlistButton, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, ContextInput contextInput, Function0 function0, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function1 function1) {
        c45670z0.m143906R3(wishlistButton, interfaceC74590v, externalDestinationAnalyticsData, contextInput, function0, travelGuideRecommendationHandler, function1);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m265450X(DestinationTravelGuideRecommendationQuery.Card card, WishlistButton wishlistButton, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C45670z0 c45670z0, InterfaceC53426d3 interfaceC53426d3, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m265445S(card, wishlistButton, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m265451Y(final DestinationRecommendationCardMedia destinationRecommendationCardMedia, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        DestinationRecommendationCardImage.Image image;
        List<DestinationRecommendationCardMedia.Image> listM66078a;
        DestinationRecommendationCardMedia.Image image2;
        DestinationRecommendationCardImage destinationRecommendationCardImage;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-228481896);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationRecommendationCardMedia) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-228481896, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCardImage (DestinationTravelGuideRecommendationContainer.kt:507)");
            }
            DestinationRecommendationCardImage destinationRecommendationCardImage2 = destinationRecommendationCardMedia.getDestinationRecommendationCardImage();
            if (destinationRecommendationCardImage2 == null || (image = destinationRecommendationCardImage2.getImage()) == null) {
                DestinationRecommendationCardMedia.OnDestinationRecommendationCardImages onDestinationRecommendationCardImages = destinationRecommendationCardMedia.getOnDestinationRecommendationCardImages();
                image = (onDestinationRecommendationCardImages == null || (listM66078a = onDestinationRecommendationCardImages.m66078a()) == null || (image2 = (DestinationRecommendationCardMedia.Image) CollectionsKt.firstOrNull(listM66078a)) == null || (destinationRecommendationCardImage = image2.getDestinationRecommendationCardImage()) == null) ? null : destinationRecommendationCardImage.getImage();
                if (image == null) {
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.r
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C84359e0.m265452Z(destinationRecommendationCardMedia, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(image.getUrl(), false, null, false, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "TravelGuideRecommendationCardImage"), image.getDescription(), new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247569f, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 14377008, 0, 7936);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: xy1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84359e0.m265454a0(destinationRecommendationCardMedia, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m265452Z(DestinationRecommendationCardMedia destinationRecommendationCardMedia, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265451Y(destinationRecommendationCardMedia, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m265454a0(DestinationRecommendationCardMedia destinationRecommendationCardMedia, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265451Y(destinationRecommendationCardMedia, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final void m265456b0(final List<DestinationTravelGuideRecommendationQuery.Card> list, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, final C45670z0 c45670z0, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final TravelGuideRecommendationHandler travelGuideRecommendationHandler, final Function0<Unit> function0, final Function1<? super LoginResultHandler, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        List<DestinationTravelGuideRecommendationQuery.Card> list2;
        int i15;
        ExternalDestinationAnalyticsData externalDestinationAnalyticsData2;
        C45670z0 c45670z02;
        InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d32;
        Function0<Unit> function02;
        Function1<? super LoginResultHandler, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(774046363);
        if ((i14 & 6) == 0) {
            list2 = list;
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData2) ? 256 : 128;
        } else {
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
        }
        if ((i14 & 3072) == 0) {
            c45670z02 = c45670z0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45670z02) ? 2048 : 1024;
        } else {
            c45670z02 = c45670z0;
        }
        if ((i14 & 24576) == 0) {
            interfaceC53426d32 = interfaceC53426d3;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d32) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC53426d32 = interfaceC53426d3;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(travelGuideRecommendationHandler) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function02 = function0;
        }
        if ((12582912 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(774046363, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCarousel (DestinationTravelGuideRecommendationContainer.kt:278)");
            }
            Ref.FloatRef floatRef = new Ref.FloatRef();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(list2.size(), C3519q2.m15206a(Modifier.INSTANCE, "TravelGuideRecommendationCarousel"), null, null, new CarouselFreeScrollVisibleItemStyle(1, 2, 4), null, null, null, false, false, null, null, null, null, C76975c.m241308e(-289797404, true, new b(list2, interfaceC45644m0, externalDestinationAnalyticsData2, c45670z02, interfaceC53426d32, travelGuideRecommendationHandler, function02, function12, floatRef), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | 48, 24576, 16364);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84359e0.m265458c0(list, interfaceC45644m0, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c0 */
    public static final Unit m265458c0(List list, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, C45670z0 c45670z0, InterfaceC53426d3 interfaceC53426d3, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265456b0(list, interfaceC45644m0, externalDestinationAnalyticsData, c45670z0, interfaceC53426d3, travelGuideRecommendationHandler, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m265460d0(final Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-287777676);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-287777676, i16, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationHeading (DestinationTravelGuideRecommendationContainer.kt:258)");
            }
            C18400a1.m45686b(str, AbstractC52077e.g.f208213b, C3519q2.m15206a(modifier, "TravelGuideRecommendationHeadingTitle"), null, true, null, null, 0, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 24576 | (AbstractC52077e.g.f208222k << 3), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84359e0.m265462e0(modifier, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m265462e0(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m265460d0(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m265464f0(final String str, final String str2, final DestinationRecommendationCard.Badge badge, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str3;
        final String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1463271604);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(badge) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            str4 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1463271604, i16, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationHeadingSection (DestinationTravelGuideRecommendationContainer.kt:462)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC52077e.j jVar = AbstractC52077e.j.f208243b;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 10, null);
            interfaceC3048aMo12172C.mo12271u(357313383);
            int i18 = i16 & 14;
            boolean z14 = (i18 == 4) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xy1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84359e0.m265466g0(str, str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
            EnumC39133a enumC39133a = EnumC39133a.f151749g;
            C18400a1.m45686b(str, jVar, modifierM241495c, null, true, enumC39133a, null, 0, interfaceC3048aMo12172C, i18 | 221184 | (AbstractC52077e.j.f208252k << 3), 200);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC52077e.g gVar = AbstractC52077e.g.f208213b;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 10, null);
            interfaceC3048aMo12172C.mo12271u(-1812342452);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: xy1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84359e0.m265468h0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            str3 = str;
            str4 = str2;
            C18400a1.m45686b(str4, gVar, C77028m.m241495c(modifierM7352o2, (Function1) objMo12199O2), null, true, enumC39133a, null, 0, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 221184 | (AbstractC52077e.g.f208222k << 3), 200);
            interfaceC3048aMo12172C.mo12271u(-1812335015);
            if (badge != null) {
                C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316550k, EnumC77608b.f316457k), null, badge.getText(), null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 26);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84359e0.m265470i0(str3, str4, badge, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m265466g0(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + ", " + str2);
        C77035t.m241667v(clearAndSetSemantics);
        C77035t.m241666u0(clearAndSetSemantics, "TravelGuideRecommendationCardHeadingSuperTitle");
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m265468h0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "TravelGuideRecommendationCardHeadingTitle");
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m265470i0(String str, String str2, DestinationRecommendationCard.Badge badge, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m265464f0(str, str2, badge, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265472j0(androidx.compose.p019ui.Modifier r29, final xy1.DestinationTravelGuideRecommendationData r30, final ly1.ExternalDestinationAnalyticsData r31, final ly1.InterfaceC45644m0 r32, boolean r33, final ly1.TravelGuideRecommendationHandler r34, final kotlin.jvm.functions.Function0<kotlin.Unit> r35, final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xy1.C84359e0.m265472j0(androidx.compose.ui.Modifier, xy1.f0, ly1.f0, ly1.m0, boolean, ly1.p0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k0 */
    public static final void m265474k0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: l0 */
    public static final Unit m265476l0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m265474k0(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m265484p0(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m265478m0(DestinationRecommendationAnalytics destinationRecommendationAnalytics, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m265480n0(Modifier modifier, DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0, boolean z14, TravelGuideRecommendationHandler travelGuideRecommendationHandler, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m265472j0(modifier, destinationTravelGuideRecommendationData, externalDestinationAnalyticsData, interfaceC45644m0, z14, travelGuideRecommendationHandler, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final int m265482o0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: p0 */
    public static final void m265484p0(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: q0 */
    public static final int m265486q0(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: t0 */
    public static final boolean m265492t0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1031031326);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1031031326, i14, -1, "com.eg.shareduicomponents.destination.recommendation.destinationGuidesFiltersIsVariant (DestinationTravelGuideRecommendationContainer.kt:230)");
        }
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        String id4 = EnumC78671a.f322579v0.getId();
        int i15 = AbstractC74583o.$stable;
        boolean z14 = abstractC74583o.resolveExperimentAndLogCompose(id4, interfaceC3048a, i15 << 3).isVariant1() || abstractC74583o.resolveExperimentAndLogCompose(EnumC78671a.f322584w0.getId(), interfaceC3048a, i15 << 3).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: u0 */
    public static final boolean m265494u0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(182812875);
        if (C3049b.m12463J()) {
            C3049b.m12472S(182812875, i14, -1, "com.eg.shareduicomponents.destination.recommendation.destinationGuidesIsVariant (DestinationTravelGuideRecommendationContainer.kt:222)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLogCompose(EnumC78671a.f322574u0.getId(), interfaceC3048a, AbstractC74583o.$stable << 3).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* renamed from: v0 */
    public static final boolean m265496v0(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1813705972);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1813705972, i14, -1, "com.eg.shareduicomponents.destination.recommendation.shouldShowBottomLink (DestinationTravelGuideRecommendationContainer.kt:216)");
        }
        interfaceC3048a.mo12271u(2130901788);
        interfaceC3048a.mo12271u(2130901742);
        boolean z15 = false;
        boolean z16 = m265500x0(interfaceC3048a, 0) || m265498w0(interfaceC3048a, 0);
        interfaceC3048a.mo12262r();
        boolean z17 = z16 || m265502y0(interfaceC3048a, 0);
        interfaceC3048a.mo12262r();
        if (z17 && z14) {
            z15 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z15;
    }

    /* renamed from: w0 */
    public static final boolean m265498w0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1406853838);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1406853838, i14, -1, "com.eg.shareduicomponents.destination.recommendation.shouldShowHcomTravelGuideGallery (DestinationTravelGuideRecommendationContainer.kt:246)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322441Q.getId()).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* renamed from: x0 */
    public static final boolean m265500x0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-82376491);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-82376491, i14, -1, "com.eg.shareduicomponents.destination.recommendation.shouldShowTravelGuideGallery (DestinationTravelGuideRecommendationContainer.kt:240)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322557q.getId()).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }

    /* renamed from: y0 */
    public static final boolean m265502y0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1560393026);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1560393026, i14, -1, "com.eg.shareduicomponents.destination.recommendation.shouldShowVrboTravelGuideGallery (DestinationTravelGuideRecommendationContainer.kt:252)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322599z0.getId()).isVariant1();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zIsVariant1;
    }
}
