package qd2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import cd2.AbstractC7918j1;
import cd2.LodgingCardData;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.lodging.C9324R;
import dq1.C22966l;
import du3.C23268a;
import ec2.AbstractC24579a;
import ed2.C24594b;
import ed2.LodgingBadgeData;
import java.util.ArrayList;
import java.util.List;
import js2.AbstractC37959g;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import nq1.ImageCarouselData;
import nq1.ImageClickAction;
import nr1.C55916b;
import ns2.AbstractC55999d;
import ns2.TravelAdsVideoContainer;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p497oy.LodgingGalleryCarousel;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import ps2.C60937o;
import qc3.EnumC62201c;
import qd2.C62268w;
import qr2.EnumC62975a;
import rd2.C64060d;
import rd2.EnumC64058b;
import rd2.InterfaceC64059c;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vc2.PropertyGalleryData;
import wc3.AbstractC79166b;
import xv3.InterfaceC84103o0;
import ye2.C85324a;

/* compiled from: LodgingCardImageView.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¯\u0001\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00062#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a?\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aN\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001f\u0010 \u001aD\u0010!\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b!\u0010\"\u001aD\u0010#\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0003¢\u0006\u0004\b#\u0010\"\u001a9\u0010)\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*\u001aJ\u0010,\u001a\u00020\u000b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010-\u001a9\u0010.\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b.\u0010/\u001aD\u00103\u001a\u00020\u000b2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001002#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002¢\u0006\u0004\b3\u00104\u001aC\u0010:\u001a\u00020\u000b2\b\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u00107\u001a\u00020\u00162\u0006\u00109\u001a\u0002082\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0003¢\u0006\u0004\b:\u0010;\u001a#\u0010>\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010<2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b>\u0010?\u001a'\u0010A\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u0000H\u0001¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010D\u001a\u00020C2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bD\u0010E\u001a\u0015\u0010F\u001a\u000208*\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bF\u0010G¨\u0006I²\u0006\u000e\u0010H\u001a\u0002088\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "isCompactCardView", "Lcd2/k;", "card", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "imageClickAction", "imageOverlayContent", "Lcd2/j1;", "interaction", "indexAmongCards", "onImageSwipe", "A", "(ZLcd2/k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lns2/c;", "travelAdsVideoContainer", "", "propertyId", "searchResultsIndex", "viewModelKey", "Lkotlin/Function0;", "onVideoSurfaceClick", "Q", "(Lns2/c;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "imageIndex", "M", "(Lcd2/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;II)V", "Z", "(Lcd2/k;Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/a;II)V", "b0", "cardIndex", "Ltz2/v;", "tracking", "Lrd2/c;", "imageAnalytics", "W", "(Lcd2/k;IILtz2/v;Lrd2/c;)V", "currentImageIndex", "Y", "(Lkotlin/jvm/functions/Function1;Lcd2/k;II)V", "g0", "(Lcd2/k;IILrd2/c;Ltz2/v;)V", "", "Loy/v7$a;", "attemptEventList", "f0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lqd2/b;", "mediaItem", "contentDescription", "Lqc3/c;", "contentMode", "u", "(Lqd2/b;Ljava/lang/String;Lqc3/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Led2/a;", "badge", "I", "(Led2/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "bottomStart", "K", "(Landroidx/compose/ui/Modifier;Lcd2/k;ZLandroidx/compose/runtime/a;I)V", "Lvc2/c;", "V", "(Lcd2/k;)Lvc2/c;", "e0", "(Ljava/lang/String;)Lqc3/c;", "imageContentMode", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qd2.w */
/* loaded from: classes19.dex */
public final class C62268w {

    /* compiled from: LodgingCardImageView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.gallery.LodgingCardImageViewKt$MediaView$1$1", m123675f = "LodgingCardImageView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qd2.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f247915d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f247916e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f247917f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LodgingCardData lodgingCardData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f247916e = lodgingCardData;
            this.f247917f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f247916e, this.f247917f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f247915d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f247916e.m32545K()) {
                InterfaceC74590v.a.m234668b(this.f247917f, C55916b.f221885a.m174478a(ClickstreamConstants.SEARCH_RESULTS_PAGE), null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingCardImageView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qd2.w$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCardData f247918d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f247919e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f247920f;

        /* renamed from: g */
        public final /* synthetic */ int f247921g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(LodgingCardData lodgingCardData, InterfaceC74590v interfaceC74590v, Function1<? super Integer, Unit> function1, int i14) {
            this.f247918d = lodgingCardData;
            this.f247919e = interfaceC74590v;
            this.f247920f = function1;
            this.f247921g = i14;
        }

