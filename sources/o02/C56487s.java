package o02;

import a02.C0047d;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.C7323x;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import ge.EgdsButton;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.EnumC46542e;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import o02.C56487s;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p052c3.C7441b;
import p189du.CollectionHeroTile;
import p189du.IncentivesActionLinkFragment;
import p189du.IncentivesMediaLinkFragment;
import p295ho.CollectionClickstreamAnalytics;
import p307i2.C33529t;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import r02.C63526g;
import r02.SummaryData;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import vq1.C78233p;
import vq1.ComposableSize;
import vz1.C78616c;
import vz1.C78629p;
import xb3.EnumC82438h;
import zz1.C89000q;

/* compiled from: HeroCollectionContent.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aM\u0010\u000e\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a0\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a7\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b \u0010!\u001a=\u0010$\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b$\u0010%\u001aA\u0010+\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010*\u001a\u00020\u00162\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b+\u0010,\u001a_\u00100\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00162\b\u0010-\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b0\u00101\u001a'\u00102\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0016H\u0003¢\u0006\u0004\b2\u00103\u001a\u0017\u00104\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b4\u00105\u001a\u0019\u00106\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a+\u00108\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b8\u00109\u001a\u0015\u0010;\u001a\u00020:2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b;\u0010<¨\u0006@²\u0006\f\u0010*\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010?\u001a\u00020=8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lfo/b$m;", "data", "", "componentName", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "", "scrimColor", "", "scrimAlpha", "M", "(Landroidx/compose/ui/Modifier;Lfo/b$m;Ljava/lang/String;Lkotlin/jvm/functions/Function1;[FFLandroidx/compose/runtime/a;I)V", "backgroundImageUrl", "Landroidx/compose/foundation/layout/n;", "Lkotlin/ExtensionFunctionType;", "content", "R", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Lma3/e;", "windowWidthSizeClass", "W", "(Lma3/e;Landroidx/compose/runtime/a;I)V", "Ldu/d2;", "graphicLink", "H", "(Landroidx/compose/ui/Modifier;Ldu/d2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ldu/c$a;", "button", "s", "(Ldu/c$a;Lma3/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ll2/h;", "innerPadding", Defaults.ABLY_VERSION_PARAM, "(Ldu/c$a;Lma3/e;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "", "Lfo/b$q1;", "tiles", "sizeClass", "z", "(Ljava/lang/String;Ljava/util/List;Lma3/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "textCTAButton", "Landroidx/compose/ui/graphics/Color;", "customScrimColor", "K", "(Lfo/b$m;FLma3/e;Ldu/c$a;Ldu/d2;Lkotlin/jvm/functions/Function1;JFLandroidx/compose/runtime/a;I)V", "T", "(Landroidx/compose/ui/Modifier;Lfo/b$m;Lma3/e;Landroidx/compose/runtime/a;I)V", "g0", "(Lma3/e;Landroidx/compose/runtime/a;I)F", "h0", "(Lfo/b$m;)Ldu/c$a;", "i0", "(Ldu/c$a;Lkotlin/jvm/functions/Function1;)V", "Lmd3/a;", "f0", "(Lma3/e;)Lmd3/a;", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o02.s */
/* loaded from: classes19.dex */
public final class C56487s {

