package fs2;

import a02.C0060m;
import android.content.res.Resources;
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
import c02.AbstractC7318s;
import c02.C7317r;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import cs2.C20622h;
import ds2.C23107f;
import du3.C23268a;
import java.util.List;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryFooter;
import jo.DiscoveryFooterSection;
import jo.DiscoveryItemsGroup;
import jo.FooterTitleSpannableText;
import js2.AbstractC37958f;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p396l2.C42759h;
import p396l2.C42769r;
import rz2.C66903q;
import sy.EgdsExpandoCardFragment;
import tz2.AbstractC74583o;
import vq1.C78219b;
import vq1.C78228k;
import vq1.C78233p;
import vq1.ComposableSize;
import w12.EnumC78671a;
import x20.MultiListingAdQuery;
import xv3.InterfaceC84103o0;
import z20.MultiListingAdCarousel;
import z20.MultiListingAdHead;
import z20.SponsoredContentBeacon;
import zz1.DiscoveryCardsProperties;

/* compiled from: MultiListingAd.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001au\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001as\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c²\u0006\u000e\u0010\u001a\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "singleItemsGroupIdentifier", "Lzz1/w;", "cardsProperties", "Lx20/f$f;", "multiListingAdQueryData", "", "componentName", "Lkotlin/Function1;", "Lc02/s;", "", "discoveryInteraction", "Ljs2/f;", "sponsoredContentAction", "Landroidx/compose/ui/Modifier;", "modifier", "Lp02/c;", "moduleProperties", "Lsy/r2;", "dataExpando", "s", "(ILzz1/w;Lx20/f$f;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lp02/c;Lsy/r2;Landroidx/compose/runtime/a;II)V", "", "hasExpando", "h", "(ILzz1/w;Lx20/f$f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lp02/c;ZLandroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fs2.h */
/* loaded from: classes2.dex */
public final class C27985h {

    /* compiled from: MultiListingAd.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.multiListing.lodging.MultiListingAdKt$MultiListingMainStructure$1$1", m123675f = "MultiListingAd.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fs2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103734d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f103735e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f103736f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AbstractC37958f, Unit> function1, List<String> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f103735e = function1;
            this.f103736f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f103735e, this.f103736f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f103734d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f103735e.invoke(new AbstractC37958f.GamBeaconCallback(this.f103736f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MultiListingAd.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fs2.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f103737d;

        /* renamed from: e */
        public final /* synthetic */ int f103738e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryCardsProperties f103739f;

        /* renamed from: g */
        public final /* synthetic */ MultiListingAdQuery.MultiListingAd f103740g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f103741h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f103742i;

        /* renamed from: j */
        public final /* synthetic */ String f103743j;