        /* renamed from: i */
        public static final Unit m194006i(InterfaceC74590v interfaceC74590v, Function1 function1, LodgingCardData lodgingCardData, int i14) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("SRP Image Tap", "HOT.SR.PropertyCard.Image.Click.0", vr0.f205000g));
            function1.invoke(0);
            C62268w.m193967X(lodgingCardData, i14, 0, interfaceC74590v, null, 16, null);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m194007k(InterfaceC74590v interfaceC74590v, int i14, Function1 function1, LodgingCardData lodgingCardData, int i15) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("SRP Image Tap", "HOT.SR.PropertyCard.Image.Click." + i14, vr0.f205000g));
            function1.invoke(Integer.valueOf(i14));
            C62268w.m193967X(lodgingCardData, i15, 0, interfaceC74590v, null, 16, null);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m194008h(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Object obj;
            InterfaceC74590v interfaceC74590v;
            int i16;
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
                C3049b.m12472S(2086418663, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.gallery.MosaicView.<anonymous> (LodgingCardImageView.kt:196)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048a, i17));
            final LodgingCardData lodgingCardData = this.f247918d;
            final InterfaceC74590v interfaceC74590v2 = this.f247919e;
            final Function1<Integer, Unit> function1 = this.f247920f;
            final int i18 = this.f247921g;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            ImageMediaItem imageMediaItem = lodgingCardData.getMediaSection().getGallery().m193929e().get(0);
            EnumC62201c enumC62201cM193979e0 = C62268w.m193979e0(lodgingCardData.getMediaSection().getGallery().getMediaFit());
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), C42759h.m134762p(C42759h.m134762p(BoxWithConstraints.mo7531g() * 0.6666667f) - c18518c.m48469t5(interfaceC3048a, i17))), "Image_Test_0");
            interfaceC3048a.mo12271u(1194978);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v2) | interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(lodgingCardData) | interfaceC3048a.mo12283y(i18);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qd2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C62268w.b.m194006i(interfaceC74590v2, function1, lodgingCardData, i18);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            LodgingCardData lodgingCardData2 = lodgingCardData;
            int i19 = i18;
            InterfaceC74590v interfaceC74590v3 = interfaceC74590v2;
            Function1<Integer, Unit> function12 = function1;
            C62268w.m193998u(imageMediaItem, null, enumC62201cM193979e0, modifierM15206a, (Function0) objMo12199O, interfaceC3048a, 0, 2);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), C42759h.m134762p(C42759h.m134762p(BoxWithConstraints.mo7531g() * 0.33333334f) - c18518c.m48469t5(interfaceC3048a2, i17)));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048a2, i17)), companion2.m12809l(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(293354698);
            final int i24 = 1;
            while (i24 < 3) {
                ImageMediaItem imageMediaItem2 = lodgingCardData2.getMediaSection().getGallery().m193929e().get(i24);
                EnumC62201c enumC62201cM193979e02 = C62268w.m193979e0(lodgingCardData2.getMediaSection().getGallery().getMediaFit());
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7557A(C2043r1.m7569d(Modifier.INSTANCE, 0.0f, 1, null), C42759h.m134762p(C42759h.m134762p(BoxWithConstraints.mo7530f() / 2.0f) - C18518c.f60317a.m48469t5(interfaceC3048a2, C18518c.f60318b))), "Image_Test_" + i24);
                interfaceC3048a2.mo12271u(293371172);
                final InterfaceC74590v interfaceC74590v4 = interfaceC74590v3;
                final Function1<Integer, Unit> function13 = function12;
                final LodgingCardData lodgingCardData3 = lodgingCardData2;
                final int i25 = i19;
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(interfaceC74590v4) | interfaceC3048a2.mo12283y(i24) | interfaceC3048a2.mo12268t(function13) | interfaceC3048a2.mo12268t(lodgingCardData3) | interfaceC3048a2.mo12283y(i25);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    obj = new Function0() { // from class: qd2.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62268w.b.m194007k(interfaceC74590v4, i24, function13, lodgingCardData3, i25);
                        }
                    };
                    interfaceC74590v = interfaceC74590v4;
                    i16 = i24;
                    function12 = function13;
                    lodgingCardData2 = lodgingCardData3;
                    i19 = i25;
                    interfaceC3048a2.mo12187I(obj);
                } else {
                    i16 = i24;
                    function12 = function13;
                    lodgingCardData2 = lodgingCardData3;
                    i19 = i25;
                    obj = objMo12199O2;
                    interfaceC74590v = interfaceC74590v4;
                }
                interfaceC3048a2.mo12262r();
                C62268w.m193998u(imageMediaItem2, null, enumC62201cM193979e02, modifierM15206a2, (Function0) obj, interfaceC3048a2, 0, 2);
                i24 = i16 + 1;
                interfaceC3048a2 = interfaceC3048a;
                interfaceC74590v3 = interfaceC74590v;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m194008h(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011b  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193944A(final boolean r30, @org.jetbrains.annotations.NotNull cd2.LodgingCardData r31, androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r35, int r36, int r37, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.C62268w.m193944A(boolean, cd2.k, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, int, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m193945B(AbstractC7918j1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m193946C(Function1 function1, LodgingCardData lodgingCardData, int i14, InterfaceC74590v interfaceC74590v, int i15, boolean z14) {
        function1.invoke(Integer.valueOf(i15));
        m193967X(lodgingCardData, i14, 0, interfaceC74590v, null, 16, null);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m193947D(Function1 function1, LodgingCardData lodgingCardData, int i14, Function1 function12, int i15, int i16, AbstractC24579a abstractC24579a) {
        Intrinsics.checkNotNullParameter(abstractC24579a, "<unused var>");
        m193968Y(function1, lodgingCardData, i14, i15);
        function12.invoke(Integer.valueOf(i15));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m193948E(Function1 function1, int i14, InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData) {
        function1.invoke(Integer.valueOf(i14));
        C85324a.m268121a(interfaceC74590v, lodgingCardData, i14, EnumC62975a.f251220e);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m193949F(boolean z14, LodgingCardData lodgingCardData, Modifier modifier, Function1 function1, Function3 function3, Function1 function12, int i14, int i15, Function1 function13, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m193944A(z14, lodgingCardData, modifier, function1, function3, function12, i14, i15, function13, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m193950G(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m193951H(LodgingCardData lodgingCardData, int i14, int i15, InterfaceC74590v interfaceC74590v, Function1 function1) {
        m193985h0(lodgingCardData, i14, i15, null, interfaceC74590v, 8, null);
        m193981f0(lodgingCardData.getMediaSection().getGallery().m193926b(), function1);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m193952I(final LodgingBadgeData lodgingBadgeData, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2132524993);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingBadgeData) : interfaceC3048aMo12172C.mo12203Q(lodgingBadgeData) ? 4 : 2) | i14;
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
                C3049b.m12472S(-2132524993, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.gallery.MediaBadgeView (LodgingCardImageView.kt:389)");
            }
            if (lodgingBadgeData != null) {
                C7810a.m32195a(lodgingBadgeData.getType(), C3519q2.m15206a(modifier, "Media badge"), lodgingBadgeData.getText(), C24594b.m72664b(lodgingBadgeData.getGraphicBadge(), interfaceC3048aMo12172C, 0), lodgingBadgeData.getAccessibility(), interfaceC3048aMo12172C, AbstractC77610d.f316499b | (AbstractC79166b.f326105c << 9), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qd2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62268w.m193953J(lodgingBadgeData, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m193953J(LodgingBadgeData lodgingBadgeData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193952I(lodgingBadgeData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m193954K(@NotNull final Modifier modifier, @NotNull final LodgingCardData card, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48120B5;
        Modifier modifierM7352o;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-618342707);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(card) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-618342707, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.gallery.MediaView (LodgingCardImageView.kt:406)");
            }
            if (((Boolean) interfaceC3048aMo12172C.mo12231e(C66903q.m209716O())).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(1342115077);
                fM48120B5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1342115909);
                fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String id4 = card.getId();
            interfaceC3048aMo12172C.mo12271u(1342119081);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(card, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(id4, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (card.getMediaSection().getButton() == null) {
                interfaceC3048aMo12172C.mo12271u(-1343725139);
                LodgingBadgeData badge = card.getMediaSection().getBadge();
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-1343643516);
                    modifierM7352o = C1998d1.m7352o(modifier, fM48120B5, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, fM48120B5, 4, null);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1343414271);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    modifierM7352o = C1998d1.m7352o(modifier, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null);
                    interfaceC3048aMo12172C.mo12262r();
                }
                m193952I(badge, modifierM7352o, interfaceC3048aMo12172C, AbstractC77610d.f316499b, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1343196341);
                C22966l.m67289e(C1998d1.m7352o(modifier, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), card.getMediaSection().getButton(), interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qd2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62268w.m193955L(modifier, card, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m193955L(Modifier modifier, LodgingCardData lodgingCardData, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193954K(modifier, lodgingCardData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m193956M(final LodgingCardData lodgingCardData, final Function1<? super Integer, Unit> function1, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) throws Resources.NotFoundException {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier2;
        final int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(838237841);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i19 = i16 & 4;
        if (i19 != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i24 = i16 & 8;
        if (i24 != 0) {
            i17 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            i18 = i14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i19 != 0) {
                modifier = Modifier.INSTANCE;
            }
            int i25 = i24 != 0 ? 0 : i14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(838237841, i17, -1, "com.eg.shareduicomponents.lodging.propertyListing.gallery.MosaicView (LodgingCardImageView.kt:183)");
            }
            if (lodgingCardData.getMediaSection().getGallery().m193929e().size() <= 2) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier3 = modifier;
                    final int i26 = i25;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qd2.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C62268w.m193957N(lodgingCardData, function1, modifier3, i26, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier4 = modifier;
            int i27 = i25;
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            int i28 = C9324R.string.quick_preview_trigger_accessibility;
            String propertyName = lodgingCardData.getPropertyName();
            if (propertyName == null) {
                propertyName = "";
            }
            final String strM223058c = C71330i.m223058c(i28, new Object[]{propertyName}, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-57866599);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223058c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qd2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62268w.m193958O(strM223058c, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2027m.m7517a(C77028m.m241495c(modifier4, (Function1) objMo12199O), null, false, C76975c.m241308e(2086418663, true, new b(lodgingCardData, tracking, function1, i27), interfaceC3048aMo12172C, 54), interfaceC3048a2, 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
            i18 = i27;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: qd2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62268w.m193959P(lodgingCardData, function1, modifier2, i18, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m193957N(LodgingCardData lodgingCardData, Function1 function1, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m193956M(lodgingCardData, function1, modifier, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m193958O(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241666u0(clearAndSetSemantics, "QuickPreviewMosaicGalleryView");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m193959P(LodgingCardData lodgingCardData, Function1 function1, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m193956M(lodgingCardData, function1, modifier, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m193960Q(@NotNull final TravelAdsVideoContainer travelAdsVideoContainer, @NotNull final String propertyId, final int i14, final String str, @NotNull final Function0<Unit> onVideoSurfaceClick, InterfaceC3048a interfaceC3048a, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(travelAdsVideoContainer, "travelAdsVideoContainer");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(onVideoSurfaceClick, "onVideoSurfaceClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1828213840);
        if ((i15 & 6) == 0) {
            i16 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(travelAdsVideoContainer) : interfaceC3048aMo12172C.mo12203Q(travelAdsVideoContainer) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onVideoSurfaceClick) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1828213840, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.gallery.ShowVideo (LodgingCardImageView.kt:160)");
            }
            AbstractC55999d.a aVar = new AbstractC55999d.a(propertyId, i14, str, travelAdsVideoContainer);
            interfaceC3048aMo12172C.mo12271u(-1850349307);
            boolean z14 = (i16 & 57344) == 16384;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qd2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62268w.m193961R(onVideoSurfaceClick, (AbstractC37959g) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C60937o.m190346o(aVar, null, (Function1) objMo12199O, interfaceC3048aMo12172C, AbstractC55999d.a.f222315e, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qd2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62268w.m193962S(travelAdsVideoContainer, propertyId, i14, str, onVideoSurfaceClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m193961R(Function0 function0, AbstractC37959g interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC37959g.OnClick) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m193962S(TravelAdsVideoContainer travelAdsVideoContainer, String str, int i14, String str2, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m193960Q(travelAdsVideoContainer, str, i14, str2, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final PropertyGalleryData m193965V(LodgingCardData lodgingCardData) {
        String accessibilityHeadingText = lodgingCardData.getMediaSection().getGallery().getAccessibilityHeadingText();
        List<ImageMediaItem> listM193929e = lodgingCardData.getMediaSection().getGallery().m193929e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM193929e, 10));
        for (ImageMediaItem imageMediaItem : listM193929e) {
            String url = imageMediaItem.getUrl();
            String description = imageMediaItem.getDescription();
            ClientSideAnalytics clientSideAnalytics = imageMediaItem.getClientSideAnalytics();
            String accessibilityHeadingText2 = lodgingCardData.getMediaSection().getGallery().getAccessibilityHeadingText();
            if (accessibilityHeadingText2 == null) {
                accessibilityHeadingText2 = "";
            }
            ClientSideAnalytics clientSideAnalytics2 = imageMediaItem.getClientSideAnalytics();
            vr0 eventType = clientSideAnalytics2 != null ? clientSideAnalytics2.getEventType() : null;
            ClientSideAnalytics clientSideAnalytics3 = imageMediaItem.getClientSideAnalytics();
            String linkName = clientSideAnalytics3 != null ? clientSideAnalytics3.getLinkName() : null;
            String str = linkName == null ? "" : linkName;
            ClientSideAnalytics clientSideAnalytics4 = imageMediaItem.getClientSideAnalytics();
            String referrerId = clientSideAnalytics4 != null ? clientSideAnalytics4.getReferrerId() : null;
            arrayList.add(new ImageCarouselData(url, description, null, null, null, clientSideAnalytics, null, new ImageClickAction(accessibilityHeadingText2, new ClientSideIncludeUISPrimeAnalytics(eventType, str, referrerId == null ? "" : referrerId, C41063f.m123527n(), C41063f.m123527n())), null, null, 860, null));
        }
        return new PropertyGalleryData(accessibilityHeadingText, arrayList, null, null, null, lodgingCardData.getMediaSection().getGallery().getNavAnalytics(), lodgingCardData.getId(), null, null, null, 0, null, 3984, null);
    }

    /* renamed from: W */
    public static final void m193966W(LodgingCardData lodgingCardData, int i14, int i15, InterfaceC74590v interfaceC74590v, InterfaceC64059c interfaceC64059c) {
        InterfaceC64059c.a.m199230a(interfaceC64059c, lodgingCardData.getId(), interfaceC74590v, lodgingCardData.getMediaSection().getGallery(), i14, null, i15, EnumC64058b.f255502e, 16, null);
    }

    /* renamed from: X */
    public static /* synthetic */ void m193967X(LodgingCardData lodgingCardData, int i14, int i15, InterfaceC74590v interfaceC74590v, InterfaceC64059c interfaceC64059c, int i16, Object obj) {
        if ((i16 & 16) != 0) {
            interfaceC64059c = new C64060d();
        }
        m193966W(lodgingCardData, i14, i15, interfaceC74590v, interfaceC64059c);
    }

    /* renamed from: Y */
    public static final void m193968Y(Function1<? super AbstractC7918j1, Unit> function1, LodgingCardData lodgingCardData, int i14, int i15) {
        function1.invoke(new AbstractC7918j1.f(lodgingCardData.getMediaSection().getGallery(), lodgingCardData.getId(), i14, i15));
    }

    /* renamed from: Z */
    public static final void m193969Z(LodgingCardData lodgingCardData, Function1<? super Integer, Unit> function1, int i14, InterfaceC3048a interfaceC3048a, final int i15, final int i16) throws Resources.NotFoundException {
        int i17;
        LodgingCardData lodgingCardData2;
        Function1<? super Integer, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        int i18;
        final int i19;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1450072708);
        if ((i16 & 1) != 0) {
            i17 = i15 | 6;
        } else if ((i15 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 4 : 2) | i15;
        } else {
            i17 = i15;
        }
        if ((i16 & 2) != 0) {
            i17 |= 48;
        } else if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i24 = i16 & 4;
        if (i24 != 0) {
            i17 |= 384;
        } else if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lodgingCardData2 = lodgingCardData;
            function12 = function1;
            i19 = i14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i24 != 0) {
                i14 = 0;
            }
            int i25 = i14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1450072708, i17, -1, "com.eg.shareduicomponents.lodging.propertyListing.gallery.showImages (LodgingCardImageView.kt:258)");
            }
            if (lodgingCardData.getMediaSection().getGallery().m193929e().size() > 2) {
                interfaceC3048aMo12172C.mo12271u(978029495);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i18 = i25;
                lodgingCardData2 = lodgingCardData;
                function12 = function1;
                m193956M(lodgingCardData2, function12, null, i18, interfaceC3048a2, (i17 & WebSocketProtocol.PAYLOAD_SHORT) | ((i17 << 3) & 7168), 4);
                interfaceC3048a2.mo12262r();
            } else {
                lodgingCardData2 = lodgingCardData;
                function12 = function1;
                interfaceC3048aMo12172C.mo12271u(978171506);
                m193973b0(lodgingCardData2, function12, i25, interfaceC3048aMo12172C, i17 & 1022, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i18 = i25;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            i19 = i18;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final LodgingCardData lodgingCardData3 = lodgingCardData2;
            final Function1<? super Integer, Unit> function13 = function12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qd2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62268w.m193971a0(lodgingCardData3, function13, i19, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m193971a0(LodgingCardData lodgingCardData, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m193969Z(lodgingCardData, function1, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193973b0(final cd2.LodgingCardData r17, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.C62268w.m193973b0(cd2.k, kotlin.jvm.functions.Function1, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m193975c0(InterfaceC74590v interfaceC74590v, Function1 function1, LodgingCardData lodgingCardData, int i14) {
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("SRP Image Tap", "HOT.SR.PropertyCard.Image.Click", vr0.f205000g));
        function1.invoke(0);
        m193967X(lodgingCardData, i14, 0, interfaceC74590v, null, 16, null);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m193977d0(LodgingCardData lodgingCardData, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m193973b0(lodgingCardData, function1, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final EnumC62201c m193979e0(String str) {
        return Intrinsics.m123810e(str, "cover") ? EnumC62201c.f247587e : Intrinsics.m123810e(str, "contain") ? EnumC62201c.f247586d : EnumC62201c.f247587e;
    }

    /* renamed from: f0 */
    public static final void m193981f0(List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> list, Function1<? super AbstractC7918j1, Unit> function1) {
        function1.invoke(new AbstractC7918j1.n(list));
    }

    /* renamed from: g0 */
    public static final void m193983g0(LodgingCardData lodgingCardData, int i14, int i15, InterfaceC64059c interfaceC64059c, InterfaceC74590v interfaceC74590v) {
        interfaceC64059c.mo199229a(lodgingCardData.getId(), interfaceC74590v, lodgingCardData.getMediaSection().getGallery(), i14, Integer.valueOf(i15), 0, EnumC64058b.f255501d);
    }

    /* renamed from: h0 */
    public static /* synthetic */ void m193985h0(LodgingCardData lodgingCardData, int i14, int i15, InterfaceC64059c interfaceC64059c, InterfaceC74590v interfaceC74590v, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            interfaceC64059c = new C64060d();
        }
        m193983g0(lodgingCardData, i14, i15, interfaceC64059c, interfaceC74590v);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193998u(final qd2.ImageMediaItem r24, java.lang.String r25, final qc3.EnumC62201c r26, androidx.compose.p019ui.Modifier r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qd2.C62268w.m193998u(qd2.b, java.lang.String, qc3.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final EnumC62201c m193999v(InterfaceC53449i1<EnumC62201c> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: w */
    public static final void m194000w(InterfaceC53449i1<EnumC62201c> interfaceC53449i1, EnumC62201c enumC62201c) {
        interfaceC53449i1.setValue(enumC62201c);
    }

    /* renamed from: x */
    public static final Unit m194001x(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m194002y(InterfaceC53449i1 interfaceC53449i1) {
        m194000w(interfaceC53449i1, EnumC62201c.f247587e);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m194003z(ImageMediaItem imageMediaItem, String str, EnumC62201c enumC62201c, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193998u(imageMediaItem, str, enumC62201c, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