    /* compiled from: HeroCollectionContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o02.s$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<CollectionLodgingCarouselComponentLoadQuery.Tile> f223862d;

        /* renamed from: e */
        public final /* synthetic */ EnumC46542e f223863e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f223864f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<CollectionLodgingCarouselComponentLoadQuery.Tile> list, EnumC46542e enumC46542e, Function1<? super AbstractC7318s, Unit> function1) {
            this.f223862d = list;
            this.f223863e = enumC46542e;
            this.f223864f = function1;
        }

        /* renamed from: a */
        public final void m176050a(InterfaceC2021k CollectionCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(CollectionCarousel, "$this$CollectionCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(788309595, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.Carousel.<anonymous> (HeroCollectionContent.kt:288)");
            }
            C89000q.m279646s(null, this.f223862d.get(i14), i14, this.f223863e, this.f223864f, interfaceC3048a, (i15 << 3) & 896, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m176050a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HeroCollectionContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o02.s$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f223865d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<EnumC46542e> f223866e;

        /* renamed from: f */
        public final /* synthetic */ CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel f223867f;

        /* renamed from: g */
        public final /* synthetic */ CollectionHeroTile.CarouselCTAButton f223868g;

        /* renamed from: h */
        public final /* synthetic */ IncentivesMediaLinkFragment f223869h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f223870i;

        /* renamed from: j */
        public final /* synthetic */ long f223871j;

        /* renamed from: k */
        public final /* synthetic */ float f223872k;

        /* renamed from: l */
        public final /* synthetic */ String f223873l;

        /* renamed from: m */
        public final /* synthetic */ List<CollectionLodgingCarouselComponentLoadQuery.Tile> f223874m;

        /* compiled from: HeroCollectionContent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o02.s$b$a */
        public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel f223875d;

            /* renamed from: e */
            public final /* synthetic */ float f223876e;

            /* renamed from: f */
            public final /* synthetic */ CollectionHeroTile.CarouselCTAButton f223877f;

            /* renamed from: g */
            public final /* synthetic */ IncentivesMediaLinkFragment f223878g;

            /* renamed from: h */
            public final /* synthetic */ Function1<AbstractC7318s, Unit> f223879h;

            /* renamed from: i */
            public final /* synthetic */ long f223880i;

            /* renamed from: j */
            public final /* synthetic */ float f223881j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53426d3<EnumC46542e> f223882k;

            /* renamed from: l */
            public final /* synthetic */ String f223883l;

            /* renamed from: m */
            public final /* synthetic */ List<CollectionLodgingCarouselComponentLoadQuery.Tile> f223884m;

            /* JADX WARN: Multi-variable type inference failed */
            public a(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, float f14, CollectionHeroTile.CarouselCTAButton carouselCTAButton, IncentivesMediaLinkFragment incentivesMediaLinkFragment, Function1<? super AbstractC7318s, Unit> function1, long j14, float f15, InterfaceC53426d3<? extends EnumC46542e> interfaceC53426d3, String str, List<CollectionLodgingCarouselComponentLoadQuery.Tile> list) {
                this.f223875d = collectionLodgingCarousel;
                this.f223876e = f14;
                this.f223877f = carouselCTAButton;
                this.f223878g = incentivesMediaLinkFragment;
                this.f223879h = function1;
                this.f223880i = j14;
                this.f223881j = f15;
                this.f223882k = interfaceC53426d3;
                this.f223883l = str;
                this.f223884m = list;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m176053h(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241675z(semantics);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m176054g(InterfaceC2030n ImageBox, InterfaceC3048a interfaceC3048a, int i14) {
                String referrerId;
                Intrinsics.checkNotNullParameter(ImageBox, "$this$ImageBox");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1022593706, i14, -1, "com.eg.shareduicomponents.discovery.modules.collection.HeroCollectionContent.<anonymous>.<anonymous> (HeroCollectionContent.kt:96)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
                CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel = this.f223875d;
                float f14 = this.f223876e;
                CollectionHeroTile.CarouselCTAButton carouselCTAButton = this.f223877f;
                IncentivesMediaLinkFragment incentivesMediaLinkFragment = this.f223878g;
                Function1<AbstractC7318s, Unit> function1 = this.f223879h;
                long j14 = this.f223880i;
                float f15 = this.f223881j;
                InterfaceC53426d3<EnumC46542e> interfaceC53426d3 = this.f223882k;
                String str = this.f223883l;
                List<CollectionLodgingCarouselComponentLoadQuery.Tile> list = this.f223884m;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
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
                C56487s.m176011W(C56487s.m176003O(interfaceC53426d3), interfaceC3048a, 0);
                C56487s.m175999K(collectionLodgingCarousel, f14, C56487s.m176003O(interfaceC53426d3), carouselCTAButton, incentivesMediaLinkFragment, function1, j14, f15, interfaceC3048a, 0);
                Modifier modifierM7352o = C1998d1.m7352o(C1882e.m6778d(companion, Color.m13120n(j14, f15, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), 0.0f, 0.0f, 0.0f, f14, 7, null);
                interfaceC3048a.mo12271u(-1930421720);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: o02.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C56487s.b.a.m176053h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                CollectionLodgingCarouselComponentLoadQuery.ImpressionAnalytics2 impressionAnalytics = collectionLodgingCarousel.getImpressionAnalytics();
                if (impressionAnalytics == null || (referrerId = impressionAnalytics.getReferrerId()) == null) {
                    referrerId = str;
                }
                C56487s.m176049z(referrerId, list, C56487s.m176003O(interfaceC53426d3), function1, interfaceC3048a, 0);
                C56487s.m176045v(carouselCTAButton, C56487s.m176003O(interfaceC53426d3), f14, function1, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
                m176054g(interfaceC2030n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, InterfaceC53426d3<? extends EnumC46542e> interfaceC53426d3, CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, CollectionHeroTile.CarouselCTAButton carouselCTAButton, IncentivesMediaLinkFragment incentivesMediaLinkFragment, Function1<? super AbstractC7318s, Unit> function1, long j14, float f14, String str2, List<CollectionLodgingCarouselComponentLoadQuery.Tile> list) {
            this.f223865d = str;
            this.f223866e = interfaceC53426d3;
            this.f223867f = collectionLodgingCarousel;
            this.f223868g = carouselCTAButton;
            this.f223869h = incentivesMediaLinkFragment;
            this.f223870i = function1;
            this.f223871j = j14;
            this.f223872k = f14;
            this.f223873l = str2;
            this.f223874m = list;
        }

        /* renamed from: a */
        public final void m176051a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1818807753, i14, -1, "com.eg.shareduicomponents.discovery.modules.collection.HeroCollectionContent.<anonymous> (HeroCollectionContent.kt:92)");
            }
            C56487s.m176006R(this.f223865d, C76975c.m241308e(1022593706, true, new a(this.f223867f, C56487s.m176028g0(C56487s.m176003O(this.f223866e), interfaceC3048a, 0), this.f223868g, this.f223869h, this.f223870i, this.f223871j, this.f223872k, this.f223866e, this.f223873l, this.f223874m), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m176051a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HeroCollectionContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o02.s$c */
    public static final class c implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f223885d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> f223886e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Function3<? super InterfaceC2030n, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f223885d = str;
            this.f223886e = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m176056h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m176057g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1124500945, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.ImageBox.<anonymous> (HeroCollectionContent.kt:141)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(this.f223885d, false, null, false, 14, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            AbstractC62205g.FillMaximumSize fillMaximumSize = new AbstractC62205g.FillMaximumSize(0.0f, 1, null);
            Modifier modifierMo7509j = BoxWithConstraints.mo7509j(Modifier.INSTANCE);
            interfaceC3048a.mo12271u(-1906297841);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: o02.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56487s.c.m176056h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(remote, C3519q2.m15206a(C77028m.m241498f(modifierMo7509j, false, (Function1) objMo12199O, 1, null), "background image"), null, fillMaximumSize, enumC62199a, null, null, 0, false, null, null, null, null, interfaceC3048a, 24576, 0, 8164);
            this.f223886e.invoke(BoxWithConstraints, interfaceC3048a, Integer.valueOf(i15 & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m176057g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HeroCollectionContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o02.s$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f223887a;

        static {
            int[] iArr = new int[EnumC46542e.values().length];
            try {
                iArr[EnumC46542e.f187004e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f223887a = iArr;
        }
    }

    /* renamed from: A */
    public static final int m175989A(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: B */
    public static final void m175990B(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: C */
    public static final int m175991C(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: D */
    public static final void m175992D(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: E */
    public static final Unit m175993E(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m175990B(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m175992D(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m175994F(Function1 function1) {
        function1.invoke(new AbstractC7318s.p(null));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m175995G(String str, List list, EnumC46542e enumC46542e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176049z(str, list, enumC46542e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m175996H(Modifier modifier, final IncentivesMediaLinkFragment incentivesMediaLinkFragment, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-19343494);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(incentivesMediaLinkFragment) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-19343494, i16, -1, "com.eg.shareduicomponents.discovery.modules.collection.GraphicActionLink (HeroCollectionContent.kt:174)");
            }
            if (incentivesMediaLinkFragment == null) {
                modifier2 = modifier4;
            } else {
                interfaceC3048aMo12172C.mo12271u(1748120259);
                boolean z14 = (i16 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: o02.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C56487s.m175998J(interaction, (String) obj, (ClientSideAnalytics) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier4;
                C78629p.m246920l(modifier2, incentivesMediaLinkFragment, null, (Function2) objMo12199O, interfaceC3048aMo12172C, i16 & 14, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m175997I(modifier3, incentivesMediaLinkFragment, interaction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m175997I(Modifier modifier, IncentivesMediaLinkFragment incentivesMediaLinkFragment, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m175996H(modifier, incentivesMediaLinkFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m175998J(Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(new AbstractC7318s.i(url, clientSideAnalytics, null));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m175999K(final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, final float f14, final EnumC46542e enumC46542e, final CollectionHeroTile.CarouselCTAButton carouselCTAButton, final IncentivesMediaLinkFragment incentivesMediaLinkFragment, final Function1<? super AbstractC7318s, Unit> function1, final long j14, final float f15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1349885864);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(collectionLodgingCarousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(carouselCTAButton) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(incentivesMediaLinkFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1349885864, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.Header (HeroCollectionContent.kt:307)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6776b = C1882e.m6776b(companion, AbstractC3154b0.Companion.m13221m(AbstractC3154b0.INSTANCE, C41063f.m123530q(Color.m13116j(Color.m13120n(j14, 0.0f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m13116j(Color.m13120n(j14, f15, 0.0f, 0.0f, 0.0f, 14, null))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6776b);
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
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C2043r1.m7574i(companion, f14), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-345105998);
            EnumC46542e enumC46542e2 = EnumC46542e.f187004e;
            if (enumC46542e == enumC46542e2) {
                i16 = i15;
                m175996H(C1998d1.m7350m(companion, f14, 0.0f, 2, null), incentivesMediaLinkFragment, function1, interfaceC3048aMo12172C, (i15 >> 9) & 1008, 0);
            } else {
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2008g.f fVarM7424e = c2008g.m7424e();
            InterfaceC3070c.c cVarM12798a = companion2.m12798a();
            Modifier modifierM7349l = C1998d1.m7349l(C2043r1.m7573h(companion, 0.0f, 1, null), f14, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12798a, interfaceC3048aMo12172C, 54);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            m176008T(C2038p1.f10238a.mo7511a(companion, 1.0f, false), collectionLodgingCarousel, enumC46542e, interfaceC3048aMo12172C, ((i16 << 3) & 112) | (i16 & 896));
            int i17 = i16 >> 9;
            m176042s(carouselCTAButton, enumC46542e, function1, interfaceC3048aMo12172C, (i17 & 14) | ((i16 >> 3) & 112) | (i17 & 896));
            interfaceC3048aMo12172C.mo12271u(1305202937);
            if (enumC46542e != enumC46542e2) {
                m175996H(null, incentivesMediaLinkFragment, function1, interfaceC3048aMo12172C, i17 & 1008, 1);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176000L(collectionLodgingCarousel, f14, enumC46542e, carouselCTAButton, incentivesMediaLinkFragment, function1, j14, f15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m176000L(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, float f14, EnumC46542e enumC46542e, CollectionHeroTile.CarouselCTAButton carouselCTAButton, IncentivesMediaLinkFragment incentivesMediaLinkFragment, Function1 function1, long j14, float f15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175999K(collectionLodgingCarousel, f14, enumC46542e, carouselCTAButton, incentivesMediaLinkFragment, function1, j14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m176001M(final Modifier modifier, @NotNull final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel data, @NotNull final String componentName, @NotNull final Function1<? super AbstractC7318s, Unit> interaction, @NotNull final float[] scrimColor, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> listM82291d;
        InterfaceC3048a interfaceC3048a2;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesCollectionHeader onIncentivesCollectionHeader;
        CollectionLodgingCarouselComponentLoadQuery.CollectionGraphicLink collectionGraphicLink;
        CollectionLodgingCarouselComponentLoadQuery.Image image;
        Image image2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(scrimColor, "scrimColor");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(403703371);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(componentName) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scrimColor) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(403703371, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.HeroCollectionContent (HeroCollectionContent.kt:77)");
            }
            CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = data.getCollectionBody();
            if (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null || (listM82291d = onCollectionCarouselMediaTilesBody.m82291d()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C56487s.m176002N(modifier, data, componentName, interaction, scrimColor, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            CollectionLodgingCarouselComponentLoadQuery.HeroImage heroImage = data.getHeroImage();
            String strM120543g = (heroImage == null || (image = heroImage.getImage()) == null || (image2 = image.getImage()) == null) ? null : image2.m120543g();
            if (strM120543g == null) {
                strM120543g = "";
            }
            CollectionLodgingCarouselComponentLoadQuery.CollectionHeader collectionHeader = data.getCollectionHeader();
            IncentivesMediaLinkFragment incentivesMediaLinkFragment = (collectionHeader == null || (onIncentivesCollectionHeader = collectionHeader.getOnIncentivesCollectionHeader()) == null || (collectionGraphicLink = onIncentivesCollectionHeader.getCollectionGraphicLink()) == null) ? null : collectionGraphicLink.getIncentivesMediaLinkFragment();
            CollectionHeroTile.CarouselCTAButton carouselCTAButtonM176030h0 = m176030h0(data);
            long jColor = ColorKt.Color(C7441b.m31263a(scrimColor));
            InterfaceC53426d3<EnumC46542e> interfaceC53426d3M30880c = C7323x.m30880c(interfaceC3048aMo12172C, 0);
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            Modifier modifierM7561E = C2043r1.m7561E(modifier == null ? Modifier.INSTANCE : modifier, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(545108843);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: o02.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56487s.m176004P((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46020j(false, C77028m.m241498f(modifierM7561E, false, (Function1) objMo12199O, 1, null), null, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(1818807753, true, new b(strM120543g, interfaceC53426d3M30880c, data, carouselCTAButtonM176030h0, incentivesMediaLinkFragment, interaction, jColor, f14, componentName, listM82291d), interfaceC3048aMo12172C, 54), interfaceC3048a2, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o02.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176005Q(modifier, data, componentName, interaction, scrimColor, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m176002N(Modifier modifier, CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, String str, Function1 function1, float[] fArr, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176001M(modifier, collectionLodgingCarousel, str, function1, fArr, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final EnumC46542e m176003O(InterfaceC53426d3<? extends EnumC46542e> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: P */
    public static final Unit m176004P(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m176005Q(Modifier modifier, CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, String str, Function1 function1, float[] fArr, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176001M(modifier, collectionLodgingCarousel, str, function1, fArr, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m176006R(final String str, final Function3<? super InterfaceC2030n, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-526887975);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-526887975, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.ImageBox (HeroCollectionContent.kt:139)");
            }
            C2027m.m7517a(null, null, false, C76975c.m241308e(-1124500945, true, new c(str, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176007S(str, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m176007S(String str, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176006R(str, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m176008T(final Modifier modifier, final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, final EnumC46542e enumC46542e, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        CollectionLodgingCarouselComponentLoadQuery.Summary summary;
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesCollectionHeader onIncentivesCollectionHeader;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(217269397);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(collectionLodgingCarousel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(217269397, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.TextHeaderPart (HeroCollectionContent.kt:364)");
            }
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
            CollectionLodgingCarouselComponentLoadQuery.CollectionHeader collectionHeader = collectionLodgingCarousel.getCollectionHeader();
            String title = (collectionHeader == null || (onIncentivesCollectionHeader = collectionHeader.getOnIncentivesCollectionHeader()) == null) ? null : onIncentivesCollectionHeader.getTitle();
            interfaceC3048aMo12172C.mo12271u(-1279741194);
            if (title != null) {
                C18465v0.m46468a(title, m176026f0(enumC46542e), C3519q2.m15206a(Modifier.INSTANCE, "Discovery Heading title"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 28032, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = collectionLodgingCarousel.getCollectionBody();
            SummaryData summaryDataM197796k = (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null || (summary = onCollectionCarouselMediaTilesBody.getSummary()) == null) ? null : C63526g.m197796k(summary);
            interfaceC3048aMo12172C.mo12271u(-1279726163);
            if (summaryDataM197796k != null) {
                String text = summaryDataM197796k.getText();
                AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
                int iM99604b = C33529t.INSTANCE.m99604b();
                interfaceC3048aMo12172C.mo12271u(-1279710013);
                Modifier modifierM241498f = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(modifierM241498f, "Discovery Heading subTitle");
                final String accessibilityLabel = summaryDataM197796k.getAccessibilityLabel();
                if (accessibilityLabel != null) {
                    interfaceC3048aMo12172C.mo12271u(2001010732);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibilityLabel);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: o02.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C56487s.m176009U(accessibilityLabel, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    modifierM241498f = C77028m.m241498f(modifierM241498f, false, (Function1) objMo12199O, 1, null);
                }
                Modifier modifierThen = modifierM15206a.then(modifierM241498f);
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(text, cVar, modifierThen, iM99604b, 3, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176010V(modifier, collectionLodgingCarousel, enumC46542e, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m176009U(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m176010V(Modifier modifier, CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, EnumC46542e enumC46542e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176008T(modifier, collectionLodgingCarousel, enumC46542e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m176011W(final EnumC46542e enumC46542e, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1316352436);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1316352436, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.TopSpacer (HeroCollectionContent.kt:157)");
            }
            C2049t1.m7612a(C2012h.m7455b(Modifier.INSTANCE, d.f223887a[enumC46542e.ordinal()] == 1 ? 5.0f : 16.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176012X(enumC46542e, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m176012X(EnumC46542e enumC46542e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176011W(enumC46542e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f0 */
    public static final AbstractC52073a m176026f0(@NotNull EnumC46542e windowWidthSizeClass) {
        Intrinsics.checkNotNullParameter(windowWidthSizeClass, "windowWidthSizeClass");
        return d.f223887a[windowWidthSizeClass.ordinal()] == 1 ? new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null) : new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
    }

    /* renamed from: g0 */
    public static final float m176028g0(EnumC46542e enumC46542e, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48444q4;
        interfaceC3048a.mo12271u(134290652);
        if (C3049b.m12463J()) {
            C3049b.m12472S(134290652, i14, -1, "com.eg.shareduicomponents.discovery.modules.collection.getInnerPadding (HeroCollectionContent.kt:400)");
        }
        if (d.f223887a[enumC46542e.ordinal()] == 1) {
            interfaceC3048a.mo12271u(998513167);
            fM48444q4 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(998514351);
            fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48444q4;
    }

    /* renamed from: h0 */
    public static final CollectionHeroTile.CarouselCTAButton m176030h0(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel) {
        CollectionLodgingCarouselComponentLoadQuery.OnIncentivesCollectionHeader onIncentivesCollectionHeader;
        CollectionLodgingCarouselComponentLoadQuery.CarouselCTAButton carouselCTAButton;
        IncentivesActionLinkFragment incentivesActionLinkFragment;
        EgdsButton egdsButton;
        CollectionLodgingCarouselComponentLoadQuery.CollectionHeader collectionHeader = collectionLodgingCarousel.getCollectionHeader();
        if (collectionHeader != null && (onIncentivesCollectionHeader = collectionHeader.getOnIncentivesCollectionHeader()) != null && (carouselCTAButton = onIncentivesCollectionHeader.getCarouselCTAButton()) != null && (incentivesActionLinkFragment = carouselCTAButton.getIncentivesActionLinkFragment()) != null) {
            CollectionHeroTile.CarouselCTAButton carouselCTAButton2 = new CollectionHeroTile.CarouselCTAButton("", incentivesActionLinkFragment);
            IncentivesActionLinkFragment incentivesActionLinkFragment2 = carouselCTAButton2.getIncentivesActionLinkFragment();
            IncentivesActionLinkFragment.Button button = incentivesActionLinkFragment2.getButton();
            String primary = (button == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            if (primary != null && primary.length() != 0 && incentivesActionLinkFragment2.getResource().getValue().length() > 0) {
                return carouselCTAButton2;
            }
        }
        return null;
    }

    /* renamed from: i0 */
    public static final void m176032i0(CollectionHeroTile.CarouselCTAButton carouselCTAButton, Function1<? super AbstractC7318s, Unit> function1) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        IncentivesActionLinkFragment incentivesActionLinkFragment = carouselCTAButton.getIncentivesActionLinkFragment();
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = incentivesActionLinkFragment.getSelectedAnalytics();
        ClientSideAnalytics clientSideAnalytics = null;
        CollectionClickstreamAnalytics collectionClickstreamAnalytics = selectedAnalytics != null ? selectedAnalytics.getCollectionClickstreamAnalytics() : null;
        IncentivesActionLinkFragment.Button button = incentivesActionLinkFragment.getButton();
        if (button != null && (egdsButton = button.getEgdsButton()) != null && (analytics = egdsButton.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        function1.invoke(new AbstractC7318s.i(incentivesActionLinkFragment.getResource().getValue(), clientSideAnalytics, collectionClickstreamAnalytics));
    }

    /* renamed from: s */
    public static final void m176042s(final CollectionHeroTile.CarouselCTAButton carouselCTAButton, final EnumC46542e enumC46542e, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1435414912);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carouselCTAButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1435414912, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.ButtonForLargeScreen (HeroCollectionContent.kt:197)");
            }
            if (enumC46542e != EnumC46542e.f187004e && carouselCTAButton != null) {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
                EnumC82438h enumC82438h = EnumC82438h.f340252f;
                interfaceC3048aMo12172C.mo12271u(331476356);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(carouselCTAButton);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o02.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56487s.m176043t(carouselCTAButton, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C78616c.m246904c(modifierM7352o, carouselCTAButton, enumC82438h, true, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 3456, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176044u(carouselCTAButton, enumC46542e, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m176043t(CollectionHeroTile.CarouselCTAButton carouselCTAButton, Function1 function1) {
        m176032i0(carouselCTAButton, function1);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m176044u(CollectionHeroTile.CarouselCTAButton carouselCTAButton, EnumC46542e enumC46542e, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176042s(carouselCTAButton, enumC46542e, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m176045v(final CollectionHeroTile.CarouselCTAButton carouselCTAButton, final EnumC46542e enumC46542e, final float f14, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        IncentivesActionLinkFragment incentivesActionLinkFragment;
        IncentivesActionLinkFragment.Button button;
        EgdsButton egdsButton;
        String primary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-924932089);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carouselCTAButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-924932089, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.ButtonForSmallerScreen (HeroCollectionContent.kt:217)");
            }
            if (enumC46542e == EnumC46542e.f187004e) {
                if (carouselCTAButton == null || (incentivesActionLinkFragment = carouselCTAButton.getIncentivesActionLinkFragment()) == null || (button = incentivesActionLinkFragment.getButton()) == null || (egdsButton = button.getEgdsButton()) == null || (primary = egdsButton.getPrimary()) == null) {
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.q
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C56487s.m176046w(carouselCTAButton, enumC46542e, f14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                AbstractC72106j.d dVar = new AbstractC72106j.d(primary, EnumC72105i.f289075f, !C2654u.m10476a(interfaceC3048aMo12172C, 0), false, C18515R.drawable.icon__arrow_forward, null, 40, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7352o(companion, f14, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(2103501533);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carouselCTAButton) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o02.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56487s.m176047x(carouselCTAButton, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(dVar, modifierM7352o, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o02.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m176048y(carouselCTAButton, enumC46542e, f14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m176046w(CollectionHeroTile.CarouselCTAButton carouselCTAButton, EnumC46542e enumC46542e, float f14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176045v(carouselCTAButton, enumC46542e, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m176047x(CollectionHeroTile.CarouselCTAButton carouselCTAButton, Function1 function1) {
        m176032i0(carouselCTAButton, function1);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m176048y(CollectionHeroTile.CarouselCTAButton carouselCTAButton, EnumC46542e enumC46542e, float f14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m176045v(carouselCTAButton, enumC46542e, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m176049z(final String str, final List<CollectionLodgingCarouselComponentLoadQuery.Tile> list, final EnumC46542e enumC46542e, final Function1<? super AbstractC7318s, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        String str2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1433325881);
        if ((i14 & 6) == 0) {
            str2 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC46542e) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1433325881, i15, -1, "com.eg.shareduicomponents.discovery.modules.collection.Carousel (HeroCollectionContent.kt:250)");
            }
            interfaceC3048aMo12172C.mo12271u(-1364199476);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1364197844);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1364193861);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: o02.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C56487s.m175993E(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion2, (Function1) objMo12199O3);
            ComposableSize composableSize = new ComposableSize(m175989A(interfaceC53434f1), m175991C(interfaceC53434f12));
            interfaceC3048aMo12172C.mo12271u(-1364180884);
            boolean z14 = (i15 & 7168) == 2048;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: o02.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56487s.m175994F(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str2, composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null);
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            int size = list.size();
            boolean z15 = enumC46542e != EnumC46542e.f187004e;
            CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = new CarouselFreeScrollVisibleItemStyle(1, 3, 3);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C0047d.m124d(modifierM245735z, size, null, new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48493w5(interfaceC3048aMo12172C, i16), c18518c.m48493w5(interfaceC3048aMo12172C, i16), null), carouselFreeScrollVisibleItemStyle, cVarM12809l, z15, C76975c.m241308e(788309595, true, new a(list, enumC46542e, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC53901a.a.f216054e << 9) | 12779520 | (CarouselFreeScrollVisibleItemStyle.f216068d << 12), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o02.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56487s.m175995G(str, list, enumC46542e, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
