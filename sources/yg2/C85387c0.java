package yg2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import eh2.C24774h0;
import ff2.C27085a;
import iz2.InterfaceC35840b;
import java.util.List;
import jf2.C36589b;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ld3.C43635d;
import li2.InterfaceC44046b;
import ma.AbstractC46506w0;
import oi2.C57547s;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p497oy.MessageResult;
import p556qy.PropertyOffersQuery;
import p655uw.OneKeyStandardMessagingCard;
import p658v0.C76975c;
import pi2.GraphicsLayer;
import pq1.C60875j;
import qh2.C62372h;
import rh2.C65465w;
import rz2.C66903q;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import sy.PropertyContentSectionGroup;
import sy.PropertyHighlightMultiSectionFragment;
import sy.PropertyHighlightSectionFragment;
import sy.PropertyLevelMessagingSection;
import sy.PropertyLevelOffersCard;
import sy.PropertyLevelOffersMessage;
import sy.PropertyLevelTripSummary;
import sy.SpaceDetailsFragment;
import sy.TripSummaryContent;
import sy.VipMessagingCardV2Fragment;
import sy.VipMessagingFragment;
import sy.VipPerksMessaging;
import tb2.C72062f;
import tb2.LodgingMessagingResultData;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import v20.ShoppingBannerFragment;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;
import xv3.InterfaceC84103o0;
import yb2.LodgingPriceAlertInfoSignal;
import yg2.AbstractC85395g0;

/* compiled from: LodgingPropertyOffers.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0083\u0001\u0010\u0013\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aX\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001az\u0010\"\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001d\u001a\u00020\u00192!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b\"\u0010#\u001az\u0010$\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001d\u001a\u00020\u00192!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b$\u0010#\u001aX\u0010*\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u001f\u001a\u00020\u00192\b\b\u0002\u0010)\u001a\u00020\u0019H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/\u001a\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103\u001aP\u00104\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001d\u001a\u00020\u00192!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b6\u00107\u001a-\u0010:\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u0001082\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010<\u001a\u00020\u0019*\u00020 H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0015\u0010>\u001a\u0004\u0018\u00010'*\u00020\u0015H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0015\u0010@\u001a\u0004\u0018\u00010%*\u00020\u0015H\u0002¢\u0006\u0004\b@\u0010A\u001a\u0015\u0010C\u001a\u0004\u0018\u00010B*\u00020\u0015H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0015\u0010F\u001a\u0004\u0018\u00010E*\u00020\u0015H\u0002¢\u0006\u0004\bF\u0010G\u001a\u0015\u0010I\u001a\u0004\u0018\u00010H*\u00020\u0015H\u0002¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010K\u001a\u0004\u0018\u00010\u000e*\u000200H\u0000¢\u0006\u0004\bK\u0010L\u001a\u0019\u0010N\u001a\u00020\u00192\b\u0010M\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\bN\u0010O¨\u0006P"}, m122960d2 = {"Luz2/d;", "Lqy/j$b;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Lyg2/d;", "config", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "throwable", "", "onError", "Lyg2/g0;", "type", "launchExternal", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "O", "(Luz2/d;Landroidx/compose/ui/Modifier;Lyg2/d;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Ls72/s;Landroidx/compose/runtime/a;II)V", "Lqy/j$c;", "fragments", "N", "(Lqy/j$c;Landroidx/compose/ui/Modifier;Lyg2/d;Lkotlin/jvm/functions/Function1;Ls72/s;Landroidx/compose/runtime/a;II)V", "", "isTabletMode", "Y", "(Lqy/j$c;ZLandroidx/compose/runtime/a;I)V", "isOneKeyLoyaltyEnabled", "isPropertyHighlightMultiSectionCard", "isVipPerksEnabled", "Lsy/yz$a;", "propertyHighlightSectionCardData", "C", "(Landroidx/compose/ui/Modifier;Lqy/j$c;ZLkotlin/jvm/functions/Function1;ZZZLsy/yz$a;Ls72/s;Landroidx/compose/runtime/a;II)V", "y", "Lsy/zj;", "vip", "Lsy/hh;", "vipPerks", "showBorder", "c0", "(Lsy/zj;Lsy/hh;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/runtime/a;II)V", "Lsy/sz;", "tripSummaryContent", "U", "(Lsy/sz;Landroidx/compose/runtime/a;I)V", "", AppsFlyerConstants.PRICE, "W", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "G", "(Lqy/j$c;ZLkotlin/jvm/functions/Function1;Ls72/s;Landroidx/compose/runtime/a;II)V", "S", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", GrowthMobileProviderImpl.MESSAGE, "m0", "(Ljava/lang/Object;Lqy/j$c;Lsy/yz$a;)V", "o0", "(Lsy/yz$a;)Z", "u0", "(Lqy/j$c;)Lsy/hh;", "t0", "(Lqy/j$c;)Lsy/zj;", "Ltb2/e;", "q0", "(Lqy/j$c;)Ltb2/e;", "Luw/z0;", "p0", "(Lqy/j$c;)Luw/z0;", "Lv20/s;", "r0", "(Lqy/j$c;)Lv20/s;", "s0", "(Ljava/lang/String;)Lyg2/g0;", "clickstreamId", "n0", "(Ljava/lang/String;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yg2.c0 */
/* loaded from: classes19.dex */
public final class C85387c0 {

