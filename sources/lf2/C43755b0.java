package lf2;

import android.content.res.Resources;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.checkout.CheckoutLoggingEventKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import dl2.C22334h1;
import dl2.C22370s;
import dl2.PriceDetailsData;
import du3.C23268a;
import ff2.C27085a;
import ig2.AbstractC34493x6;
import ig2.C34279e9;
import ig2.C34372m6;
import ig2.C34504y6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kc2.C40107b;
import kc2.C40108c;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.EnumC73855f;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lf2.AbstractC43754b;
import lf2.C43755b0;
import lf2.EnumC43753a1;
import lr1.AbstractC45098a;
import lr1.InterfaceC45099b;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.g33;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingDialogToolbar;
import p497oy.LodgingEnrichedMessage;
import p556qy.BottomBarQuery;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p587rx.PricePresentationDialog;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p815zl.AndroidLodgingPrepareCheckoutMutation;
import pc1.Event;
import pc1.Experience;
import pc1.StickyBarPresented;
import pn2.C60629a;
import pq1.C60875j;
import rz2.C66903q;
import sy.DisplayPriceSummaryItem;
import sy.LodgingForm;
import sy.LodgingPolicyDialog;
import sy.LodgingTextInput;
import sy.Offer;
import sy.PriceSummary;
import sy.PropertyPrice;
import sy.RatePlan;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import yn2.C85782f;
import zb2.PricingCoachMarkTnlFields;
import zz2.C89027h;

/* compiled from: BottomBar.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\u001a\u0082\u0001\u0010\u0016\u001a\u00020\u00142\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0086\u0001\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010 \u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\u00142\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\"\u0010#\u001aö\u0001\u0010;\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010,\u001a\u00020\n2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\b\b\u0002\u00102\u001a\u00020\n2\b\b\u0002\u00103\u001a\u00020\n2\b\b\u0002\u00104\u001a\u00020\n2\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u000109H\u0001¢\u0006\u0004\b;\u0010<\u001aI\u0010>\u001a\u00020\u00142\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010=\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140\u000fH\u0003¢\u0006\u0004\b>\u0010?\u001aY\u0010A\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010@\u001a\u00020\n2\b\b\u0002\u0010.\u001a\u00020\n2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0003¢\u0006\u0004\bA\u0010B\u001a5\u0010C\u001a\u00020\u00142\b\u0010(\u001a\u0004\u0018\u00010'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140\u000f2\u0006\u0010/\u001a\u00020\nH\u0003¢\u0006\u0004\bC\u0010D\u001a\u0013\u0010F\u001a\u00020\u0006*\u00020EH\u0002¢\u0006\u0004\bF\u0010G\u001a\u0015\u0010H\u001a\u0004\u0018\u00010\u0006*\u00020EH\u0001¢\u0006\u0004\bH\u0010G\u001a\u0015\u0010I\u001a\u0004\u0018\u000100*\u00020EH\u0002¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010K\u001a\u0004\u0018\u00010\u0006*\u00020EH\u0002¢\u0006\u0004\bK\u0010G\u001a\u001b\u0010N\u001a\u0004\u0018\u00010\u00062\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bN\u0010O\u001a\u0017\u0010P\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010EH\u0002¢\u0006\u0004\bP\u0010G\u001a\u001b\u0010R\u001a\u00020\n*\u00020E2\u0006\u0010Q\u001a\u00020\nH\u0002¢\u0006\u0004\bR\u0010S\u001a\u001b\u0010T\u001a\u00020\n*\u00020E2\u0006\u0010Q\u001a\u00020\nH\u0002¢\u0006\u0004\bT\u0010S\u001a\u001b\u0010U\u001a\u00020\n*\u00020E2\u0006\u0010Q\u001a\u00020\nH\u0002¢\u0006\u0004\bU\u0010S\u001a\u001d\u0010V\u001a\u0004\u0018\u00010'*\u00020E2\u0006\u0010Q\u001a\u00020\nH\u0002¢\u0006\u0004\bV\u0010W\u001a\u0013\u0010Y\u001a\u00020\u0014*\u00020XH\u0002¢\u0006\u0004\bY\u0010Z\" \u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006`²\u0006\u0010\u0010_\u001a\u0004\u0018\u00010'8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Luz2/d;", "Lqy/c$d;", "result", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Landroidx/compose/ui/Modifier;", "modifier", "", "visibility", "includeUnitRatePlans", "Llf2/c;", "inputConfig", "Lkotlin/Function1;", "Llf2/b;", "Lkotlin/ParameterName;", "name", "data", "", "launchExternalComponent", "A", "(Luz2/d;Lma/w0;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZLlf2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Llr1/b;", "prepareCheckoutViewmodel", "z", "(Ljava/lang/String;Lqy/c$d;Lma/w0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLlf2/c;Llr1/b;Landroidx/compose/runtime/a;II)V", "isVisible", "animatedVisibilityEnabled", "Lkotlin/Function0;", "content", "e0", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "U", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", AppsFlyerConstants.PRICE, "priceQualifier", "buttonLabel", "Lsy/qt;", "ratePlan", "Lig2/x6;", "reserveButtonHandler", "checkAvailabilityButtonHandler", "ratePlanVisibility", "secondaryPrice", "showCheckAvailability", "isLoyaltyActive", "Llf2/d1;", "selectedDates", "shouldShowCoachMark", "isFeeInclusive", "isDateless", "Lzb2/i0;", "tnlFields", "Ltp1/f;", "lodgingTemplate", "Lqy/c$j;", "stickyBarPrice", "y", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsy/qt;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function1;Llf2/d1;ZZZLzb2/i0;Ltp1/f;Lqy/c$j;Landroidx/compose/runtime/a;III)V", "showPriceDetailsLink", "c0", "(Landroidx/compose/ui/Modifier;Lsy/qt;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "showFullWidthButton", "S", "(Ljava/lang/String;Lsy/qt;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "W", "(Lsy/qt;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;I)V", "Lqy/c$i;", "n0", "(Lqy/c$i;)Ljava/lang/String;", "r0", "v0", "(Lqy/c$i;)Llf2/d1;", "t0", "Lqy/c$m;", "singleUnitOffer", "s0", "(Lqy/c$m;)Ljava/lang/String;", "w0", "isInSuvrUnitsDeprecatedExperiment", "q0", "(Lqy/c$i;Z)Z", "o0", "p0", "u0", "(Lqy/c$i;Z)Lsy/qt;", "Ltz2/v;", "x0", "(Ltz2/v;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "telemetryAdditionalData", "showEtpDialog", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf2.b0 */
/* loaded from: classes19.dex */
public final class C43755b0 {

    /* renamed from: a */
    @NotNull
    public static final Map<String, String> f175309a = C41076s.m123584f(TuplesKt.m122991a("LoB", "Lodging"));

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: lf2.b0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f175310d;

