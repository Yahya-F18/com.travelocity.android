package xy1;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3089q;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ly1.C45622e0;
import ly1.C45645n;
import ly1.EnumC45615c;
import ly1.ExternalDestinationAnalyticsData;
import ly1.FontSizeRange;
import ly1.InterfaceC45644m0;
import ma3.C46540c;
import ma3.EnumC46542e;
import md0.uq4;
import md3.AbstractC52073a;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCardImage;
import p183dn.DestinationRecommendationCardMedia;
import p183dn.DestinationUILinkAction;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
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
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;
import vq1.C78233p;
import vq1.ComposableSize;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u0015\u001a9\u0010\"\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\"\u0010#\u001aC\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-\u001a+\u0010.\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b.\u0010/\u001a\u0017\u00101\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102¨\u00065²\u0006\u000e\u00103\u001a\u00020%8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020%8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxy1/f0;", "data", "Lly1/m0;", "clickListener", "Lly1/f0;", "externalAnalytics", "", "S", "(Landroidx/compose/ui/Modifier;Lxy1/f0;Lly1/m0;Lly1/f0;Landroidx/compose/runtime/a;II)V", "t", "(Lxy1/f0;Lly1/m0;Lly1/f0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "backgroundImageUrl", "", "localDensity", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;FLandroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "B", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "heading", "Lxy1/d;", "button", "linkClickListener", "N", "(Ljava/lang/String;Lxy1/d;Lly1/m0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "title", "P", "", "Lwm/i$h;", "cards", "externalAnalyticsData", "L", "(Ljava/util/List;Lly1/m0;Lly1/f0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "card", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "totalItems", "E", "(Lwm/i$h;IILly1/m0;Lly1/f0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ldn/j3;", "cardMedia", "J", "(Ldn/j3;Landroidx/compose/runtime/a;I)V", "y", "(Lxy1/d;Landroidx/compose/ui/Modifier;Lly1/m0;Landroidx/compose/runtime/a;I)V", "url", "a0", "(Ljava/lang/String;)Ljava/lang/String;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xy1.f1 */
/* loaded from: classes18.dex */
public final class C84363f1 {

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.f1$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DestinationTravelGuideRecommendationQuery.Card> f347609d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC45644m0 f347610e;

        /* renamed from: f */
        public final /* synthetic */ ExternalDestinationAnalyticsData f347611f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f347612g;

        public a(List<DestinationTravelGuideRecommendationQuery.Card> list, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Modifier modifier) {
            this.f347609d = list;
            this.f347610e = interfaceC45644m0;
            this.f347611f = externalDestinationAnalyticsData;
            this.f347612g = modifier;
        }

        /* renamed from: a */
        public final void m265566a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-163283855, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCarouselNew.<anonymous> (DestinationTravelGuideRecommendationNewEntrypoint.kt:306)");
            }
            C84363f1.m265517E(this.f347609d.get(i14), i14, this.f347609d.size(), this.f347610e, this.f347611f, this.f347612g, interfaceC3048a, i15 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m265566a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.f1$b */
    public static final class b implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f347613d;

        public b(float f14) {
            this.f347613d = f14;
        }

        /* renamed from: a */
        public final void m265567a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), this.f347613d, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m265567a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.f1$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f347614d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f347615e;

        public c(C3662g c3662g, C3662g c3662g2) {
            this.f347614d = c3662g;
            this.f347615e = c3662g2;
        }

        /* renamed from: a */
        public final void m265568a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f347614d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f347615e.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m265568a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.f1$d */
    public static final class d implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f347616d;

        /* renamed from: e */
        public final /* synthetic */ boolean f347617e;

        /* renamed from: f */
        public final /* synthetic */ float f347618f;

        public d(C3662g c3662g, boolean z14, float f14) {
            this.f347616d = c3662g;
            this.f347617e = z14;
            this.f347618f = f14;
        }

        /* renamed from: a */
        public final void m265569a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f347616d.getBottom(), 0.0f, 0.0f, 6, null);
            if (this.f347617e) {
                return;
            }
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), this.f347618f, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m265569a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationTravelGuideRecommendationNewEntrypoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.f1$e */
    public static final class e implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f347619d;

        /* renamed from: e */
        public final /* synthetic */ float f347620e;

        public e(C3662g c3662g, float f14) {
            this.f347619d = c3662g;
            this.f347620e = f14;
        }

        /* renamed from: a */
        public final void m265570a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f347619d.getBottom(), this.f347620e, 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), this.f347620e, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m265570a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy1.f1$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f347621d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3673l0 c3673l0) {
            super(1);
            this.f347621d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f347621d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xy1.f1$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f347622d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f347623e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f347624f;

        /* renamed from: g */
        public final /* synthetic */ DestinationTravelGuideRecommendationData f347625g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC45644m0 f347626h;

        /* renamed from: i */
        public final /* synthetic */ ExternalDestinationAnalyticsData f347627i;

        /* renamed from: j */
        public final /* synthetic */ boolean f347628j;

        /* renamed from: k */
        public final /* synthetic */ float f347629k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, boolean z14, float f14) {
            super(2);
            this.f347623e = constraintLayoutScope;
            this.f347624f = function0;
            this.f347625g = destinationTravelGuideRecommendationData;
            this.f347626h = interfaceC45644m0;
            this.f347627i = externalDestinationAnalyticsData;
            this.f347628j = z14;
            this.f347629k = f14;
            this.f347622d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f347623e.getHelpersHashCode();
            this.f347623e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f347623e;
            interfaceC3048a.mo12271u(-477414157);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            C3662g c3662gM15586d = c3648aM15582q.m15586d();
            String badge = this.f347625g.getBadge();
            interfaceC3048a.mo12271u(815884203);
            if (badge != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-263616576);
                boolean zMo12277w = interfaceC3048a.mo12277w(this.f347629k);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(this.f347629k);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C84363f1.m265514B(badge, constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion2, 0.0f, 1, null), null, false, 3, null);
            interfaceC3048a.mo12271u(815897859);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(c3662gM15583a, c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM7561E, c3662gM15584b, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12805h(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (this.f347628j) {
                interfaceC3048a.mo12271u(418340856);
                C84363f1.m265528P(this.f347625g.getHeading(), C1998d1.m7348k(companion2, this.f347629k), interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(418541922);
                C84363f1.m265526N(this.f347625g.getHeading(), this.f347625g.getButton(), this.f347626h, null, interfaceC3048a, 0, 8);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData = this.f347625g;
            InterfaceC45644m0 interfaceC45644m0 = this.f347626h;
            ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f347627i;
            interfaceC3048a.mo12271u(815924458);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12274v(this.f347628j) | interfaceC3048a.mo12277w(this.f347629k);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new d(c3662gM15584b, this.f347628j, this.f347629k);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C84363f1.m265559t(destinationTravelGuideRecommendationData, interfaceC45644m0, externalDestinationAnalyticsData, constraintLayoutScope.m15580o(companion2, c3662gM15585c, (Function1) objMo12199O3), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(815931834);
            if (this.f347628j) {
                DestinationTravelGuideRecommendationButton button = this.f347625g.getButton();
                Modifier modifierM7352o = C1998d1.m7352o(companion2, this.f347629k, 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12271u(815938587);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12277w(this.f347629k);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new e(c3662gM15585c, this.f347629k);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C84363f1.m265564y(button, constraintLayoutScope.m15580o(modifierM7352o, c3662gM15586d, (Function1) objMo12199O4), this.f347626h, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (this.f347623e.getHelpersHashCode() != helpersHashCode) {
                this.f347624f.invoke();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m265513A(DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton, Modifier modifier, InterfaceC45644m0 interfaceC45644m0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265564y(destinationTravelGuideRecommendationButton, modifier, interfaceC45644m0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265514B(@org.jetbrains.annotations.NotNull final java.lang.String r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xy1.C84363f1.m265514B(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m265515C(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " ");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m265516D(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265514B(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m265517E(@NotNull final DestinationTravelGuideRecommendationQuery.Card card, final int i14, final int i15, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(942352779);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i16;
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
            i17 |= (i16 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 2048 : 1024;
        }
        if ((i16 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        int i18 = i17;
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(942352779, i18, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCardContainerNew (DestinationTravelGuideRecommendationNewEntrypoint.kt:326)");
            }
            final String strM265577g = C84365g0.m265577g(card);
            final DestinationUILinkAction destinationUILinkActionM265571a = C84365g0.m265571a(card);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationRecommendationAnalytics destinationRecommendationAnalyticsM265575e = C84365g0.m265575e(card);
            final int i19 = i14 + 1;
            InterfaceC3070c interfaceC3070cM12801d = InterfaceC3070c.INSTANCE.m12801d();
            Modifier modifierM7574i = C2043r1.m7574i(modifier, C45645n.m143818F(interfaceC3048aMo12172C, 0));
            String referrerId = destinationRecommendationAnalyticsM265575e.getReferrerId();
            interfaceC3048aMo12172C.mo12271u(400380339);
            int i24 = i18 & 57344;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(destinationRecommendationAnalyticsM265575e) | (i24 == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xy1.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84363f1.m265518F(tracking, destinationRecommendationAnalyticsM265575e, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM7574i, referrerId, false, false, (Function0) objMo12199O, 6, null);
            interfaceC3048aMo12172C.mo12271u(400384350);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(card) | (i24 == 16384) | ((i18 & 7168) == 2048 || ((i18 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0))) | interfaceC3048aMo12172C.mo12203Q(destinationUILinkActionM265571a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: xy1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84363f1.m265519G(tracking, card, externalDestinationAnalyticsData, interfaceC45644m0, destinationUILinkActionM265571a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O2 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM245677h, false, null, null, (Function0) objMo12199O2, 7, null);
            interfaceC3048aMo12172C.mo12271u(400395853);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM265577g) | interfaceC3048aMo12172C.mo12283y(i19) | ((i18 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: xy1.t0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84363f1.m265520H(strM265577g, i19, i15, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM8471d, (Function1) objMo12199O3);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12801d, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            m265522J(C84365g0.m265576f(card), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(884661639);
            if (strM265577g == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C45645n.m143840q(C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i25), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i25), c18518c.m48120B5(interfaceC3048aMo12172C, i25), 2, null), strM265577g, new FontSizeRange(C42759h.m134762p(10), C42759h.m134762p(14), null), FontWeight.INSTANCE.m31075a(), C33519j.INSTANCE.m99530f(), C33529t.INSTANCE.m99603a(), interfaceC3048a2, 199680);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265521I(card, i14, i15, interfaceC45644m0, externalDestinationAnalyticsData, modifier, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m265518F(InterfaceC74590v interfaceC74590v, DestinationRecommendationAnalytics destinationRecommendationAnalytics, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m265519G(InterfaceC74590v interfaceC74590v, DestinationTravelGuideRecommendationQuery.Card card, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC45644m0 interfaceC45644m0, DestinationUILinkAction destinationUILinkAction) {
        C45622e0.m143640A1(interfaceC74590v, C84365g0.m265572b(card), externalDestinationAnalyticsData);
        if (interfaceC45644m0 != null) {
            interfaceC45644m0.onLinkClicked(EnumC45615c.INSTANCE.m143614a(destinationUILinkAction.getTarget()), m265540a0(destinationUILinkAction.getResource().getValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m265520H(String str, int i14, int i15, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " Item " + i14 + " of " + i15);
        C77035t.m241666u0(clearAndSetSemantics, "TravelGuideRecommendationCardImageNE");
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m265521I(DestinationTravelGuideRecommendationQuery.Card card, int i14, int i15, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Modifier modifier, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m265517E(card, i14, i15, interfaceC45644m0, externalDestinationAnalyticsData, modifier, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m265522J(@NotNull final DestinationRecommendationCardMedia cardMedia, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(cardMedia, "cardMedia");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(122642500);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cardMedia) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(122642500, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCardImageNE (DestinationTravelGuideRecommendationNewEntrypoint.kt:373)");
            }
            DestinationRecommendationCardImage.Image imageM265574d = C84365g0.m265574d(cardMedia);
            if (imageM265574d == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(imageM265574d.getUrl(), false, null, false, 14, null), null, imageM265574d.getDescription(), new AbstractC62205g.FillMaxWidth(0.0f, 1, null), null, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), EnumC62201c.f247587e, 0, false, null, null, null, C84349b.f347546a.m265417b(), interfaceC3048a2, 14352384, 384, 3858);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265523K(cardMedia, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m265523K(DestinationRecommendationCardMedia destinationRecommendationCardMedia, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265522J(destinationRecommendationCardMedia, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m265524L(@NotNull final List<DestinationTravelGuideRecommendationQuery.Card> cards, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-172592422);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(cards) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-172592422, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationCarouselNew (DestinationTravelGuideRecommendationNewEntrypoint.kt:296)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(cards.size(), C3519q2.m15206a(C2043r1.m7574i(modifier, C45645n.m143818F(interfaceC3048aMo12172C, 0)), "TravelGuideRecommendationCarousel"), null, null, C45645n.m143816D(), C45645n.m143820H(interfaceC3048aMo12172C, 0), C45645n.m143815C(interfaceC3048aMo12172C, 0), null, false, false, null, null, null, null, C76975c.m241308e(-163283855, true, new a(cards, interfaceC45644m0, externalDestinationAnalyticsData, modifier), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (CarouselFreeScrollPeekStyle.f216064d << 15) | (AbstractC53901a.a.f216054e << 18), 24576, 16268);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265525M(cards, interfaceC45644m0, externalDestinationAnalyticsData, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m265525M(List list, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265524L(list, interfaceC45644m0, externalDestinationAnalyticsData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265526N(@org.jetbrains.annotations.NotNull final java.lang.String r20, final xy1.DestinationTravelGuideRecommendationButton r21, final ly1.InterfaceC45644m0 r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xy1.C84363f1.m265526N(java.lang.String, xy1.d, ly1.m0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m265527O(String str, DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton, InterfaceC45644m0 interfaceC45644m0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265526N(str, destinationTravelGuideRecommendationButton, interfaceC45644m0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m265528P(@NotNull final String title, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(59146737);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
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
            str = title;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(59146737, i16, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationHeadingTitle (DestinationTravelGuideRecommendationNewEntrypoint.kt:279)");
            }
            AbstractC52073a abstractC52073aM143822J = C45645n.m143822J(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1280399192);
            int i18 = i16 & 14;
            boolean z14 = i18 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xy1.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84363f1.m265529Q(title, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            str = title;
            C18465v0.m46468a(str, abstractC52073aM143822J, C77028m.m241495c(modifier, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, i18 | (AbstractC52073a.f208120e << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265530R(str, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m265529Q(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, " " + str);
        C77035t.m241667v(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m265530R(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265528P(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m265531S(Modifier modifier, @NotNull final DestinationTravelGuideRecommendationData data, final InterfaceC45644m0 interfaceC45644m0, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String referrerId;
        Object obj;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1105647282);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1105647282, i16, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideRecommendationNewEntrypointContainer (DestinationTravelGuideRecommendationNewEntrypoint.kt:85)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final DestinationRecommendationAnalytics impressionAnalytics = data.getImpressionAnalytics();
            interfaceC3048aMo12172C.mo12271u(-1837192569);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1837191001);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7561E = C2043r1.m7561E(C2042r0.m7555a(modifier4, EnumC2048t0.Min), null, false, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(modifierM7561E, C2329e.m8720d(c18518c.m48385j1(interfaceC3048aMo12172C, i18))), "TravelGuideRecommendationContainerNewEntrypoint");
            interfaceC3048aMo12172C.mo12271u(-1837180679);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: xy1.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C84363f1.m265538Z(interfaceC53449i12, interfaceC53449i1, (InterfaceC3348w) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O3);
            if (impressionAnalytics == null || (referrerId = impressionAnalytics.getReferrerId()) == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(m265536X(interfaceC53449i12), m265532T(interfaceC53449i1));
            interfaceC3048aMo12172C.mo12271u(-1837166735);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(impressionAnalytics) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 7168) == 2048);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: xy1.w0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84363f1.m265533U(impressionAnalytics, tracking, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            float density = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).getDensity();
            int i19 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp;
            float fM48477u5 = c18518c.m48477u5(interfaceC3048aMo12172C, i18) * density;
            boolean z14 = C42759h.m134761m(C20502s.m59796c(i19, null, interfaceC3048aMo12172C, 0, 1), EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()) < 0;
            float fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i18);
            String backgroundImage = data.getBackgroundImage();
            interfaceC3048aMo12172C.mo12271u(990192700);
            if (backgroundImage != null) {
                m265561v(backgroundImage, density, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6776b = C1882e.m6776b(C2043r1.m7571f(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), 0.0f, 1, null), C45645n.m143819G(250.0f, fM48477u5), null, 0.0f, 6, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O5;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O6;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                obj = null;
                objMo12199O7 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            } else {
                obj = null;
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O7, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifier5 = modifier4;
            C3297c0.m13978a(C77028m.m241498f(modifierM6776b, false, new f(c3673l0), 1, obj), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new g(constraintLayoutScope, 0, pairM15574j.m122968b(), data, interfaceC45644m0, externalDestinationAnalyticsData, z14, fM48144E5)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C84363f1.m265535W(modifier3, data, interfaceC45644m0, externalDestinationAnalyticsData, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final int m265532T(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: U */
    public static final Unit m265533U(DestinationRecommendationAnalytics destinationRecommendationAnalytics, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        if (destinationRecommendationAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m265534V(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: W */
    public static final Unit m265535W(Modifier modifier, DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265531S(modifier, destinationTravelGuideRecommendationData, interfaceC45644m0, externalDestinationAnalyticsData, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final int m265536X(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: Y */
    public static final void m265537Y(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: Z */
    public static final Unit m265538Z(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m265537Y(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m265534V(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final String m265540a0(String str) {
        return C41405k.m130407J(str, "native-travel-guide-poc", "destination-category", false, 4, null);
    }

    /* renamed from: t */
    public static final void m265559t(@NotNull final DestinationTravelGuideRecommendationData data, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final ExternalDestinationAnalyticsData externalDestinationAnalyticsData2;
        final InterfaceC45644m0 interfaceC45644m02;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1658808959);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            interfaceC45644m02 = interfaceC45644m0;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1658808959, i16, -1, "com.eg.shareduicomponents.destination.recommendation.CarouselContainer (DestinationTravelGuideRecommendationNewEntrypoint.kt:188)");
            }
            if (data.m265510e().size() == 1) {
                interfaceC3048aMo12172C.mo12271u(-1920158077);
                int i18 = i16 << 6;
                m265517E((DestinationTravelGuideRecommendationQuery.Card) CollectionsKt.m123361v0(data.m265510e()), 1, 1, interfaceC45644m0, externalDestinationAnalyticsData, modifier3, interfaceC3048aMo12172C, (i18 & 7168) | 432 | (57344 & i18) | (i18 & 458752));
                interfaceC45644m02 = interfaceC45644m0;
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                modifier3 = modifier3;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
                interfaceC45644m02 = interfaceC45644m0;
                interfaceC3048aMo12172C.mo12271u(-1919975115);
                m265524L(data.m265510e(), interfaceC45644m02, externalDestinationAnalyticsData2, modifier3, interfaceC3048aMo12172C, i16 & 8176);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265560u(data, interfaceC45644m02, externalDestinationAnalyticsData2, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m265560u(DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData, InterfaceC45644m0 interfaceC45644m0, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m265559t(destinationTravelGuideRecommendationData, interfaceC45644m0, externalDestinationAnalyticsData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m265561v(@NotNull final String backgroundImageUrl, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(backgroundImageUrl, "backgroundImageUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1090686228);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(backgroundImageUrl) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1090686228, i15, -1, "com.eg.shareduicomponents.destination.recommendation.SetBackgroundImage (DestinationTravelGuideRecommendationNewEntrypoint.kt:206)");
            }
            float fM48469t5 = C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b) * f14;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(backgroundImageUrl, false, null, false, 14, null);
            Modifier modifierM12870b = C3089q.m12870b(C2066z0.m7643d(C3519q2.m15206a(Modifier.INSTANCE, "TravelGuideRecommendationBackgroundImageNE"), C42759h.m134762p(0), C42759h.m134762p(-C42759h.m134762p(fM48469t5))), C45645n.m143817E(interfaceC3048aMo12172C, 0), 1.1f);
            interfaceC3048aMo12172C.mo12271u(898547586);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xy1.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C84363f1.m265562w((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241495c(modifierM12870b, (Function1) objMo12199O), null, new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247576m, new EGDSImageRoundCorner(EnumC62203e.f247605f, null, 2, null), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 14376960, 0, 7940);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265563x(backgroundImageUrl, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m265562w(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m265563x(String str, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m265561v(str, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m265564y(final DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton, @NotNull final Modifier modifier, final InterfaceC45644m0 interfaceC45644m0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(991072545);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationTravelGuideRecommendationButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC45644m0) : interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(991072545, i15, -1, "com.eg.shareduicomponents.destination.recommendation.TravelGuideOpenGalleryButton (DestinationTravelGuideRecommendationNewEntrypoint.kt:403)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String primary = destinationTravelGuideRecommendationButton != null ? destinationTravelGuideRecommendationButton.getPrimary() : null;
            if (primary != null) {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, primary, true, false, false, null, 114, null);
                interfaceC3048aMo12172C.mo12271u(1452896070);
                boolean zMo12203Q = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC45644m0))) | interfaceC3048aMo12172C.mo12203Q(destinationTravelGuideRecommendationButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xy1.b1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84363f1.m265565z(destinationTravelGuideRecommendationButton, tracking, interfaceC45644m0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C1998d1.m7352o(C3519q2.m15206a(modifier, "TravelGuideRecommendationButtonNE"), 0.0f, C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, 0, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xy1.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84363f1.m265513A(destinationTravelGuideRecommendationButton, modifier, interfaceC45644m0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m265565z(DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton, InterfaceC74590v interfaceC74590v, InterfaceC45644m0 interfaceC45644m0) {
        ClientSideAnalytics clickAnalytics = destinationTravelGuideRecommendationButton.getClickAnalytics();
        if (clickAnalytics != null) {
            C45622e0.m143643B1(interfaceC74590v, clickAnalytics);
        }
        uq4 target = destinationTravelGuideRecommendationButton.getTarget();
        if (target != null && interfaceC45644m0 != null) {
            EnumC45615c enumC45615cM143614a = EnumC45615c.INSTANCE.m143614a(target);
            String resource = destinationTravelGuideRecommendationButton.getResource();
            if (resource == null) {
                resource = "";
            }
            interfaceC45644m0.onLinkClicked(enumC45615cM143614a, resource);
        }
        return Unit.f159932a;
    }
}