    /* compiled from: LodgingPropertyOffers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg2.c0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PropertyHighlightSectionFragment f352348d;

        /* renamed from: e */
        public final /* synthetic */ PropertyContentSectionGroup f352349e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC85395g0, Unit> f352350f;

        /* renamed from: g */
        public final /* synthetic */ boolean f352351g;

        /* renamed from: h */
        public final /* synthetic */ Ref.BooleanRef f352352h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(PropertyHighlightSectionFragment propertyHighlightSectionFragment, PropertyContentSectionGroup propertyContentSectionGroup, Function1<? super AbstractC85395g0, Unit> function1, boolean z14, Ref.BooleanRef booleanRef) {
            this.f352348d = propertyHighlightSectionFragment;
            this.f352349e = propertyContentSectionGroup;
            this.f352350f = function1;
            this.f352351g = z14;
            this.f352352h = booleanRef;
        }

        /* renamed from: a */
        public final void m268365a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-99752594, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.OneKeyVipModuleLayout.<anonymous>.<anonymous> (LodgingPropertyOffers.kt:283)");
            }
            C85387c0.m268323c0(this.f352348d, this.f352349e, this.f352350f, this.f352351g, this.f352352h.f160321d, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m268365a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, m122960d2 = {"yg2/c0$b", "Lli2/b;", "", "uri", "", "onButtonClicked", "(Ljava/lang/String;)V", "", "e", "onError", "(Ljava/lang/Throwable;Landroidx/compose/runtime/a;I)V", "onLinkClicked", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg2.c0$b */
    public static final class b implements InterfaceC44046b {

        /* renamed from: a */
        public final /* synthetic */ Function1<AbstractC85395g0, Unit> f352353a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AbstractC85395g0, Unit> function1) {
            this.f352353a = function1;
        }

        @Override // li2.InterfaceC44046b
        public void onButtonClicked(String uri) {
            AbstractC85395g0 abstractC85395g0M268355s0;
            if (uri == null || (abstractC85395g0M268355s0 = C85387c0.m268355s0(uri)) == null) {
                return;
            }
            this.f352353a.invoke(abstractC85395g0M268355s0);
        }

        @Override // li2.InterfaceC44046b
        public void onError(Throwable e14, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            interfaceC3048a.mo12271u(-1071702262);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1071702262, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyLevelOffersComponent.<no name provided>.onError (LodgingPropertyOffers.kt:451)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        }

        @Override // li2.InterfaceC44046b
        public void onLinkClicked(String uri) {
            AbstractC85395g0 abstractC85395g0M268355s0;
            if (uri == null || (abstractC85395g0M268355s0 = C85387c0.m268355s0(uri)) == null) {
                return;
            }
            this.f352353a.invoke(abstractC85395g0M268355s0);
        }
    }

    /* compiled from: LodgingPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.LodgingPropertyOffersKt$PropertyOffers$1$1", m123675f = "LodgingPropertyOffers.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yg2.c0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352354d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<PropertyOffersQuery.Data> f352355e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f352356f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC76863d<PropertyOffersQuery.Data> abstractC76863d, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f352355e = abstractC76863d;
            this.f352356f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f352355e, this.f352356f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> listM197293a;
            C23268a.m68194g();
            if (this.f352354d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PropertyOffersQuery.PropertyOffers propertyOffers = ((PropertyOffersQuery.Data) ((AbstractC76863d.Success) this.f352355e).mo240752a()).getPropertyOffers();
            if (propertyOffers != null && (listM197293a = propertyOffers.m197293a()) != null) {
                C27085a.m80403b(this.f352356f, listM197293a, "Product Details");
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.LodgingPropertyOffersKt$PropertyOffers$4$1", m123675f = "LodgingPropertyOffers.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yg2.c0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352357d;

        /* renamed from: e */
        public final /* synthetic */ String f352358e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f352359f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, InterfaceC77835d interfaceC77835d, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f352358e = str;
            this.f352359f = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f352358e, this.f352359f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352357d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f352358e != null && (!StringsKt.m130339n0(r4))) {
                this.f352359f.publish(new LodgingPriceAlertInfoSignal(null, this.f352358e, 1, null));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertyOffers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yg2.c0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPropertyOffersConfig f352360d;

        /* renamed from: e */
        public final /* synthetic */ String f352361e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f352362f;

        /* renamed from: g */
        public final /* synthetic */ boolean f352363g;

        /* renamed from: h */
        public final /* synthetic */ boolean f352364h;

        /* renamed from: i */
        public final /* synthetic */ PropertyOffersQuery.PropertyOffers f352365i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC85395g0, Unit> f352366j;

        /* renamed from: k */
        public final /* synthetic */ boolean f352367k;

        /* renamed from: l */
        public final /* synthetic */ VipMessagingCardV2Fragment.PropertyHighlightMultiSection f352368l;

        /* renamed from: m */
        public final /* synthetic */ UISPrimePageIdentity f352369m;

        /* renamed from: n */
        public final /* synthetic */ TripSummaryContent f352370n;

        /* JADX WARN: Multi-variable type inference failed */
        public e(LodgingPropertyOffersConfig lodgingPropertyOffersConfig, String str, Modifier modifier, boolean z14, boolean z15, PropertyOffersQuery.PropertyOffers propertyOffers, Function1<? super AbstractC85395g0, Unit> function1, boolean z16, VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection, UISPrimePageIdentity uISPrimePageIdentity, TripSummaryContent tripSummaryContent) {
            this.f352360d = lodgingPropertyOffersConfig;
            this.f352361e = str;
            this.f352362f = modifier;
            this.f352363g = z14;
            this.f352364h = z15;
            this.f352365i = propertyOffers;
            this.f352366j = function1;
            this.f352367k = z16;
            this.f352368l = propertyHighlightMultiSection;
            this.f352369m = uISPrimePageIdentity;
            this.f352370n = tripSummaryContent;
        }

        /* renamed from: a */
        public final void m268366a(InterfaceC3048a interfaceC3048a, int i14) {
            PropertyOffersQuery.PropertyOffers propertyOffers;
            String str;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(286694008, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyOffers.<anonymous> (LodgingPropertyOffers.kt:180)");
            }
            interfaceC3048a.mo12271u(-1123850496);
            if (this.f352360d.getIsInstallmentPlanEnabled() && (str = this.f352361e) != null) {
                C85387c0.m268314W(str, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier modifier = this.f352362f;
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b));
            boolean z14 = this.f352363g;
            boolean z15 = this.f352364h;
            PropertyOffersQuery.PropertyOffers propertyOffers2 = this.f352365i;
            Function1<AbstractC85395g0, Unit> function1 = this.f352366j;
            LodgingPropertyOffersConfig lodgingPropertyOffersConfig = this.f352360d;
            boolean z16 = this.f352367k;
            VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection = this.f352368l;
            UISPrimePageIdentity uISPrimePageIdentity = this.f352369m;
            TripSummaryContent tripSummaryContent = this.f352370n;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (z14 && z15) {
                interfaceC3048a.mo12271u(54882081);
                propertyOffers = propertyOffers2;
                C85387c0.m268294C(Modifier.INSTANCE, propertyOffers, true, function1, lodgingPropertyOffersConfig.getIsPropertyHighlightMultiSectionCard(), lodgingPropertyOffersConfig.getIsVipPerksEnabled(), z16, propertyHighlightMultiSection, uISPrimePageIdentity, interfaceC3048a, (UISPrimePageIdentity.f272094d << 24) | 390, 0);
                interfaceC3048a.mo12262r();
            } else {
                propertyOffers = propertyOffers2;
                interfaceC3048a.mo12271u(55531190);
                C85387c0.m268363y(Modifier.INSTANCE, propertyOffers, z15, function1, lodgingPropertyOffersConfig.getIsPropertyHighlightMultiSectionCard(), lodgingPropertyOffersConfig.getIsVipPerksEnabled(), z16, propertyHighlightMultiSection, uISPrimePageIdentity, interfaceC3048a, (UISPrimePageIdentity.f272094d << 24) | 6, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12271u(-690924335);
            if (tripSummaryContent != null) {
                C85387c0.m268312U(tripSummaryContent, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            C85387c0.m268316Y(propertyOffers, z16, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m268366a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m268292A(Function1 function1, AbstractC85395g0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m268293B(Modifier modifier, PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, Function1 function1, boolean z15, boolean z16, boolean z17, VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268363y(modifier, propertyOffers, z14, function1, z15, z16, z17, propertyHighlightMultiSection, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e8 A[PHI: r16
  0x00e8: PHI (r16v10 int) = (r16v0 int), (r16v6 int), (r16v7 int) binds: [B:88:0x00e6, B:98:0x0103, B:97:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00eb  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268294C(final androidx.compose.p019ui.Modifier r136, final p556qy.PropertyOffersQuery.PropertyOffers r137, final boolean r138, final kotlin.jvm.functions.Function1<? super yg2.AbstractC85395g0, kotlin.Unit> r139, final boolean r140, final boolean r141, final boolean r142, final sy.VipMessagingCardV2Fragment.PropertyHighlightMultiSection r143, s72.UISPrimePageIdentity r144, androidx.compose.runtime.InterfaceC3048a r145, final int r146, final int r147) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85387c0.m268294C(androidx.compose.ui.Modifier, qy.j$c, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, sy.yz$a, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m268295D(Modifier modifier, PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, Function1 function1, boolean z15, boolean z16, boolean z17, VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268294C(modifier, propertyOffers, z14, function1, z15, z16, z17, propertyHighlightMultiSection, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m268296E(Function1 function1, AbstractC85395g0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m268297F(Modifier modifier, PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, Function1 function1, boolean z15, boolean z16, boolean z17, VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268294C(modifier, propertyOffers, z14, function1, z15, z16, z17, propertyHighlightMultiSection, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x035d  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268298G(final p556qy.PropertyOffersQuery.PropertyOffers r29, final boolean r30, final kotlin.jvm.functions.Function1<? super yg2.AbstractC85395g0, kotlin.Unit> r31, s72.UISPrimePageIdentity r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85387c0.m268298G(qy.j$c, boolean, kotlin.jvm.functions.Function1, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m268299H(Function1 function1, AbstractC7918j1 interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC7918j1.r) {
            function1.invoke(new AbstractC85395g0.c(((AbstractC7918j1.r) interaction).getLinkAction().getResource().getValue()));
        } else if (interaction instanceof AbstractC7918j1.q0) {
            function1.invoke(new AbstractC85395g0.c(((AbstractC7918j1.q0) interaction).getLinkAction().getResource().getValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m268300I() {
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m268301J(Function1 function1, String str) {
        AbstractC85395g0 abstractC85395g0M268355s0;
        if (str != null && (abstractC85395g0M268355s0 = m268355s0(str)) != null) {
            function1.invoke(abstractC85395g0M268355s0);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m268302K(Function1 function1, String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        AbstractC85395g0 abstractC85395g0M268355s0 = m268355s0(resource);
        if (abstractC85395g0M268355s0 != null) {
            function1.invoke(abstractC85395g0M268355s0);
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m268303L(Function1 function1, InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC85395g0.c(it.getResource().getValue()));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m268304M(PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, Function1 function1, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268298G(propertyOffers, z14, function1, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m268305N(final PropertyOffersQuery.PropertyOffers propertyOffers, @NotNull final Modifier modifier, @NotNull final LodgingPropertyOffersConfig config, @NotNull final Function1<? super AbstractC85395g0, Unit> launchExternal, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        TripSummaryContent.InstallmentPlanOptions installmentPlanOptions;
        final UISPrimePageIdentity uISPrimePageIdentity2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(launchExternal, "launchExternal");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1573550664);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(propertyOffers) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(config) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(launchExternal) ? 2048 : 1024;
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uISPrimePageIdentity2 = uISPrimePageIdentity;
        } else {
            UISPrimePageIdentity uISPrimePageIdentity3 = i17 != 0 ? null : uISPrimePageIdentity;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1573550664, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyOffers (LodgingPropertyOffers.kt:148)");
            }
            if (propertyOffers == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final UISPrimePageIdentity uISPrimePageIdentity4 = uISPrimePageIdentity3;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yg2.p
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C85387c0.m268308Q(propertyOffers, modifier, config, launchExternal, uISPrimePageIdentity4, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean z14 = C43635d.m137068a(interfaceC3048aMo12172C, 0).name().compareTo("MEDIUM") > 0;
            boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322368B1.getId()).isVariant1();
            interfaceC3048aMo12172C.mo12271u(-894666879);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(propertyOffers);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = propertyOffers.getVipMessagingCardV2Fragment().getPropertyHighlightMultiSection();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection = (VipMessagingCardV2Fragment.PropertyHighlightMultiSection) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            PropertyLevelTripSummary.TripSummary tripSummary = propertyOffers.getPropertyLevelTripSummary().getTripSummary();
            TripSummaryContent tripSummaryContent = tripSummary != null ? tripSummary.getTripSummaryContent() : null;
            interfaceC3048aMo12172C.mo12271u(-894658751);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(propertyOffers);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = (tripSummaryContent == null || (installmentPlanOptions = tripSummaryContent.getInstallmentPlanOptions()) == null) ? null : installmentPlanOptions.getTotalPrice();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            String str = (String) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            m268343m0(zIsVariant1 ? m268349p0(propertyOffers) : m268351q0(propertyOffers), propertyOffers, propertyHighlightMultiSection);
            boolean zIsVariant12 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322363A1.getId()).isVariant1();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            String strM73559u0 = C24774h0.m73559u0(propertyOffers.getLodgingPriceInsight().getPriceInsight());
            interfaceC3048aMo12172C.mo12271u(-894639242);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(strM73559u0) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new d(strM73559u0, interfaceC77835d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(strM73559u0, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            C53482q.m167585a(C66903q.m209722U().m167645d(new C36589b((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()))), C76975c.m241308e(286694008, true, new e(config, str, modifier, zIsVariant12, zIsVariant1, propertyOffers, launchExternal, z14, propertyHighlightMultiSection, uISPrimePageIdentity3, tripSummaryContent), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity2 = uISPrimePageIdentity3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: yg2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85387c0.m268309R(propertyOffers, modifier, config, launchExternal, uISPrimePageIdentity2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad A[PHI: r14
  0x00ad: PHI (r14v12 int) = (r14v0 int), (r14v6 int), (r14v7 int) binds: [B:59:0x00ab, B:70:0x00c6, B:69:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0114  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268306O(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p556qy.PropertyOffersQuery.Data> r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final yg2.LodgingPropertyOffersConfig r24, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super yg2.AbstractC85395g0, kotlin.Unit> r26, s72.UISPrimePageIdentity r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85387c0.m268306O(uz2.d, androidx.compose.ui.Modifier, yg2.d, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m268307P(AbstractC76863d abstractC76863d, Modifier modifier, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function3 function3, Function1 function1, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268306O(abstractC76863d, modifier, lodgingPropertyOffersConfig, function3, function1, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m268308Q(PropertyOffersQuery.PropertyOffers propertyOffers, Modifier modifier, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function1 function1, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268305N(propertyOffers, modifier, lodgingPropertyOffersConfig, function1, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m268309R(PropertyOffersQuery.PropertyOffers propertyOffers, Modifier modifier, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function1 function1, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268305N(propertyOffers, modifier, lodgingPropertyOffersConfig, function1, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m268310S(@NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1674815920);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1674815920, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyOffersLoading (LodgingPropertyOffers.kt:530)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C60875j.m190242r(null, null, null, null, "propertyOffersLoading", 0.0f, null, interfaceC3048aMo12172C, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
            C60875j.m190242r(null, null, null, null, "propertyOffersLoading", 0.0f, null, interfaceC3048aMo12172C, 24576, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yg2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85387c0.m268311T(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m268311T(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268310S(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m268312U(final TripSummaryContent tripSummaryContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(382516788);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripSummaryContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(382516788, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyTripSummaryComponent (LodgingPropertyOffers.kt:375)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), "propertyTripSummaryComponent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C65465w.m204752U(tripSummaryContent.getHeader(), tripSummaryContent.m221972d(), tripSummaryContent.getPrice(), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yg2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85387c0.m268313V(tripSummaryContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m268313V(TripSummaryContent tripSummaryContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268312U(tripSummaryContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m268314W(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1541354902);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1541354902, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyTripSummaryInstallmentComponent (LodgingPropertyOffers.kt:393)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "propertyTripSummaryInstallmentComponent");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12799b(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C57547s.m179756b(null, null, AbstractC46506w0.INSTANCE.m146518b(str), null, null, null, false, null, null, null, new GraphicsLayer(0.0f, 0.0f, 0.0f, 0.0f, 15, null), null, interfaceC3048aMo12172C, 0, GraphicsLayer.f239572e | 48, 1019);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yg2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85387c0.m268315X(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m268315X(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268314W(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m268316Y(final PropertyOffersQuery.PropertyOffers propertyOffers, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1856387936);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(propertyOffers) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1856387936, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.SpaceDetailsCardComponent (LodgingPropertyOffers.kt:228)");
            }
            if (propertyOffers == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yg2.z
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C85387c0.m268319a0(propertyOffers, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            SpaceDetailsFragment spaceDetailsFragment = propertyOffers.getSpaceDetailsFragment();
            interfaceC3048aMo12172C.mo12271u(-1648819899);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: yg2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85387c0.m268321b0();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            z15 = z14;
            C62372h.m194417m(companion, spaceDetailsFragment, z15, (Function0) objMo12199O, false, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 27654, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: yg2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85387c0.m268317Z(propertyOffers, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m268317Z(PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268316Y(propertyOffers, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m268319a0(PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268316Y(propertyOffers, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m268321b0() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0153  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268323c0(final sy.PropertyHighlightSectionFragment r14, final sy.PropertyContentSectionGroup r15, final kotlin.jvm.functions.Function1<? super yg2.AbstractC85395g0, kotlin.Unit> r16, final boolean r17, boolean r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85387c0.m268323c0(sy.zj, sy.hh, kotlin.jvm.functions.Function1, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d0 */
    public static final Unit m268325d0(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC85395g0.c(it));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m268327e0(InterfaceC74590v interfaceC74590v, Function1 function1, String url, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(url, "url");
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function1.invoke(new AbstractC85395g0.c(url));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m268329f0(PropertyHighlightSectionFragment propertyHighlightSectionFragment, PropertyContentSectionGroup propertyContentSectionGroup, Function1 function1, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268323c0(propertyHighlightSectionFragment, propertyContentSectionGroup, function1, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final void m268343m0(Object obj, PropertyOffersQuery.PropertyOffers propertyOffers, VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection) {
        if (propertyOffers == null) {
            return;
        }
        Pair pairM122991a = TuplesKt.m122991a(m268357t0(propertyOffers), m268359u0(propertyOffers));
        PropertyHighlightSectionFragment propertyHighlightSectionFragment = (PropertyHighlightSectionFragment) pairM122991a.m122967a();
        PropertyContentSectionGroup propertyContentSectionGroup = (PropertyContentSectionGroup) pairM122991a.m122968b();
        if ((propertyHighlightSectionFragment == null || propertyContentSectionGroup == null) && obj == null && !C62372h.m194426v(propertyOffers.getSpaceDetailsFragment()) && propertyHighlightMultiSection != null) {
            m268347o0(propertyHighlightMultiSection);
        }
    }

    /* renamed from: n0 */
    public static final boolean m268345n0(String str) {
        return Intrinsics.m123810e(str, "AUDIENCE TARGETED PRICING BANNER");
    }

    /* renamed from: o0 */
    public static final boolean m268347o0(VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection) {
        if (propertyHighlightMultiSection.getPropertyHighlightMultiSectionFragment().m220871c().isEmpty()) {
            return false;
        }
        PropertyHighlightMultiSectionFragment.Header header = propertyHighlightMultiSection.getPropertyHighlightMultiSectionFragment().getHeader();
        return (header != null ? header.getMark() : null) != null;
    }

    /* renamed from: p0 */
    public static final OneKeyStandardMessagingCard m268349p0(PropertyOffersQuery.PropertyOffers propertyOffers) {
        PropertyLevelOffersCard.PropertyLevelOffersCard propertyLevelOffersCard = propertyOffers.getPropertyLevelOffersCard().getPropertyLevelOffersCard();
        if (propertyLevelOffersCard != null) {
            return propertyLevelOffersCard.getOneKeyStandardMessagingCard();
        }
        return null;
    }

    /* renamed from: q0 */
    public static final LodgingMessagingResultData m268351q0(PropertyOffersQuery.PropertyOffers propertyOffers) {
        MessageResult messageResult;
        PropertyLevelOffersMessage.PropertyLevelOffersMessage propertyLevelOffersMessage = propertyOffers.getPropertyLevelOffersMessage().getPropertyLevelOffersMessage();
        if (propertyLevelOffersMessage == null || (messageResult = propertyLevelOffersMessage.getMessageResult()) == null) {
            return null;
        }
        return C72062f.m224884b(messageResult);
    }

    /* renamed from: r0 */
    public static final ShoppingBannerFragment m268353r0(PropertyOffersQuery.PropertyOffers propertyOffers) {
        PropertyLevelMessagingSection.PropertyLevelMessagingSection propertyLevelMessagingSection = propertyOffers.getPropertyLevelMessagingSection().getPropertyLevelMessagingSection();
        if (propertyLevelMessagingSection != null) {
            return propertyLevelMessagingSection.getShoppingBannerFragment();
        }
        return null;
    }

    /* renamed from: s0 */
    public static final AbstractC85395g0 m268355s0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.m130301U(str, "/createaccount", false, 2, null) || StringsKt.m130301U(str, "/signup", false, 2, null) ? AbstractC85395g0.b.f352404a : StringsKt.m130301U(str, "/login", false, 2, null) || StringsKt.m130301U(str, "/signin", false, 2, null) ? AbstractC85395g0.a.f352403a : new AbstractC85395g0.c(str);
    }

    /* renamed from: t0 */
    public static final PropertyHighlightSectionFragment m268357t0(PropertyOffersQuery.PropertyOffers propertyOffers) {
        VipMessagingFragment.PropertyHighlightSection propertyHighlightSection = propertyOffers.getVipMessagingFragment().getPropertyHighlightSection();
        if (propertyHighlightSection != null) {
            return propertyHighlightSection.getPropertyHighlightSectionFragment();
        }
        return null;
    }

    /* renamed from: u0 */
    public static final PropertyContentSectionGroup m268359u0(PropertyOffersQuery.PropertyOffers propertyOffers) {
        VipPerksMessaging.PropertyContentSectionGroup propertyContentSectionGroup = propertyOffers.getVipPerksMessaging().getPropertyContentSectionGroup();
        if (propertyContentSectionGroup != null) {
            return propertyContentSectionGroup.getPropertyContentSectionGroup();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e8 A[PHI: r16
  0x00e8: PHI (r16v10 int) = (r16v0 int), (r16v6 int), (r16v7 int) binds: [B:88:0x00e6, B:98:0x0103, B:97:0x0100] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00eb  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268363y(final androidx.compose.p019ui.Modifier r17, final p556qy.PropertyOffersQuery.PropertyOffers r18, final boolean r19, final kotlin.jvm.functions.Function1<? super yg2.AbstractC85395g0, kotlin.Unit> r20, final boolean r21, final boolean r22, final boolean r23, final sy.VipMessagingCardV2Fragment.PropertyHighlightMultiSection r24, s72.UISPrimePageIdentity r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85387c0.m268363y(androidx.compose.ui.Modifier, qy.j$c, boolean, kotlin.jvm.functions.Function1, boolean, boolean, boolean, sy.yz$a, s72.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m268364z(Modifier modifier, PropertyOffersQuery.PropertyOffers propertyOffers, boolean z14, Function1 function1, boolean z15, boolean z16, boolean z17, VipMessagingCardV2Fragment.PropertyHighlightMultiSection propertyHighlightMultiSection, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268363y(modifier, propertyOffers, z14, function1, z15, z16, z17, propertyHighlightMultiSection, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