        /* renamed from: k */
        public final /* synthetic */ DiscoveryModuleProperties f103744k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, int i14, DiscoveryCardsProperties discoveryCardsProperties, MultiListingAdQuery.MultiListingAd multiListingAd, Function1<? super AbstractC7318s, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, String str, DiscoveryModuleProperties discoveryModuleProperties) {
            this.f103737d = modifier;
            this.f103738e = i14;
            this.f103739f = discoveryCardsProperties;
            this.f103740g = multiListingAd;
            this.f103741h = function1;
            this.f103742i = function12;
            this.f103743j = str;
            this.f103744k = discoveryModuleProperties;
        }

        /* renamed from: a */
        public final void m83366a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1522224154, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.lodging.SponsoredContentMultiListingAd.<anonymous> (MultiListingAd.kt:65)");
            }
            C27985h.m83353h(this.f103738e, this.f103739f, this.f103740g, this.f103741h, this.f103742i, this.f103743j, C3519q2.m15206a(this.f103737d, "Discovery Expando content"), this.f103744k, true, interfaceC3048a, (DiscoveryCardsProperties.f368057o << 3) | 100663296 | (DiscoveryModuleProperties.f235206h << 21), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m83366a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m83353h(int i14, @NotNull final DiscoveryCardsProperties cardsProperties, @NotNull final MultiListingAdQuery.MultiListingAd multiListingAdQueryData, @NotNull final Function1<? super AbstractC7318s, Unit> discoveryInteraction, @NotNull final Function1<? super AbstractC37958f, Unit> sponsoredContentAction, @NotNull final String componentName, Modifier modifier, @NotNull final DiscoveryModuleProperties moduleProperties, boolean z14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) throws Resources.NotFoundException {
        int i17;
        Modifier modifier2;
        final boolean z15;
        int i18;
        C18518c c18518c;
        int i19;
        Modifier.Companion companion;
        int i24;
        String str;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        Modifier.Companion companion2;
        final Modifier modifier3;
        DiscoveryFooter.OnDiscoveryFooterSection onDiscoveryFooterSection;
        DiscoveryFooterSection discoveryFooterSection;
        DiscoveryFooterSection.Title title;
        DiscoveryItemsGroup.Footer footer;
        SponsoredContentBeacon sponsoredContentBeacon;
        DiscoveryItemsGroup discoveryItemsGroup;
        DiscoveryItemsGroup.Impression impression;
        ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        final int i25 = i14;
        Intrinsics.checkNotNullParameter(cardsProperties, "cardsProperties");
        Intrinsics.checkNotNullParameter(multiListingAdQueryData, "multiListingAdQueryData");
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        Intrinsics.checkNotNullParameter(sponsoredContentAction, "sponsoredContentAction");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(moduleProperties, "moduleProperties");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1712803790);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i25) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(cardsProperties) : interfaceC3048aMo12172C.mo12203Q(cardsProperties) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(multiListingAdQueryData) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(discoveryInteraction) ? 2048 : 1024;
        }
        if ((i16 & 16) != 0) {
            i17 |= 24576;
        } else if ((i15 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(sponsoredContentAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 32) != 0) {
            i17 |= 196608;
        } else if ((i15 & 196608) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(componentName) ? 131072 : 65536;
        }
        int i26 = i16 & 64;
        if (i26 != 0) {
            i17 |= 1572864;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i15 & 1572864) == 0) {
                i17 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
            }
        }
        if ((i16 & 128) != 0) {
            i17 |= 12582912;
        } else if ((i15 & 12582912) == 0) {
            i17 |= (i15 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) == 0 ? interfaceC3048aMo12172C.mo12268t(moduleProperties) : interfaceC3048aMo12172C.mo12203Q(moduleProperties) ? 8388608 : 4194304;
        }
        int i27 = i16 & 256;
        if (i27 != 0) {
            i17 |= 100663296;
            z15 = z14;
        } else {
            z15 = z14;
            if ((i15 & 100663296) == 0) {
                i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? 67108864 : 33554432;
            }
        }
        if ((i17 & 38347923) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i26 != 0 ? Modifier.INSTANCE : modifier2;
            boolean z16 = i27 != 0 ? false : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1712803790, i17, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.lodging.MultiListingMainStructure (MultiListingAd.kt:103)");
            }
            C18518c c18518c2 = C18518c.f60317a;
            int i28 = C18518c.f60318b;
            float fM48144E5 = c18518c2.m48144E5(interfaceC3048aMo12172C, i28);
            interfaceC3048aMo12172C.mo12271u(-567834007);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-567832375);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            MultiListingAdCarousel multiListingAdCarousel = multiListingAdQueryData.getMultiListingAdCarousel();
            MultiListingAdHead multiListingAdHead = multiListingAdQueryData.getMultiListingAdHead();
            MultiListingAdCarousel.BrandDiscoveryProperties brandDiscoveryProperties = multiListingAdCarousel.getBrandDiscoveryProperties();
            DiscoveryItemsGroup discoveryItemsGroup2 = brandDiscoveryProperties != null ? brandDiscoveryProperties.getDiscoveryItemsGroup() : null;
            MultiListingAdQuery.CarouselAnalytics carouselAnalytics = multiListingAdQueryData.getCarouselAnalytics();
            String referrerId = (carouselAnalytics == null || (clientSideIncludeURLsAnalytics = carouselAnalytics.getClientSideIncludeURLsAnalytics()) == null || (clientSideAnalytics = clientSideIncludeURLsAnalytics.getClientSideAnalytics()) == null) ? null : clientSideAnalytics.getReferrerId();
            if (referrerId == null) {
                referrerId = "";
            }
            final String str2 = referrerId;
            MultiListingAdCarousel.BrandDiscoveryProperties brandDiscoveryProperties2 = multiListingAdCarousel.getBrandDiscoveryProperties();
            final DiscoveryClientSideAnalytics discoveryClientSideAnalytics = (brandDiscoveryProperties2 == null || (discoveryItemsGroup = brandDiscoveryProperties2.getDiscoveryItemsGroup()) == null || (impression = discoveryItemsGroup.getImpression()) == null) ? null : impression.getDiscoveryClientSideAnalytics();
            MultiListingAdQuery.Beacons beacons = multiListingAdQueryData.getBeacons();
            List<String> listM272005a = (beacons == null || (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) == null) ? null : sponsoredContentBeacon.m272005a();
            if (listM272005a == null) {
                listM272005a = C41063f.m123527n();
            }
            List<String> list = listM272005a;
            interfaceC3048aMo12172C.mo12271u(-567810522);
            boolean zMo12203Q = ((57344 & i17) == 16384) | interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new a(sponsoredContentAction, list, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(list, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            boolean z17 = !((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322475W3.getId()).isControl();
            interfaceC3048aMo12172C.mo12271u(-567797931);
            int i29 = i17 & 7168;
            int i34 = i17;
            boolean zMo12268t = (i29 == 2048) | interfaceC3048aMo12172C.mo12268t(str2) | interfaceC3048aMo12172C.mo12203Q(discoveryClientSideAnalytics);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new Function1() { // from class: fs2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27985h.m83354i(str2, discoveryInteraction, discoveryClientSideAnalytics, (Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function1 function1 = (Function1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-567789892);
            boolean zMo12268t2 = ((i34 & 29360128) == 8388608 || ((i34 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 && interfaceC3048aMo12172C.mo12203Q(moduleProperties))) | interfaceC3048aMo12172C.mo12268t(str2) | (i29 == 2048) | interfaceC3048aMo12172C.mo12203Q(discoveryClientSideAnalytics);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion3.m12453a()) {
                final DiscoveryClientSideAnalytics discoveryClientSideAnalytics2 = discoveryClientSideAnalytics;
                i18 = i28;
                c18518c = c18518c2;
                i19 = i34;
                Function1 function12 = new Function1() { // from class: fs2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C27985h.m83356k(str2, moduleProperties, interfaceC53434f1, interfaceC53434f12, discoveryInteraction, discoveryClientSideAnalytics2, (Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O5 = function12;
            } else {
                i18 = i28;
                c18518c = c18518c2;
                i19 = i34;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78228k.m245702e(modifier4, z17, function1, (Function1) objMo12199O5), "MultiListingAdMainStructure " + i25);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            Modifier.Companion companion5 = Modifier.INSTANCE;
            C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion5, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, fM48144E5, 7, null), "MultiListingAdDivider " + i25), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-767793036);
            if (z16) {
                companion = companion5;
                i24 = 0;
                str = "MultiListingAdDivider ";
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                companion = companion5;
                str = "MultiListingAdDivider ";
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i24 = 0;
                C23107f.m67646i(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 7, null), multiListingAdHead, moduleProperties.getTitleStyle(), String.valueOf(i25), interfaceC3048a2, AbstractC52073a.f208120e << 6, 0);
            }
            interfaceC3048a2.mo12262r();
            List<DiscoveryItemsGroup.Card> listM112619c = discoveryItemsGroup2 != null ? discoveryItemsGroup2.m112619c() : null;
            if (listM112619c == null) {
                listM112619c = C41063f.m123527n();
            }
            int i35 = i19 << 6;
            int i36 = i19 << 3;
            C18518c c18518c3 = c18518c;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            String str3 = str;
            int i37 = i24;
            Modifier modifier5 = modifier4;
            C0060m.m158h(i25, moduleProperties, listM112619c, cardsProperties, null, discoveryInteraction, componentName, null, null, interfaceC3048a4, (i19 & 14) | (DiscoveryModuleProperties.f235206h << 3) | ((i19 >> 18) & 112) | (DiscoveryCardsProperties.f368057o << 9) | (i35 & 7168) | (i35 & 458752) | (i36 & 3670016), 400);
            interfaceC3048a3 = interfaceC3048a4;
            DiscoveryFooter discoveryFooter = (discoveryItemsGroup2 == null || (footer = discoveryItemsGroup2.getFooter()) == null) ? null : footer.getDiscoveryFooter();
            FooterTitleSpannableText footerTitleSpannableText = (discoveryFooter == null || (onDiscoveryFooterSection = discoveryFooter.getOnDiscoveryFooterSection()) == null || (discoveryFooterSection = onDiscoveryFooterSection.getDiscoveryFooterSection()) == null || (title = discoveryFooterSection.getTitle()) == null) ? null : title.getFooterTitleSpannableText();
            interfaceC3048a3.mo12271u(-767765565);
            if (footerTitleSpannableText != null) {
                C20622h.m60476d(footerTitleSpannableText, null, interfaceC3048a3, i37, 2);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a3.mo12271u(-767762336);
            if (discoveryFooter == null) {
                i25 = i14;
                companion2 = companion;
            } else {
                float fM48128C5 = c18518c3.m48128C5(interfaceC3048a3, i18);
                C42759h horizontalPadding = moduleProperties.getHorizontalPadding();
                interfaceC3048a3.mo12271u(-767752575);
                float fM48461s5 = horizontalPadding == null ? c18518c3.m48461s5(interfaceC3048a3, i18) : horizontalPadding.m134769v();
                interfaceC3048a3.mo12262r();
                C42759h horizontalPadding2 = moduleProperties.getHorizontalPadding();
                interfaceC3048a3.mo12271u(-767749823);
                float fM48461s52 = horizontalPadding2 == null ? c18518c3.m48461s5(interfaceC3048a3, i18) : horizontalPadding2.m134769v();
                interfaceC3048a3.mo12262r();
                companion2 = companion;
                i25 = i14;
                C7317r.m30827f(discoveryFooter, i25, discoveryInteraction, C1998d1.m7352o(companion, fM48461s5, fM48128C5, fM48461s52, 0.0f, 8, null), interfaceC3048a3, (i36 & 112) | ((i19 >> 3) & 896), 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a3.mo12262r();
            C18452r.m46347a(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion2, 0.0f, 1, null), 0.0f, fM48144E5, 0.0f, 0.0f, 13, null), str3 + i25), interfaceC3048a3, i37);
            interfaceC3048a3.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fs2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27985h.m83359n(i25, cardsProperties, multiListingAdQueryData, discoveryInteraction, sponsoredContentAction, componentName, modifier3, moduleProperties, z15, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Modifier m83354i(String str, final Function1 function1, final DiscoveryClientSideAnalytics discoveryClientSideAnalytics, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78219b.m245650d(conditional, str, null, 0.0f, false, 0L, new Function0() { // from class: fs2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C27985h.m83355j(function1, discoveryClientSideAnalytics);
            }
        }, 30, null);
    }

    /* renamed from: j */
    public static final Unit m83355j(Function1 function1, DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        function1.invoke(new AbstractC7318s.p(discoveryClientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Modifier m83356k(String str, DiscoveryModuleProperties discoveryModuleProperties, final InterfaceC53434f1 interfaceC53434f1, final InterfaceC53434f1 interfaceC53434f12, final Function1 function1, final DiscoveryClientSideAnalytics discoveryClientSideAnalytics, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return C78233p.m245735z(C78233p.m245708A(C3343t0.m14150a(conditional, new Function1() { // from class: fs2.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C27985h.m83357l(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
            }
        })), str, new ComposableSize(m83360o(interfaceC53434f1), m83362q(interfaceC53434f12)), false, false, discoveryModuleProperties.getShouldBeFullyVisibleForTracking(), discoveryModuleProperties.getScreenBorderRatio(), new Function0() { // from class: fs2.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C27985h.m83358m(function1, discoveryClientSideAnalytics);
            }
        }, 12, null);
    }

    /* renamed from: l */
    public static final Unit m83357l(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m83361p(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m83363r(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m83358m(Function1 function1, DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
        function1.invoke(new AbstractC7318s.p(discoveryClientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m83359n(int i14, DiscoveryCardsProperties discoveryCardsProperties, MultiListingAdQuery.MultiListingAd multiListingAd, Function1 function1, Function1 function12, String str, Modifier modifier, DiscoveryModuleProperties discoveryModuleProperties, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m83353h(i14, discoveryCardsProperties, multiListingAd, function1, function12, str, modifier, discoveryModuleProperties, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final int m83360o(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: p */
    public static final void m83361p(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: q */
    public static final int m83362q(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: r */
    public static final void m83363r(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m83364s(final int r17, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r18, @org.jetbrains.annotations.NotNull final x20.MultiListingAdQuery.MultiListingAd r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r24, sy.EgdsExpandoCardFragment r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fs2.C27985h.m83364s(int, zz1.w, x20.f$f, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, p02.c, sy.r2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m83365t(int i14, DiscoveryCardsProperties discoveryCardsProperties, MultiListingAdQuery.MultiListingAd multiListingAd, String str, Function1 function1, Function1 function12, Modifier modifier, DiscoveryModuleProperties discoveryModuleProperties, EgdsExpandoCardFragment egdsExpandoCardFragment, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m83364s(i14, discoveryCardsProperties, multiListingAd, str, function1, function12, modifier, discoveryModuleProperties, egdsExpandoCardFragment, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