        /* renamed from: e */
        public /* synthetic */ Object f175311e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f175312f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f175313g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f175314h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f175315i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f175312f = interfaceC77835d;
            this.f175313g = coroutineContext;
            this.f175314h = function1;
            this.f175315i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f175312f, this.f175313g, this.f175314h, this.f175315i, continuation);
            aVar.f175311e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f175310d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f175311e;
            this.f175312f.subscribe(Reflection.m123839c(C43751a.class), interfaceC84103o0, this.f175313g, this.f175314h, this.f175315i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lf2.b0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BottomBarQuery.PropertyOffers f175316d;

        /* renamed from: e */
        public final /* synthetic */ BottomBarInputConfig f175317e;

        /* renamed from: f */
        public final /* synthetic */ BottomBarQuery.StickyBar f175318f;

        /* renamed from: g */
        public final /* synthetic */ RatePlan f175319g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f175320h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f175321i;

        /* renamed from: j */
        public final /* synthetic */ boolean f175322j;

        /* renamed from: k */
        public final /* synthetic */ boolean f175323k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC43754b, Unit> f175324l;

        /* renamed from: m */
        public final /* synthetic */ boolean f175325m;

        /* renamed from: n */
        public final /* synthetic */ PricingCoachMarkTnlFields f175326n;

        /* renamed from: o */
        public final /* synthetic */ EnumC73855f f175327o;

        /* renamed from: p */
        public final /* synthetic */ boolean f175328p;

        /* JADX WARN: Multi-variable type inference failed */
        public b(BottomBarQuery.PropertyOffers propertyOffers, BottomBarInputConfig bottomBarInputConfig, BottomBarQuery.StickyBar stickyBar, RatePlan ratePlan, Function0<Unit> function0, Modifier modifier, boolean z14, boolean z15, Function1<? super AbstractC43754b, Unit> function1, boolean z16, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, EnumC73855f enumC73855f, boolean z17) {
            this.f175316d = propertyOffers;
            this.f175317e = bottomBarInputConfig;
            this.f175318f = stickyBar;
            this.f175319g = ratePlan;
            this.f175320h = function0;
            this.f175321i = modifier;
            this.f175322j = z14;
            this.f175323k = z15;
            this.f175324l = function1;
            this.f175325m = z16;
            this.f175326n = pricingCoachMarkTnlFields;
            this.f175327o = enumC73855f;
            this.f175328p = z17;
        }

        /* renamed from: i */
        public static final Unit m137559i(Function0 function0, AbstractC34493x6 abstractC34493x6) {
            Intrinsics.checkNotNullParameter(abstractC34493x6, "<unused var>");
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m137560k(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m137561h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1015395555, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBar.<anonymous> (BottomBar.kt:376)");
            }
            String strM137542r0 = C43755b0.m137542r0(this.f175316d);
            if (strM137542r0 == null || !this.f175328p) {
                strM137542r0 = null;
            }
            String strM137546t0 = C43755b0.m137546t0(this.f175316d);
            String strM137534n0 = C43755b0.m137534n0(this.f175316d);
            String strM137552w0 = C43755b0.m137552w0(this.f175316d);
            boolean isLoyaltyActive = this.f175317e.getIsLoyaltyActive();
            SelectedDates selectedDatesM137550v0 = C43755b0.m137550v0(this.f175316d);
            boolean shouldShowCoachMark = this.f175317e.getShouldShowCoachMark();
            boolean zM80402a = C27085a.m80402a(this.f175316d.m197137b());
            BottomBarQuery.StickyBar stickyBar = this.f175318f;
            BottomBarQuery.PropertyPrice propertyPrice = stickyBar != null ? stickyBar.getPropertyPrice() : null;
            RatePlan ratePlan = this.f175319g;
            interfaceC3048a.mo12271u(377431142);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f175320h);
            final Function0<Unit> function0 = this.f175320h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lf2.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43755b0.b.m137559i(function0, (AbstractC34493x6) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(377433409);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f175320h);
            final Function0<Unit> function02 = this.f175320h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: lf2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43755b0.b.m137560k(function02);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C43755b0.m137555y(strM137542r0, strM137546t0, strM137534n0, ratePlan, function1, (Function0) objMo12199O2, this.f175321i, this.f175322j, strM137552w0, this.f175323k, isLoyaltyActive, this.f175324l, selectedDatesM137550v0, shouldShowCoachMark, zM80402a, this.f175325m, this.f175326n, this.f175327o, propertyPrice, interfaceC3048a, 0, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m137561h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b0$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<AbstractC43754b, Unit> f175329d;

        /* renamed from: e */
        public final /* synthetic */ RatePlan f175330e;

        /* renamed from: f */
        public final /* synthetic */ Boolean f175331f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super AbstractC43754b, Unit> function1, RatePlan ratePlan, Boolean bool) {
            super(0, Intrinsics.Kotlin.class, "launchCheckoutButtonHandlerAction", "BottomBar$handleCheckoutRequested$launchCheckoutButtonHandlerAction(Lkotlin/jvm/functions/Function1;Lcom/bex/graphqlmodels/spinner/property/info/fragment/RatePlan;Ljava/lang/Boolean;)V", 0);
            this.f175329d = function1;
            this.f175330e = ratePlan;
            this.f175331f = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C43755b0.m137485E(this.f175329d, this.f175330e, this.f175331f);
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lf2.b0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceDetailsData f175332d;

        /* renamed from: e */
        public final /* synthetic */ boolean f175333e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f175334f;

        /* renamed from: g */
        public final /* synthetic */ RatePlan f175335g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f175336h;

        /* renamed from: i */
        public final /* synthetic */ C20520z f175337i;

        /* renamed from: j */
        public final /* synthetic */ String f175338j;

        /* compiled from: BottomBar.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: lf2.b0$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ RatePlan f175339d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC34493x6, Unit> f175340e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f175341f;

            /* renamed from: g */
            public final /* synthetic */ C20520z f175342g;

            /* renamed from: h */
            public final /* synthetic */ String f175343h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(RatePlan ratePlan, Function1<? super AbstractC34493x6, Unit> function1, InterfaceC74590v interfaceC74590v, C20520z c20520z, String str) {
                this.f175339d = ratePlan;
                this.f175340e = function1;
                this.f175341f = interfaceC74590v;
                this.f175342g = c20520z;
                this.f175343h = str;
            }

            /* renamed from: h */
            public static final Unit m137566h(InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
                C34279e9.m102011r(interfaceC74590v, str, false, 4, null);
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m137567g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-912651648, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBarPriceDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BottomBar.kt:713)");
                }
                Modifier modifierM7304b = C1995c2.m7304b(C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null));
                C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                RatePlan ratePlan = this.f175339d;
                Function1<AbstractC34493x6, Unit> function1 = this.f175340e;
                final InterfaceC74590v interfaceC74590v = this.f175341f;
                final C20520z c20520z = this.f175342g;
                final String str = this.f175343h;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7420a, bVarM12804g, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7304b);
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
                interfaceC3048a.mo12271u(-473644990);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(c20520z);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: lf2.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43755b0.d.a.m137566h(interfaceC74590v, str, c20520z);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C34372m6.m102278x(ratePlan, null, null, true, false, function1, (Function0) objMo12199O, interfaceC3048a, 3072, 22);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m137567g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(PriceDetailsData priceDetailsData, boolean z14, InterfaceC74590v interfaceC74590v, RatePlan ratePlan, Function1<? super AbstractC34493x6, Unit> function1, C20520z c20520z, String str) {
            this.f175332d = priceDetailsData;
            this.f175333e = z14;
            this.f175334f = interfaceC74590v;
            this.f175335g = ratePlan;
            this.f175336h = function1;
            this.f175337i = c20520z;
            this.f175338j = str;
        }

        /* renamed from: h */
        public static final Unit m137563h(InterfaceC74590v interfaceC74590v, RatePlan ratePlan) {
            C34504y6.m102770l(interfaceC74590v, null, StringsKt.toIntOrNull(ratePlan.getId()), null, null, null, 28, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m137564g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1729627736, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBarPriceDialog.<anonymous>.<anonymous>.<anonymous> (BottomBar.kt:697)");
            }
            PriceDetailsData priceDetailsData = this.f175332d;
            boolean z14 = this.f175333e;
            Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> function3M137662a = C43821y0.f175697a.m137662a();
            interfaceC3048a.mo12271u(1426265845);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f175334f) | interfaceC3048a.mo12203Q(this.f175335g);
            final InterfaceC74590v interfaceC74590v = this.f175334f;
            final RatePlan ratePlan = this.f175335g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lf2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43755b0.d.m137563h(interfaceC74590v, ratePlan);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22334h1.m65278A(priceDetailsData, z14, false, 0.0f, 0.0f, false, false, function3M137662a, (Function0) objMo12199O, C76975c.m241308e(-912651648, true, new a(this.f175335g, this.f175336h, this.f175334f, this.f175337i, this.f175338j), interfaceC3048a, 54), interfaceC3048a, PriceDetailsData.f77313i | 817889280, 124);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m137564g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lf2.b0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RatePlan f175344d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f175345e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f175346f;

        /* renamed from: g */
        public final /* synthetic */ C20520z f175347g;

        /* renamed from: h */
        public final /* synthetic */ String f175348h;

        /* JADX WARN: Multi-variable type inference failed */
        public e(RatePlan ratePlan, Function1<? super AbstractC34493x6, Unit> function1, InterfaceC74590v interfaceC74590v, C20520z c20520z, String str) {
            this.f175344d = ratePlan;
            this.f175345e = function1;
            this.f175346f = interfaceC74590v;
            this.f175347g = c20520z;
            this.f175348h = str;
        }

        /* renamed from: h */
        public static final Unit m137569h(InterfaceC74590v interfaceC74590v, String str, C20520z c20520z) {
            C34279e9.m102011r(interfaceC74590v, str, false, 4, null);
            c20520z.m59847g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m137570g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(563109041, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBarPriceDialog.<anonymous>.<anonymous>.<anonymous> (BottomBar.kt:743)");
            }
            RatePlan ratePlan = this.f175344d;
            Function1<AbstractC34493x6, Unit> function1 = this.f175345e;
            interfaceC3048a.mo12271u(1426326136);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f175346f) | interfaceC3048a.mo12203Q(this.f175347g);
            final InterfaceC74590v interfaceC74590v = this.f175346f;
            final String str = this.f175348h;
            final C20520z c20520z = this.f175347g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: lf2.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43755b0.e.m137569h(interfaceC74590v, str, c20520z);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C34279e9.m102001h(ratePlan, function1, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m137570g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b0$f */
    public static final class f implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f175349d;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f175349d = function2;
        }

        /* renamed from: a */
        public final void m137571a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1398451586, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.VisibilityWrapper.<anonymous> (BottomBar.kt:433)");
            }
            this.f175349d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m137571a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.b0$g */
    public /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f175350a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f175351b;

        static {
            int[] iArr = new int[g33.values().length];
            try {
                iArr[g33.f191460j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g33.f191458h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g33.f191457g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f175350a = iArr;
            int[] iArr2 = new int[EnumC43753a1.values().length];
            try {
                iArr2[EnumC43753a1.f175288f.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC43753a1.f175289g.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f175351b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137481A(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p556qy.BottomBarQuery.Data> r25, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, androidx.compose.p019ui.Modifier r28, boolean r29, boolean r30, lf2.BottomBarInputConfig r31, kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43755b0.m137481A(uz2.d, ma.w0, java.lang.String, androidx.compose.ui.Modifier, boolean, boolean, lf2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final void m137482B(final InterfaceC77835d interfaceC77835d, final BottomBarQuery.Data data, final AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, final InterfaceC74590v interfaceC74590v, final BottomBarInputConfig bottomBarInputConfig, final boolean z14, final InterfaceC45099b interfaceC45099b, final ContextInput contextInput, final Function1<? super AbstractC43754b, Unit> function1, final InterfaceC74589u interfaceC74589u, final RatePlan ratePlan, final Boolean bool) {
        C85782f.INSTANCE.m269360a("1740730157271-29", interfaceC77835d, CheckoutLoggingEventKt.CHECKOUT_FORM_PAGE_NAME, C60629a.a.f241023e);
        String id4 = data.getPropertyOffers().getId();
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = abstractC46506w0.m146515a();
        C34504y6.m102781w(interfaceC74590v, 0, "PDP_ROOMS_AND_RATES", 0, "", (528 & 16) != 0 ? "Product Details" : null, id4, null, 0, propertySearchCriteriaInputM146515a != null ? C40107b.m120431c(propertySearchCriteriaInputM146515a) : null, (528 & 512) != 0 ? "rooms_and_rates" : null);
        if (bottomBarInputConfig.getRequestLodgingPrepareCheckoutFromSharedUi()) {
            C40108c.m120435d(ratePlan, Intrinsics.m123810e(bool, Boolean.TRUE), z14, null, interfaceC45099b, contextInput, new c(function1, ratePlan, bool), new Function1() { // from class: lf2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C43755b0.m137483C(interfaceC74589u, function1, ratePlan, bool, interfaceC77835d, data, abstractC46506w0, interfaceC74590v, bottomBarInputConfig, z14, interfaceC45099b, contextInput, (AbstractC45098a) obj);
                }
            }, 4, null);
        } else {
            m137485E(function1, ratePlan, bool);
        }
    }

    /* renamed from: C */
    public static final Unit m137483C(final InterfaceC74589u interfaceC74589u, Function1 function1, final RatePlan ratePlan, final Boolean bool, final InterfaceC77835d interfaceC77835d, final BottomBarQuery.Data data, final AbstractC46506w0 abstractC46506w0, final InterfaceC74590v interfaceC74590v, final BottomBarInputConfig bottomBarInputConfig, final boolean z14, final InterfaceC45099b interfaceC45099b, final ContextInput contextInput, AbstractC45098a state) {
        Object showInfoDialog;
        String message;
        Throwable illegalStateException;
        final Function1 function12;
        List<EGError> listM240754c;
        EGError eGError;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof AbstractC45098a.Loading) {
            showInfoDialog = new AbstractC43754b.Loading(((AbstractC45098a.Loading) state).getIsLoading());
        } else {
            if (state instanceof AbstractC45098a.Error) {
                AbstractC45098a.Error error = (AbstractC45098a.Error) state;
                AbstractC76863d.Error<AndroidLodgingPrepareCheckoutMutation.Data> errorM142356a = error.m142356a();
                if (errorM142356a == null || (listM240754c = errorM142356a.m240754c()) == null || (eGError = (EGError) CollectionsKt.firstOrNull(listM240754c)) == null || (message = eGError.getMessage()) == null) {
                    message = "Unknown error";
                }
                C89027h.m279697d(interfaceC74589u, "BottomBar", "LodgingPrepareCheckoutState.Error: " + message, f175309a);
                AbstractC76863d.Error<AndroidLodgingPrepareCheckoutMutation.Data> errorM142356a2 = error.m142356a();
                if (errorM142356a2 == null || (illegalStateException = errorM142356a2.getThrowable()) == null) {
                    illegalStateException = new IllegalStateException("Unknown LodgingPrepareCheckoutState.Error");
                }
                function12 = function1;
                showInfoDialog = new AbstractC43754b.Error(illegalStateException, new Function0() { // from class: lf2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43755b0.m137484D(ratePlan, bool, interfaceC77835d, data, abstractC46506w0, interfaceC74590v, bottomBarInputConfig, z14, interfaceC45099b, contextInput, function12, interfaceC74589u);
                    }
                });
                function12.invoke(showInfoDialog);
                return Unit.f159932a;
            }
            if (state instanceof AbstractC45098a.Success) {
                showInfoDialog = new AbstractC43754b.NavigateToLodgingCheckoutAction(((AbstractC45098a.Success) state).getData());
            } else {
                if (!(state instanceof AbstractC45098a.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC45098a.Failure failure = (AbstractC45098a.Failure) state;
                showInfoDialog = new AbstractC43754b.ShowInfoDialog(failure.getMessage(), failure.getDescription());
            }
        }
        function12 = function1;
        function12.invoke(showInfoDialog);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m137484D(RatePlan ratePlan, Boolean bool, InterfaceC77835d interfaceC77835d, BottomBarQuery.Data data, AbstractC46506w0 abstractC46506w0, InterfaceC74590v interfaceC74590v, BottomBarInputConfig bottomBarInputConfig, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1 function1, InterfaceC74589u interfaceC74589u) {
        m137482B(interfaceC77835d, data, abstractC46506w0, interfaceC74590v, bottomBarInputConfig, z14, interfaceC45099b, contextInput, function1, interfaceC74589u, ratePlan, bool);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m137485E(Function1<? super AbstractC43754b, Unit> function1, RatePlan ratePlan, Boolean bool) {
        function1.invoke(new AbstractC43754b.b(ratePlan, bool));
    }

    /* renamed from: F */
    public static final Unit m137486F(AbstractC43754b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m137487G(g33 g33Var, boolean z14, Function1 function1, RatePlan ratePlan, BottomBarInputConfig bottomBarInputConfig, boolean z15, EnumC73855f enumC73855f, InterfaceC53449i1 interfaceC53449i1, InterfaceC77835d interfaceC77835d, BottomBarQuery.Data data, AbstractC46506w0 abstractC46506w0, InterfaceC74590v interfaceC74590v, boolean z16, InterfaceC45099b interfaceC45099b, ContextInput contextInput, InterfaceC74589u interfaceC74589u) {
        int i14 = g33Var == null ? -1 : g.f175350a[g33Var.ordinal()];
        if (i14 == 1 || i14 == 2) {
            if (z14) {
                function1.invoke(AbstractC43754b.i.f175308a);
            } else if (ratePlan != null) {
                if (bottomBarInputConfig.getHandleEtpDialog() && C40108c.m120436e(ratePlan)) {
                    m137498R(interfaceC53449i1, ratePlan);
                } else {
                    m137482B(interfaceC77835d, data, abstractC46506w0, interfaceC74590v, bottomBarInputConfig, z16, interfaceC45099b, contextInput, function1, interfaceC74589u, ratePlan, null);
                }
            }
        } else if (i14 != 3) {
            function1.invoke(new AbstractC43754b.h(ratePlan, g33Var));
        } else {
            Object checkAvailabilityButtonHandler = (!z15 && z14) ? AbstractC43754b.i.f175308a : new AbstractC43754b.CheckAvailabilityButtonHandler(enumC73855f);
            function1.invoke(checkAvailabilityButtonHandler);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m137488H(String str, Function0 function0, C43751a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(it.getTopic().getPropertyId(), str)) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m137489I(InterfaceC77835d interfaceC77835d, BottomBarQuery.Data data, AbstractC46506w0 abstractC46506w0, InterfaceC74590v interfaceC74590v, BottomBarInputConfig bottomBarInputConfig, boolean z14, InterfaceC45099b interfaceC45099b, ContextInput contextInput, Function1 function1, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1, boolean z15, RatePlan ratePlan) {
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        m137482B(interfaceC77835d, data, abstractC46506w0, interfaceC74590v, bottomBarInputConfig, z14, interfaceC45099b, contextInput, function1, interfaceC74589u, ratePlan, Boolean.valueOf(z15));
        m137498R(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m137490J(InterfaceC53449i1 interfaceC53449i1) {
        m137498R(interfaceC53449i1, null);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m137491K(String str, BottomBarQuery.Data data, AbstractC46506w0 abstractC46506w0, Function1 function1, Modifier modifier, boolean z14, boolean z15, BottomBarInputConfig bottomBarInputConfig, InterfaceC45099b interfaceC45099b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m137556z(str, data, abstractC46506w0, function1, modifier, z14, z15, bottomBarInputConfig, interfaceC45099b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m137492L(AbstractC76863d abstractC76863d, AbstractC46506w0 abstractC46506w0, String str, Modifier modifier, boolean z14, boolean z15, BottomBarInputConfig bottomBarInputConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137481A(abstractC76863d, abstractC46506w0, str, modifier, z14, z15, bottomBarInputConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m137493M(AbstractC43754b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m137494N(String str, BottomBarQuery.Data data, AbstractC46506w0 abstractC46506w0, Function1 function1, Modifier modifier, boolean z14, boolean z15, BottomBarInputConfig bottomBarInputConfig, InterfaceC45099b interfaceC45099b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m137556z(str, data, abstractC46506w0, function1, modifier, z14, z15, bottomBarInputConfig, interfaceC45099b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m137495O(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m137496P(String str, String str2, String str3, RatePlan ratePlan, Function1 function1, Function0 function0, Modifier modifier, boolean z14, String str4, boolean z15, boolean z16, Function1 function12, SelectedDates selectedDates, boolean z17, boolean z18, boolean z19, PricingCoachMarkTnlFields pricingCoachMarkTnlFields, EnumC73855f enumC73855f, BottomBarQuery.PropertyPrice propertyPrice, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m137555y(str, str2, str3, ratePlan, function1, function0, modifier, z14, str4, z15, z16, function12, selectedDates, z17, z18, z19, pricingCoachMarkTnlFields, enumC73855f, propertyPrice, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final RatePlan m137497Q(InterfaceC53449i1<RatePlan> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m137498R(InterfaceC53449i1<RatePlan> interfaceC53449i1, RatePlan ratePlan) {
        interfaceC53449i1.setValue(ratePlan);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137499S(final java.lang.String r14, final sy.RatePlan r15, boolean r16, boolean r17, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r18, final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43755b0.m137499S(java.lang.String, sy.qt, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m137500T(String str, RatePlan ratePlan, boolean z14, boolean z15, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137499S(str, ratePlan, z14, z15, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m137501U(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-685565402);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-685565402, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBarLoading (BottomBar.kt:443)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(modifier, 0.0f, 1, null), C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(modifierM6778d, c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7349l);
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
            Modifier modifierMo7511a = C2038p1.f10238a.mo7511a(Modifier.INSTANCE, 1.0f, true);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7511a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C60875j.m190242r(null, null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, 127);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lf2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43755b0.m137502V(modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m137502V(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137501U(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m137503W(final RatePlan ratePlan, final Function1<? super AbstractC34493x6, Unit> function1, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        final Offer.PriceBreakDownSummary priceBreakDownSummary;
        final boolean z15;
        InterfaceC3048a interfaceC3048a2;
        PriceSummary priceSummary;
        PriceSummary.PriceSummaryHeading priceSummaryHeading;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        InterfaceC3048a interfaceC3048a3;
        PricePresentationDialog pricePresentationDialog;
        PricePresentationDialog.Toolbar toolbar;
        LodgingDialogToolbar lodgingDialogToolbar;
        Offer.PricePresentationDialog pricePresentationDialog2;
        PricePresentationDialog pricePresentationDialog3;
        PricePresentationDialog.Trigger trigger;
        Offer.PricePresentation pricePresentation;
        List<RatePlan.PriceDetail> listM221648q;
        RatePlan.PriceDetail priceDetail;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-419652928);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ratePlan) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-419652928, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBarPriceDialog (BottomBar.kt:663)");
            }
            interfaceC3048aMo12172C.mo12271u(1577365012);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final Offer offer = (ratePlan == null || (listM221648q = ratePlan.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.m123365x0(listM221648q, 0)) == null) ? null : priceDetail.getOffer();
            PriceDetailsData priceDetailsDataM65456s = (offer == null || (pricePresentation = offer.getPricePresentation()) == null) ? null : C22370s.m65456s(pricePresentation, offer.getPricePresentationDialog(), ratePlan.getFreeCancellation());
            final String accessibilityLabel = (offer == null || (pricePresentationDialog2 = offer.getPricePresentationDialog()) == null || (pricePresentationDialog3 = pricePresentationDialog2.getPricePresentationDialog()) == null || (trigger = pricePresentationDialog3.getTrigger()) == null) ? null : trigger.getAccessibilityLabel();
            Offer.PriceBreakDownSummary priceBreakDownSummary2 = offer != null ? offer.getPriceBreakDownSummary() : null;
            interfaceC3048aMo12172C.mo12271u(1577387956);
            boolean zMo12203Q = ((i15 & 112) == 32) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(priceDetailsDataM65456s) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(offer) | interfaceC3048aMo12172C.mo12203Q(ratePlan) | interfaceC3048aMo12172C.mo12203Q(priceBreakDownSummary2);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str = "RoomsAndRates";
                i16 = 1;
                final PriceDetailsData priceDetailsData = priceDetailsDataM65456s;
                priceBreakDownSummary = priceBreakDownSummary2;
                Object obj = new Function0() { // from class: lf2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43755b0.m137504X(tracking, str, priceDetailsData, c20520z, offer, priceBreakDownSummary, z14, ratePlan, function1);
                    }
                };
                z15 = z14;
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O = obj;
            } else {
                i16 = 1;
                z15 = z14;
                priceBreakDownSummary = priceBreakDownSummary2;
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if ((offer != null ? offer.getPricePresentationDialog() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(1658015397);
                Offer.PricePresentationDialog pricePresentationDialog4 = offer.getPricePresentationDialog();
                final String title = (pricePresentationDialog4 == null || (pricePresentationDialog = pricePresentationDialog4.getPricePresentationDialog()) == null || (toolbar = pricePresentationDialog.getToolbar()) == null || (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) == null) ? null : lodgingDialogToolbar.getTitle();
                if (title == null) {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(1900738332);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibilityLabel) | interfaceC3048aMo12172C.mo12268t(title);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: lf2.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C43755b0.m137508a0(accessibilityLabel, title, (InterfaceC77038w) obj2);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18409b0.m45711a(new AbstractC72106j.d(title, EnumC72105i.f289076g, false, false, C18515R.drawable.icon__chevron_right, null, 44, null), C77028m.m241498f(companion, false, (Function1) objMo12199O2, i16, null), function0, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a3.mo12262r();
                interfaceC3048a2 = interfaceC3048a3;
            } else {
                interfaceC3048aMo12172C.mo12271u(1658738844);
                String value = (priceBreakDownSummary == null || (priceSummary = priceBreakDownSummary.getPriceSummary()) == null || (priceSummaryHeading = priceSummary.getPriceSummaryHeading()) == null || (lodgingEnrichedMessage = priceSummaryHeading.getLodgingEnrichedMessage()) == null) ? null : lodgingEnrichedMessage.getValue();
                if (value == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C18409b0.m45711a(new AbstractC72106j.d(value, EnumC72105i.f289076g, false, false, C18515R.drawable.icon__chevron_right, null, 44, null), null, function0, false, interfaceC3048a2, AbstractC72106j.d.f289106l, 10);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lf2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C43755b0.m137510b0(ratePlan, function1, z15, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m137504X(final InterfaceC74590v interfaceC74590v, final String str, PriceDetailsData priceDetailsData, C20520z c20520z, Offer offer, Offer.PriceBreakDownSummary priceBreakDownSummary, boolean z14, RatePlan ratePlan, Function1 function1) {
        PriceSummary priceSummary;
        PriceSummary.PriceSummaryHeading priceSummaryHeading;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        PricePresentationDialog pricePresentationDialog;
        PricePresentationDialog.Toolbar toolbar;
        LodgingDialogToolbar lodgingDialogToolbar;
        LodgingDialogToolbar.Icon icon;
        Icon icon2;
        InterfaceC74590v.a.m234672f(interfaceC74590v, "price_details.selected", null, null, C41076s.m123584f(TuplesKt.m122991a("event.action_location", "Sticky footer")), 6, null);
        C34279e9.m102010q(interfaceC74590v, str, false);
        String value = null;
        if (priceDetailsData != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "price_details.presented", null, null, C41076s.m123584f(TuplesKt.m122991a("event.action_location", "Sticky footer")), 6, null);
            String priceLinkTitle = priceDetailsData.getPriceLinkTitle();
            Offer.PricePresentationDialog pricePresentationDialog2 = offer.getPricePresentationDialog();
            if (pricePresentationDialog2 != null && (pricePresentationDialog = pricePresentationDialog2.getPricePresentationDialog()) != null && (toolbar = pricePresentationDialog.getToolbar()) != null && (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) != null && (icon = lodgingDialogToolbar.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
                value = icon2.getDescription();
            }
            c20520z.m59848h(new FullScreenDialogData(priceLinkTitle, null, null, null, null, new Function0() { // from class: lf2.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C43755b0.m137505Y(interfaceC74590v, str);
                }
            }, C76975c.m241306c(-1729627736, true, new d(priceDetailsData, z14, interfaceC74590v, ratePlan, function1, c20520z, str)), 0, value, 158, null));
        } else {
            if (priceBreakDownSummary != null && (priceSummary = priceBreakDownSummary.getPriceSummary()) != null && (priceSummaryHeading = priceSummary.getPriceSummaryHeading()) != null && (lodgingEnrichedMessage = priceSummaryHeading.getLodgingEnrichedMessage()) != null) {
                value = lodgingEnrichedMessage.getValue();
            }
            c20520z.m59848h(new FullScreenDialogData(value, null, null, null, null, new Function0() { // from class: lf2.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C43755b0.m137506Z(interfaceC74590v, str);
                }
            }, C76975c.m241306c(563109041, true, new e(ratePlan, function1, interfaceC74590v, c20520z, str)), 0, null, 414, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m137505Y(InterfaceC74590v interfaceC74590v, String str) {
        C34279e9.m102011r(interfaceC74590v, str, false, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m137506Z(InterfaceC74590v interfaceC74590v, String str) {
        C34279e9.m102011r(interfaceC74590v, str, false, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m137508a0(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m137510b0(RatePlan ratePlan, Function1 function1, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m137503W(ratePlan, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d6  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137512c0(androidx.compose.p019ui.Modifier r21, final sy.RatePlan r22, boolean r23, final boolean r24, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43755b0.m137512c0(androidx.compose.ui.Modifier, sy.qt, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d0 */
    public static final Unit m137514d0(Modifier modifier, RatePlan ratePlan, boolean z14, boolean z15, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m137512c0(modifier, ratePlan, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m137516e0(boolean z14, final boolean z15, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1136406677);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1136406677, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.VisibilityWrapper (BottomBar.kt:421)");
            }
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(-2033473679);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AnimatedVisibility");
                interfaceC3048aMo12172C.mo12271u(-2005252594);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function1() { // from class: lf2.a0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(C43755b0.m137518f0(((Integer) obj).intValue()));
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                AbstractC1840u abstractC1840uM6493G = C1836s.m6493G(null, (Function1) objMo12199O, 1, null);
                interfaceC3048aMo12172C.mo12271u(-2005249618);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: lf2.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(C43755b0.m137520g0(((Integer) obj).intValue()));
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                z16 = z14;
                C1811f.m6367g(z16, modifierM15206a, abstractC1840uM6493G, C1836s.m6499M(null, (Function1) objMo12199O2, 1, null), null, C76975c.m241308e(1398451586, true, new f(function2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 200112, 16);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                z16 = z14;
                interfaceC3048aMo12172C.mo12271u(-2033120031);
                function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 6) & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lf2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43755b0.m137522h0(z16, z15, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m137522h0(boolean z14, boolean z15, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m137516e0(z14, z15, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final String m137534n0(BottomBarQuery.PropertyOffers propertyOffers) {
        BottomBarQuery.StickyButton stickyButton;
        BottomBarQuery.StickyBar stickyBar = propertyOffers.getStickyBar();
        String text = (stickyBar == null || (stickyButton = stickyBar.getStickyButton()) == null) ? null : stickyButton.getText();
        return text == null ? "" : text;
    }

    /* renamed from: o0 */
    public static final boolean m137536o0(BottomBarQuery.PropertyOffers propertyOffers, boolean z14) {
        if (m137540q0(propertyOffers, z14)) {
            return false;
        }
        List<BottomBarQuery.CategorizedListing> listM197136a = propertyOffers.m197136a();
        if (listM197136a == null) {
            listM197136a = C41063f.m123527n();
        }
        return !listM197136a.isEmpty();
    }

    /* renamed from: p0 */
    public static final boolean m137538p0(BottomBarQuery.PropertyOffers propertyOffers, boolean z14) {
        List<BottomBarQuery.Unit> listM197142g;
        List<BottomBarQuery.CategorizedListing> listM197136a;
        return (z14 || (listM197142g = propertyOffers.m197142g()) == null || listM197142g.isEmpty() || ((listM197136a = propertyOffers.m197136a()) != null && !listM197136a.isEmpty())) ? false : true;
    }

    /* renamed from: q0 */
    public static final boolean m137540q0(BottomBarQuery.PropertyOffers propertyOffers, boolean z14) {
        return propertyOffers.getSingleUnitOffer() != null || m137538p0(propertyOffers, z14);
    }

    /* renamed from: r0 */
    public static final String m137542r0(@NotNull BottomBarQuery.PropertyOffers propertyOffers) {
        BottomBarQuery.DisplayPrice displayPrice;
        DisplayPriceSummaryItem displayPriceSummaryItem;
        DisplayPriceSummaryItem.LeadPrice leadPrice;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        BottomBarQuery.PropertyPrice propertyPrice;
        PropertyPrice propertyPrice2;
        List<PropertyPrice.DisplayMessage> listM221057c;
        DisplayPrice.Price price;
        Intrinsics.checkNotNullParameter(propertyOffers, "<this>");
        BottomBarQuery.StickyBar stickyBar = propertyOffers.getStickyBar();
        if (stickyBar != null && (propertyPrice = stickyBar.getPropertyPrice()) != null && (propertyPrice2 = propertyPrice.getPropertyPrice()) != null && (listM221057c = propertyPrice2.m221057c()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM221057c.iterator();
            while (it.hasNext()) {
                List<PriceDisplayMessage.LineItem> listM208341b = ((PropertyPrice.DisplayMessage) it.next()).getPriceDisplayMessage().m208341b();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it4 = listM208341b.iterator();
                while (it4.hasNext()) {
                    DisplayPrice displayPrice2 = ((PriceDisplayMessage.LineItem) it4.next()).getDisplayPrice();
                    String formatted = (displayPrice2 == null || (price = displayPrice2.getPrice()) == null) ? null : price.getFormatted();
                    if (formatted != null) {
                        arrayList2.add(formatted);
                    }
                }
                C41068k.m123544E(arrayList, arrayList2);
            }
            String str = (String) CollectionsKt.firstOrNull(arrayList);
            if (str != null) {
                return str;
            }
        }
        BottomBarQuery.SingleUnitOffer singleUnitOffer = propertyOffers.getSingleUnitOffer();
        if (singleUnitOffer == null || (displayPrice = singleUnitOffer.getDisplayPrice()) == null || (displayPriceSummaryItem = displayPrice.getDisplayPriceSummaryItem()) == null || (leadPrice = displayPriceSummaryItem.getLeadPrice()) == null || (lodgingEnrichedMessage = leadPrice.getLodgingEnrichedMessage()) == null) {
            return null;
        }
        return lodgingEnrichedMessage.getValue();
    }

    /* renamed from: s0 */
    public static final String m137544s0(BottomBarQuery.SingleUnitOffer singleUnitOffer) {
        List<PropertyPrice.DisplayMessage> listM221057c;
        PriceDisplayMessage.LineItem lineItem;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        Object next;
        PropertyPrice.DisplayMessage displayMessage;
        List<PropertyPrice.PriceMessaging> listM221061g;
        PropertyPrice.PriceMessaging priceMessaging;
        LodgingEnrichedMessage lodgingEnrichedMessage2;
        List<BottomBarQuery.RatePlan> listM197150b;
        BottomBarQuery.RatePlan ratePlan;
        RatePlan ratePlan2;
        List<RatePlan.PriceDetail> listM221648q;
        RatePlan.PriceDetail priceDetail;
        Offer offer;
        Offer.Price price;
        String value = null;
        PropertyPrice propertyPrice = (singleUnitOffer == null || (listM197150b = singleUnitOffer.m197150b()) == null || (ratePlan = (BottomBarQuery.RatePlan) CollectionsKt.firstOrNull(listM197150b)) == null || (ratePlan2 = ratePlan.getRatePlan()) == null || (listM221648q = ratePlan2.m221648q()) == null || (priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(listM221648q)) == null || (offer = priceDetail.getOffer()) == null || (price = offer.getPrice()) == null) ? null : price.getPropertyPrice();
        if (propertyPrice != null && (listM221061g = propertyPrice.m221061g()) != null && (!listM221061g.isEmpty())) {
            List<PropertyPrice.PriceMessaging> listM221061g2 = propertyPrice.m221061g();
            if (listM221061g2 == null || (priceMessaging = (PropertyPrice.PriceMessaging) CollectionsKt.firstOrNull(listM221061g2)) == null || (lodgingEnrichedMessage2 = priceMessaging.getLodgingEnrichedMessage()) == null) {
                return null;
            }
            return lodgingEnrichedMessage2.getValue();
        }
        if (propertyPrice == null || (listM221057c = propertyPrice.m221057c()) == null || !(!listM221057c.isEmpty())) {
            return "";
        }
        List<PropertyPrice.DisplayMessage> listM221057c2 = propertyPrice.m221057c();
        PriceDisplayMessage priceDisplayMessage = (listM221057c2 == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c2)) == null) ? null : displayMessage.getPriceDisplayMessage();
        if (priceDisplayMessage == null || (listM208341b = priceDisplayMessage.m208341b()) == null) {
            lineItem = null;
        } else {
            Iterator<T> it = listM208341b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((PriceDisplayMessage.LineItem) next).getLodgingEnrichedMessage() != null) {
                    break;
                }
            }
            lineItem = (PriceDisplayMessage.LineItem) next;
        }
        if (lineItem != null && (lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage()) != null) {
            value = lodgingEnrichedMessage.getValue();
        }
        return value == null ? "" : value;
    }

    /* renamed from: t0 */
    public static final String m137546t0(BottomBarQuery.PropertyOffers propertyOffers) {
        BottomBarQuery.PropertyPrice propertyPrice;
        PropertyPrice propertyPrice2;
        List<PropertyPrice.DisplayMessage> listM221057c;
        LodgingEnrichedMessage lodgingEnrichedMessage;
        BottomBarQuery.StickyBar stickyBar = propertyOffers.getStickyBar();
        if (stickyBar != null && (propertyPrice = stickyBar.getPropertyPrice()) != null && (propertyPrice2 = propertyPrice.getPropertyPrice()) != null && (listM221057c = propertyPrice2.m221057c()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM221057c.iterator();
            while (it.hasNext()) {
                List<PriceDisplayMessage.LineItem> listM208341b = ((PropertyPrice.DisplayMessage) it.next()).getPriceDisplayMessage().m208341b();
                ArrayList arrayList2 = new ArrayList();
                for (PriceDisplayMessage.LineItem lineItem : listM208341b) {
                    String value = null;
                    if (lineItem.getLodgingEnrichedMessage() != null) {
                        EnumC43753a1.Companion companion = EnumC43753a1.INSTANCE;
                        LodgingEnrichedMessage lodgingEnrichedMessage2 = lineItem.getLodgingEnrichedMessage();
                        int i14 = g.f175351b[companion.m137469a(lodgingEnrichedMessage2 != null ? lodgingEnrichedMessage2.getState() : null).ordinal()];
                        if (i14 != 1 && i14 != 2 && (lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage()) != null) {
                            value = lodgingEnrichedMessage.getValue();
                        }
                    }
                    if (value != null) {
                        arrayList2.add(value);
                    }
                }
                C41068k.m123544E(arrayList, arrayList2);
            }
            String str = (String) CollectionsKt.firstOrNull(arrayList);
            if (str != null) {
                return str;
            }
        }
        return m137544s0(propertyOffers.getSingleUnitOffer());
    }

    /* renamed from: u0 */
    public static final RatePlan m137548u0(BottomBarQuery.PropertyOffers propertyOffers, boolean z14) {
        BottomBarQuery.Unit unit;
        List<BottomBarQuery.RatePlan1> listM197160b;
        BottomBarQuery.RatePlan1 ratePlan1;
        List<BottomBarQuery.RatePlan> listM197150b;
        BottomBarQuery.RatePlan ratePlan;
        BottomBarQuery.SingleUnitOffer singleUnitOffer = propertyOffers.getSingleUnitOffer();
        RatePlan ratePlan2 = (singleUnitOffer == null || (listM197150b = singleUnitOffer.m197150b()) == null || (ratePlan = (BottomBarQuery.RatePlan) CollectionsKt.firstOrNull(listM197150b)) == null) ? null : ratePlan.getRatePlan();
        if (z14 || ratePlan2 != null) {
            return ratePlan2;
        }
        List<BottomBarQuery.Unit> listM197142g = propertyOffers.m197142g();
        if (listM197142g == null || (unit = (BottomBarQuery.Unit) CollectionsKt.firstOrNull(listM197142g)) == null || (listM197160b = unit.m197160b()) == null || (ratePlan1 = (BottomBarQuery.RatePlan1) CollectionsKt.firstOrNull(listM197160b)) == null) {
            return null;
        }
        return ratePlan1.getRatePlan();
    }

    /* renamed from: v0 */
    public static final SelectedDates m137550v0(BottomBarQuery.PropertyOffers propertyOffers) {
        RatePlan.ReserveCallToAction reserveCallToAction;
        BottomBarQuery.Unit unit;
        List<BottomBarQuery.RatePlan1> listM197160b;
        BottomBarQuery.RatePlan1 ratePlan1;
        RatePlan ratePlan;
        ArrayList arrayList;
        ArrayList arrayList2;
        LodgingTextInput lodgingTextInput;
        LodgingTextInput lodgingTextInput2;
        LodgingForm lodgingForm;
        List<LodgingForm.Input> listM221275a;
        LodgingForm lodgingForm2;
        List<LodgingForm.Input> listM221275a2;
        List<BottomBarQuery.RatePlan> listM197150b;
        BottomBarQuery.RatePlan ratePlan2;
        RatePlan ratePlan3;
        BottomBarQuery.SingleUnitOffer singleUnitOffer = propertyOffers.getSingleUnitOffer();
        String value = null;
        if (singleUnitOffer == null || (listM197150b = singleUnitOffer.m197150b()) == null || (ratePlan2 = (BottomBarQuery.RatePlan) CollectionsKt.firstOrNull(listM197150b)) == null || (ratePlan3 = ratePlan2.getRatePlan()) == null || (reserveCallToAction = ratePlan3.getReserveCallToAction()) == null) {
            List<BottomBarQuery.Unit> listM197142g = propertyOffers.m197142g();
            reserveCallToAction = (listM197142g == null || (unit = (BottomBarQuery.Unit) CollectionsKt.firstOrNull(listM197142g)) == null || (listM197160b = unit.m197160b()) == null || (ratePlan1 = (BottomBarQuery.RatePlan1) CollectionsKt.firstOrNull(listM197160b)) == null || (ratePlan = ratePlan1.getRatePlan()) == null) ? null : ratePlan.getReserveCallToAction();
        }
        if (reserveCallToAction == null || (lodgingForm2 = reserveCallToAction.getLodgingForm()) == null || (listM221275a2 = lodgingForm2.m221275a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listM221275a2) {
                LodgingTextInput lodgingTextInput3 = ((LodgingForm.Input) obj).getLodgingTextInput();
                if (Intrinsics.m123810e(lodgingTextInput3 != null ? lodgingTextInput3.getName() : null, "arrivalDate")) {
                    arrayList.add(obj);
                }
            }
        }
        if (reserveCallToAction == null || (lodgingForm = reserveCallToAction.getLodgingForm()) == null || (listM221275a = lodgingForm.m221275a()) == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (Object obj2 : listM221275a) {
                LodgingTextInput lodgingTextInput4 = ((LodgingForm.Input) obj2).getLodgingTextInput();
                if (Intrinsics.m123810e(lodgingTextInput4 != null ? lodgingTextInput4.getName() : null, "departureDate")) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty() || arrayList2 == null || arrayList2.isEmpty()) {
            return null;
        }
        LodgingForm.Input input = (LodgingForm.Input) CollectionsKt.firstOrNull(arrayList);
        String value2 = (input == null || (lodgingTextInput2 = input.getLodgingTextInput()) == null) ? null : lodgingTextInput2.getValue();
        if (value2 == null) {
            value2 = "";
        }
        LodgingForm.Input input2 = (LodgingForm.Input) CollectionsKt.firstOrNull(arrayList2);
        if (input2 != null && (lodgingTextInput = input2.getLodgingTextInput()) != null) {
            value = lodgingTextInput.getValue();
        }
        return new SelectedDates(value2, value != null ? value : "");
    }

    /* renamed from: w0 */
    public static final String m137552w0(BottomBarQuery.PropertyOffers propertyOffers) {
        BottomBarQuery.StickyBar stickyBar;
        BottomBarQuery.PropertyPrice propertyPrice;
        PropertyPrice propertyPrice2;
        List<PropertyPrice.DisplayMessage> listM221057c;
        if (propertyOffers == null || propertyOffers.getSingleUnitOffer() == null || (stickyBar = propertyOffers.getStickyBar()) == null || (propertyPrice = stickyBar.getPropertyPrice()) == null || (propertyPrice2 = propertyPrice.getPropertyPrice()) == null || (listM221057c = propertyPrice2.m221057c()) == null) {
            return null;
        }
        Iterator<T> it = listM221057c.iterator();
        while (true) {
            String value = null;
            while (it.hasNext()) {
                for (PriceDisplayMessage.LineItem lineItem : ((PropertyPrice.DisplayMessage) it.next()).getPriceDisplayMessage().m208341b()) {
                    EnumC43753a1.Companion companion = EnumC43753a1.INSTANCE;
                    LodgingEnrichedMessage lodgingEnrichedMessage = lineItem.getLodgingEnrichedMessage();
                    int i14 = g.f175351b[companion.m137469a(lodgingEnrichedMessage != null ? lodgingEnrichedMessage.getState() : null).ordinal()];
                    if (i14 == 1 || i14 == 2) {
                        LodgingEnrichedMessage lodgingEnrichedMessage2 = lineItem.getLodgingEnrichedMessage();
                        if (lodgingEnrichedMessage2 != null) {
                            value = lodgingEnrichedMessage2.getValue();
                        }
                    }
                }
            }
            return value;
        }
    }

    /* renamed from: x0 */
    public static final void m137554x0(InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, StickyBarPresented.INSTANCE.m187140a(Event.INSTANCE.m187138a().m187137a(), new Experience("Product Details", null, 2, null)).m187139a(), null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137555y(final java.lang.String r44, final java.lang.String r45, @org.jetbrains.annotations.NotNull final java.lang.String r46, final sy.RatePlan r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r49, androidx.compose.p019ui.Modifier r50, boolean r51, java.lang.String r52, boolean r53, final boolean r54, kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b, kotlin.Unit> r55, lf2.SelectedDates r56, boolean r57, boolean r58, boolean r59, zb2.PricingCoachMarkTnlFields r60, @org.jetbrains.annotations.NotNull final kotlin.EnumC73855f r61, final p556qy.BottomBarQuery.PropertyPrice r62, androidx.compose.runtime.InterfaceC3048a r63, final int r64, final int r65, final int r66) {
        /*
            Method dump skipped, instructions count: 1707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43755b0.m137555y(java.lang.String, java.lang.String, java.lang.String, sy.qt, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, lf2.d1, boolean, boolean, boolean, zb2.i0, tp1.f, qy.c$j, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011b  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137556z(@org.jetbrains.annotations.NotNull final java.lang.String r45, final p556qy.BottomBarQuery.Data r46, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b, kotlin.Unit> r48, androidx.compose.p019ui.Modifier r49, boolean r50, boolean r51, lf2.BottomBarInputConfig r52, lr1.InterfaceC45099b r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43755b0.m137556z(java.lang.String, qy.c$d, ma.w0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, lf2.c, lr1.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final int m137518f0(int i14) {
        return i14;
    }

    /* renamed from: g0 */
    public static final int m137520g0(int i14) {
        return i14;
    }
}
