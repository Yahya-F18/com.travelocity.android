package wb2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20316m;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.n22;
import md0.r22;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p363jy.CreatePriceTrackingMutation;
import p363jy.DisableSubscriptionMutation;
import p363jy.PriceTrackingHeaderQuery;
import p363jy.UpdateSubscriptionMutation;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import vb2.LodgingPriceAlertsState;
import vj0.InterfaceC77835d;
import xb2.StringResInt;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yb2.LodgingPriceAlertInfoSignal;

/* compiled from: LodgingPriceAlertsViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0011J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b!\u0010\u001bJT\u0010)\u001a\u00020\u000f2\u0016\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\"2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$2\u0006\u0010'\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0004\b)\u0010*J.\u0010+\u001a\u00020\u000f2\b\u0010'\u001a\u0004\u0018\u00010\r2\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u0018H\u0082@¢\u0006\u0004\b-\u0010.J4\u00100\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010 \u001a\u00020\u0018H\u0082@¢\u0006\u0004\b0\u00101J\u001e\u00104\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020$H\u0082@¢\u0006\u0004\b4\u00105J\u001e\u00107\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002060$H\u0082@¢\u0006\u0004\b7\u00105J\u001e\u00109\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002080$H\u0082@¢\u0006\u0004\b9\u00105J\u001e\u0010;\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002020:H\u0082@¢\u0006\u0004\b;\u0010<J\u001e\u0010=\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002060:H\u0082@¢\u0006\u0004\b=\u0010<J\u001e\u0010>\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u0002080:H\u0082@¢\u0006\u0004\b>\u0010<JD\u0010E\u001a\u00020\u000f2\b\u0010?\u001a\u0004\u0018\u00010\u00182\b\u0010(\u001a\u0004\u0018\u00010\r2\b\u0010A\u001a\u0004\u0018\u00010@2\u0014\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010C0BH\u0082@¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00182\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bG\u0010HJ\u001e\u0010J\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020I0$H\u0082@¢\u0006\u0004\bJ\u00105J\u001e\u0010K\u001a\u00020\u000f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020I0:H\u0082@¢\u0006\u0004\bK\u0010<J0\u0010O\u001a\u00020\u000f\"\u0004\b\u0000\u0010L2\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000M2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0004\bO\u0010PJ\u001c\u0010Q\u001a\u00020\u000f2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0004\bQ\u0010RJ\u0015\u0010T\u001a\u00020\u000f*\u0004\u0018\u00010SH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\bV\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010[R\"\u0010_\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0$0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R(\u0010e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010%0$0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\r0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR \u0010o\u001a\b\u0012\u0004\u0012\u00020\r0j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001c\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010^R\"\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bs\u0010b\u001a\u0004\bt\u0010dR4\u0010~\u001a\u0014\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020\u000f0v8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010hR\u001d\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010hR\u001d\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010hR\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u001e\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010hR\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0083\u0001R \u0010\u008c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010h¨\u0006\u008d\u0001"}, m122960d2 = {"Lwb2/q;", "Lwb2/l;", "Landroidx/lifecycle/d1;", "Luz2/n;", "sharedUIRepo", "Lmd0/u40;", "contextInput", "Lvj0/d;", "signalProvider", "Lxv3/k0;", "dispatcher", "<init>", "(Luz2/n;Lmd0/u40;Lvj0/d;Lxv3/k0;)V", "", "propertyId", "", "E1", "(Ljava/lang/String;)V", "Lmd0/w23;", "searchCriteriaInput", "N0", "(Lmd0/w23;)V", PhoneLaunchActivity.TAG, "()V", "", "freshInstall", "X", "(Z)V", "onClick", "V0", "newPropertyId", "U2", "isFromDeeplink", "T3", "Lkotlin/Pair;", C20316m.f69555g, "Luz2/d;", "Lvb2/k1;", "state", "currentPrice", "subscriptionId", "R3", "(Lkotlin/Pair;Luz2/d;Ljava/lang/String;Ljava/lang/String;Lmd0/w23;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m4", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P3", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anchorPrice", "O3", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljy/d$b;", ReqResponseLog.KEY_RESPONSE, "h4", "(Luz2/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljy/b$b;", "g4", "Ljy/a$c;", "f4", "Luz2/d$c;", "c4", "(Luz2/d$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W3", "U3", "isSuccessful", "Lmd0/r22;", "mutationType", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "i4", "(Ljava/lang/Boolean;Ljava/lang/String;Lmd0/r22;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S3", "(Lmd0/r22;)Z", "Ljy/c$b;", "e4", "Z3", "T", "Luz2/d$a;", "data", "X3", "(Luz2/d$a;Lvb2/k1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a4", "(Lvb2/k1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/b2;", "j4", "(Lxv3/b2;)V", "l4", "d", "Luz2/n;", "e", "Lmd0/u40;", "Lxv3/k0;", "Law3/e0;", "g", "Law3/e0;", "_lodgingPriceAlertsState", "Law3/s0;", "h", "Law3/s0;", "v2", "()Law3/s0;", "lodgingPriceAlertsState", "Law3/d0;", "i", "Law3/d0;", "_hotelCurrentPrice", "Law3/i0;", "j", "Law3/i0;", "M1", "()Law3/i0;", "hotelCurrentPrice", "Lxb2/b;", "k", "_toastResourceIdState", "l", "R0", "toastResourceIdState", "Lkotlin/Function2;", "Lmd0/n22;", "m", "Lkotlin/jvm/functions/Function2;", "Q3", "()Lkotlin/jvm/functions/Function2;", "X0", "(Lkotlin/jvm/functions/Function2;)V", "toastAnalyticsCompletion", "n", "o", "p", "q", "Lxv3/b2;", "fetchingJob", "r", "deeplinkNavigationJob", "s", "triggerDeeplinkNavigation", "t", "updateSubscriptionJob", "u", "triggerUpdateSubscription", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wb2.q */
/* loaded from: classes19.dex */
public final class C79137q extends AbstractC4086d1 implements InterfaceC79132l {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<LodgingPriceAlertsState>> _lodgingPriceAlertsState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<LodgingPriceAlertsState>> lodgingPriceAlertsState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> _hotelCurrentPrice;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<String> hotelCurrentPrice;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<StringResInt> _toastResourceIdState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<StringResInt> toastResourceIdState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Function2<? super r22, ? super n22, Unit> toastAnalyticsCompletion;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> propertyId;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<PropertySearchCriteriaInput> searchCriteriaInput;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<String> subscriptionId;

    /* renamed from: q, reason: from kotlin metadata */
    public InterfaceC84046b2 fetchingJob;

    /* renamed from: r, reason: from kotlin metadata */
    public InterfaceC84046b2 deeplinkNavigationJob;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Unit> triggerDeeplinkNavigation;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC84046b2 updateSubscriptionJob;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5595d0<Unit> triggerUpdateSubscription;

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {311, 319}, m123677m = "createSubscription")
    /* renamed from: wb2.q$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f325858d;

        /* renamed from: e */
        public boolean f325859e;

        /* renamed from: f */
        public /* synthetic */ Object f325860f;

        /* renamed from: h */
        public int f325862h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325860f = obj;
            this.f325862h |= Integer.MIN_VALUE;
            return C79137q.this.m249474O3(null, null, null, false, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb2.q$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ boolean f325863d;

        /* renamed from: e */
        public final /* synthetic */ C79137q f325864e;

        /* compiled from: LodgingPriceAlertsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$createSubscription$2", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {321, 323}, m123677m = "emit")
        /* renamed from: wb2.q$b$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f325865d;

            /* renamed from: e */
            public Object f325866e;

            /* renamed from: f */
            public /* synthetic */ Object f325867f;

            /* renamed from: g */
            public final /* synthetic */ b<T> f325868g;

            /* renamed from: h */
            public int f325869h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f325868g = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f325867f = obj;
                this.f325869h |= Integer.MIN_VALUE;
                return this.f325868g.emit(null, this);
            }
        }

        public b(boolean z14, C79137q c79137q) {
            this.f325863d = z14;
            this.f325864e = c79137q;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            if (r6.m249487f4(r7, r0) == r1) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(uz2.AbstractC76863d<p363jy.CreatePriceTrackingMutation.Data> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof wb2.C79137q.b.a
                if (r0 == 0) goto L13
                r0 = r8
                wb2.q$b$a r0 = (wb2.C79137q.b.a) r0
                int r1 = r0.f325869h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f325869h = r1
                goto L18
            L13:
                wb2.q$b$a r0 = new wb2.q$b$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f325867f
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f325869h
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L42
                if (r2 == r4) goto L35
                if (r2 != r3) goto L2d
                kotlin.ResultKt.m122984b(r8)
                goto L6b
            L2d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L35:
                java.lang.Object r6 = r0.f325866e
                r7 = r6
                uz2.d r7 = (uz2.AbstractC76863d) r7
                java.lang.Object r6 = r0.f325865d
                wb2.q$b r6 = (wb2.C79137q.b) r6
                kotlin.ResultKt.m122984b(r8)
                goto L5c
            L42:
                kotlin.ResultKt.m122984b(r8)
                boolean r8 = r6.f325863d
                if (r8 == 0) goto L5c
                wb2.q r8 = r6.f325864e
                aw3.d0 r8 = wb2.C79137q.m249443A3(r8)
                r0.f325865d = r6
                r0.f325866e = r7
                r0.f325869h = r4
                java.lang.Object r8 = r8.emit(r5, r0)
                if (r8 != r1) goto L5c
                goto L6a
            L5c:
                wb2.q r6 = r6.f325864e
                r0.f325865d = r5
                r0.f325866e = r5
                r0.f325869h = r3
                java.lang.Object r6 = wb2.C79137q.m249452J3(r6, r7, r0)
                if (r6 != r1) goto L6b
            L6a:
                return r1
            L6b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.b.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {290, 296}, m123677m = "disableSubscription")
    /* renamed from: wb2.q$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f325870d;

        /* renamed from: e */
        public boolean f325871e;

        /* renamed from: f */
        public /* synthetic */ Object f325872f;

        /* renamed from: h */
        public int f325874h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325872f = obj;
            this.f325874h |= Integer.MIN_VALUE;
            return C79137q.this.m249475P3(false, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb2.q$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ boolean f325875d;

        /* renamed from: e */
        public final /* synthetic */ C79137q f325876e;

        /* compiled from: LodgingPriceAlertsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$disableSubscription$2$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {298, 300}, m123677m = "emit")
        /* renamed from: wb2.q$d$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f325877d;

            /* renamed from: e */
            public Object f325878e;

            /* renamed from: f */
            public /* synthetic */ Object f325879f;

            /* renamed from: g */
            public final /* synthetic */ d<T> f325880g;

            /* renamed from: h */
            public int f325881h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f325880g = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f325879f = obj;
                this.f325881h |= Integer.MIN_VALUE;
                return this.f325880g.emit(null, this);
            }
        }

        public d(boolean z14, C79137q c79137q) {
            this.f325875d = z14;
            this.f325876e = c79137q;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            if (r6.m249488g4(r7, r0) == r1) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(uz2.AbstractC76863d<p363jy.DisableSubscriptionMutation.Data> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof wb2.C79137q.d.a
                if (r0 == 0) goto L13
                r0 = r8
                wb2.q$d$a r0 = (wb2.C79137q.d.a) r0
                int r1 = r0.f325881h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f325881h = r1
                goto L18
            L13:
                wb2.q$d$a r0 = new wb2.q$d$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f325879f
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f325881h
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L42
                if (r2 == r4) goto L35
                if (r2 != r3) goto L2d
                kotlin.ResultKt.m122984b(r8)
                goto L6b
            L2d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L35:
                java.lang.Object r6 = r0.f325878e
                r7 = r6
                uz2.d r7 = (uz2.AbstractC76863d) r7
                java.lang.Object r6 = r0.f325877d
                wb2.q$d r6 = (wb2.C79137q.d) r6
                kotlin.ResultKt.m122984b(r8)
                goto L5c
            L42:
                kotlin.ResultKt.m122984b(r8)
                boolean r8 = r6.f325875d
                if (r8 == 0) goto L5c
                wb2.q r8 = r6.f325876e
                aw3.d0 r8 = wb2.C79137q.m249443A3(r8)
                r0.f325877d = r6
                r0.f325878e = r7
                r0.f325881h = r4
                java.lang.Object r8 = r8.emit(r5, r0)
                if (r8 != r1) goto L5c
                goto L6a
            L5c:
                wb2.q r6 = r6.f325876e
                r0.f325877d = r5
                r0.f325878e = r5
                r0.f325881h = r3
                java.lang.Object r6 = wb2.C79137q.m249453K3(r6, r7, r0)
                if (r6 != r1) goto L6b
            L6a:
                return r1
            L6b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.d.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {237, 238}, m123677m = "handleUpdateSubscription")
    /* renamed from: wb2.q$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f325882d;

        /* renamed from: e */
        public /* synthetic */ Object f325883e;

        /* renamed from: g */
        public int f325885g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325883e = obj;
            this.f325885g |= Integer.MIN_VALUE;
            return C79137q.this.m249477R3(null, null, null, null, null, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onClick$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {193}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325886d;

        /* renamed from: f */
        public final /* synthetic */ boolean f325888f;

        /* compiled from: LodgingPriceAlertsViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "propertyId", "anchorPrice", "Lmd0/w23;", "searchCriteriaInput", "", "<anonymous>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/w23;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onClick$1$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {188, 190}, m123677m = "invokeSuspend")
        /* renamed from: wb2.q$f$a */
        public static final class a extends SuspendLambda implements Function4<String, String, PropertySearchCriteriaInput, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f325889d;

            /* renamed from: e */
            public /* synthetic */ Object f325890e;

            /* renamed from: f */
            public /* synthetic */ Object f325891f;

            /* renamed from: g */
            public /* synthetic */ Object f325892g;

            /* renamed from: h */
            public final /* synthetic */ C79137q f325893h;

            /* renamed from: i */
            public final /* synthetic */ boolean f325894i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C79137q c79137q, boolean z14, Continuation<? super a> continuation) {
                super(4, continuation);
                this.f325893h = c79137q;
                this.f325894i = z14;
            }

            /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
            
                if (r11.m249475P3(r2, r10) == r0) goto L27;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
            
                if (r4.m249474O3(r5, r6, r7, r8, r10) == r0) goto L27;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f325889d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L17:
                    kotlin.ResultKt.m122984b(r11)
                    goto L7e
                L1b:
                    kotlin.ResultKt.m122984b(r11)
                    java.lang.Object r11 = r10.f325890e
                    r5 = r11
                    java.lang.String r5 = (java.lang.String) r5
                    java.lang.Object r11 = r10.f325891f
                    r6 = r11
                    java.lang.String r6 = (java.lang.String) r6
                    java.lang.Object r11 = r10.f325892g
                    r7 = r11
                    md0.w23 r7 = (md0.PropertySearchCriteriaInput) r7
                    wb2.q r11 = r10.f325893h
                    aw3.e0 r11 = wb2.C79137q.m249446D3(r11)
                    java.lang.Object r11 = r11.getValue()
                    uz2.d r11 = (uz2.AbstractC76863d) r11
                    java.lang.Object r11 = r11.mo240752a()
                    vb2.k1 r11 = (vb2.LodgingPriceAlertsState) r11
                    if (r5 == 0) goto L7e
                    boolean r1 = kotlin.text.StringsKt.m130339n0(r5)
                    r1 = r1 ^ r3
                    if (r1 != r3) goto L7e
                    boolean r1 = kotlin.text.StringsKt.m130339n0(r6)
                    if (r1 != 0) goto L7e
                    r1 = 0
                    if (r11 == 0) goto L56
                    md0.p32 r11 = r11.getSubscriptionStatusType()
                    goto L57
                L56:
                    r11 = r1
                L57:
                    md0.p32 r4 = md0.p32.f197466g
                    if (r11 != r4) goto L6c
                    wb2.q r11 = r10.f325893h
                    boolean r2 = r10.f325894i
                    r10.f325890e = r1
                    r10.f325891f = r1
                    r10.f325889d = r3
                    java.lang.Object r10 = wb2.C79137q.m249468u3(r11, r2, r10)
                    if (r10 != r0) goto L7e
                    goto L7d
                L6c:
                    wb2.q r4 = r10.f325893h
                    boolean r8 = r10.f325894i
                    r10.f325890e = r1
                    r10.f325891f = r1
                    r10.f325889d = r2
                    r9 = r10
                    java.lang.Object r10 = wb2.C79137q.m249467t3(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L7e
                L7d:
                    return r0
                L7e:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function4
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(String str, String str2, PropertySearchCriteriaInput propertySearchCriteriaInput, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f325893h, this.f325894i, continuation);
                aVar.f325890e = str;
                aVar.f325891f = str2;
                aVar.f325892g = propertySearchCriteriaInput;
                return aVar.invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z14, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f325888f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C79137q.this.new f(this.f325888f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f325886d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25701n = C5608k.m25701n(C5608k.m25707t(C79137q.this.propertyId), C5608k.m25707t(C79137q.this.mo249434M1()), C79137q.this.searchCriteriaInput, new a(C79137q.this, this.f325888f, null));
                this.f325886d = 1;
                if (C5608k.m25653D(interfaceC5604iM25701n, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "trigger", "Luz2/d;", "Lvb2/k1;", "state", "", "currentPrice", "<anonymous>", "(VLcom/eg/shareduicore/services/EGResult;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onDeeplinkNavigation$2", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$g */
    public static final class g extends SuspendLambda implements Function4<Unit, AbstractC76863d<? extends LodgingPriceAlertsState>, String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325895d;

        /* renamed from: e */
        public /* synthetic */ Object f325896e;

        /* renamed from: f */
        public /* synthetic */ Object f325897f;

        /* renamed from: g */
        public /* synthetic */ Object f325898g;

        public g(Continuation<? super g> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f325895d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Unit unit = (Unit) this.f325896e;
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f325897f;
            String str = (String) this.f325898g;
            boolean z14 = (abstractC76863d instanceof AbstractC76863d.Success) && ((AbstractC76863d.Success) abstractC76863d).mo240752a() != null;
            if (unit != null && z14 && !StringsKt.m130339n0(str)) {
                C79137q.this.m249479T3(true);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, AbstractC76863d<LodgingPriceAlertsState> abstractC76863d, String str, Continuation<? super Unit> continuation) {
            g gVar = C79137q.this.new g(continuation);
            gVar.f325896e = unit;
            gVar.f325897f = abstractC76863d;
            gVar.f325898g = str;
            return gVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onDeeplinkNavigation$3", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {146}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325900d;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C79137q.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f325900d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C79137q.this.triggerDeeplinkNavigation;
                Unit unit = Unit.f159932a;
                this.f325900d = 1;
                if (interfaceC5595d0.emit(unit, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {467, 468}, m123677m = "onHeaderQuerySuccess")
    /* renamed from: wb2.q$i */
    public static final class i extends ContinuationImpl {

        /* renamed from: d */
        public Object f325902d;

        /* renamed from: e */
        public Object f325903e;

        /* renamed from: f */
        public Object f325904f;

        /* renamed from: g */
        public /* synthetic */ Object f325905g;

        /* renamed from: i */
        public int f325907i;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325905g = obj;
            this.f325907i |= Integer.MIN_VALUE;
            return C79137q.this.m249483Z3(null, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "propertyId", "Lmd0/w23;", "searchCriteriaInput", "", "<anonymous>", "(Ljava/lang/String;Lmd0/w23;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onLoad$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {165, DateTimeConstants.HOURS_PER_WEEK}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$j */
    public static final class j extends SuspendLambda implements Function3<String, PropertySearchCriteriaInput, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325908d;

        /* renamed from: e */
        public /* synthetic */ Object f325909e;

        /* renamed from: f */
        public /* synthetic */ Object f325910f;

        /* renamed from: h */
        public final /* synthetic */ boolean f325912h;

        /* compiled from: LodgingPriceAlertsViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: wb2.q$j$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C79137q f325913d;

            public a(C79137q c79137q) {
                this.f325913d = c79137q;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<PriceTrackingHeaderQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objM249486e4 = this.f325913d.m249486e4(abstractC76863d, continuation);
                return objM249486e4 == C23268a.m68194g() ? objM249486e4 : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z14, Continuation<? super j> continuation) {
            super(3, continuation);
            this.f325912h = z14;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
        
            if (r9.collect(r1, r8) != r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r8.f325908d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r9)
                goto L76
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1a:
                kotlin.ResultKt.m122984b(r9)
                goto L60
            L1e:
                kotlin.ResultKt.m122984b(r9)
                java.lang.Object r9 = r8.f325909e
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r1 = r8.f325910f
                md0.w23 r1 = (md0.PropertySearchCriteriaInput) r1
                if (r9 == 0) goto L76
                boolean r4 = kotlin.text.StringsKt.m130339n0(r9)
                r4 = r4 ^ r3
                if (r4 != r3) goto L76
                jy.c r4 = new jy.c
                wb2.q r5 = wb2.C79137q.this
                md0.u40 r5 = wb2.C79137q.m249469v3(r5)
                boolean r6 = r8.f325912h
                ma.w0$b r7 = ma.AbstractC46506w0.INSTANCE
                ma.w0$c r1 = r7.m146518b(r1)
                r4.<init>(r5, r6, r9, r1)
                wb2.q r9 = wb2.C79137q.this
                uz2.n r9 = wb2.C79137q.m249472y3(r9)
                uz2.j$a r1 = new uz2.j$a
                r1.<init>()
                uz2.j r1 = r1.m240781c()
                r5 = 0
                r8.f325909e = r5
                r8.f325908d = r3
                java.lang.Object r9 = r9.mo240795a(r4, r1, r8)
                if (r9 != r0) goto L60
                goto L75
            L60:
                aw3.i r9 = (aw3.InterfaceC5604i) r9
                aw3.i r9 = aw3.C5608k.m25686f(r9)
                wb2.q$j$a r1 = new wb2.q$j$a
                wb2.q r3 = wb2.C79137q.this
                r1.<init>(r3)
                r8.f325908d = r2
                java.lang.Object r8 = r9.collect(r1, r8)
                if (r8 != r0) goto L76
            L75:
                return r0
            L76:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Continuation<? super Unit> continuation) {
            j jVar = C79137q.this.new j(this.f325912h, continuation);
            jVar.f325909e = str;
            jVar.f325910f = propertySearchCriteriaInput;
            return jVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onResetState$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {278, 279, 280, 282, 283, 284}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325914d;

        /* renamed from: e */
        public final /* synthetic */ String f325915e;

        /* renamed from: f */
        public final /* synthetic */ C79137q f325916f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, C79137q c79137q, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f325915e = str;
            this.f325916f = c79137q;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f325915e, this.f325916f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
        
            if (r6.emit(null, r5) != r0) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f325914d
                java.lang.String r2 = ""
                r3 = 0
                switch(r1) {
                    case 0: goto L2f;
                    case 1: goto L2b;
                    case 2: goto L27;
                    case 3: goto L23;
                    case 4: goto L1e;
                    case 5: goto L19;
                    case 6: goto L14;
                    default: goto Lc;
                }
            Lc:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L14:
                kotlin.ResultKt.m122984b(r6)
                goto Lad
            L19:
                kotlin.ResultKt.m122984b(r6)
                goto L9d
            L1e:
                kotlin.ResultKt.m122984b(r6)
                goto L8d
            L23:
                kotlin.ResultKt.m122984b(r6)
                goto L7d
            L27:
                kotlin.ResultKt.m122984b(r6)
                goto L6d
            L2b:
                kotlin.ResultKt.m122984b(r6)
                goto L58
            L2f:
                kotlin.ResultKt.m122984b(r6)
                java.lang.String r6 = r5.f325915e
                wb2.q r1 = r5.f325916f
                aw3.d0 r1 = wb2.C79137q.m249470w3(r1)
                java.util.List r1 = r1.mo25609a()
                java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
                boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r1)
                if (r6 != 0) goto L7d
                wb2.q r6 = r5.f325916f
                aw3.d0 r6 = wb2.C79137q.m249445C3(r6)
                r1 = 1
                r5.f325914d = r1
                java.lang.Object r6 = r6.emit(r2, r5)
                if (r6 != r0) goto L58
                goto Lac
            L58:
                wb2.q r6 = r5.f325916f
                aw3.e0 r6 = wb2.C79137q.m249446D3(r6)
                uz2.d$b r1 = new uz2.d$b
                r4 = 2
                r1.<init>(r3, r3, r4, r3)
                r5.f325914d = r4
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L6d
                goto Lac
            L6d:
                wb2.q r6 = r5.f325916f
                aw3.d0 r6 = wb2.C79137q.m249470w3(r6)
                r1 = 3
                r5.f325914d = r1
                java.lang.Object r6 = r6.emit(r2, r5)
                if (r6 != r0) goto L7d
                goto Lac
            L7d:
                wb2.q r6 = r5.f325916f
                aw3.e0 r6 = wb2.C79137q.m249447E3(r6)
                r1 = 4
                r5.f325914d = r1
                java.lang.Object r6 = r6.emit(r3, r5)
                if (r6 != r0) goto L8d
                goto Lac
            L8d:
                wb2.q r6 = r5.f325916f
                aw3.d0 r6 = wb2.C79137q.m249471x3(r6)
                r1 = 5
                r5.f325914d = r1
                java.lang.Object r6 = r6.emit(r3, r5)
                if (r6 != r0) goto L9d
                goto Lac
            L9d:
                wb2.q r6 = r5.f325916f
                aw3.d0 r6 = wb2.C79137q.m249473z3(r6)
                r1 = 6
                r5.f325914d = r1
                java.lang.Object r5 = r6.emit(r3, r5)
                if (r5 != r0) goto Lad
            Lac:
                return r0
            Lad:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u000b\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0006H\n¢\u0006\u0004\b\u000b\u0010\f"}, m122960d2 = {"Lkotlin/Pair;", "", C20316m.f69555g, "Luz2/d;", "Lvb2/k1;", "state", "", "subscriptionId", "Lmd0/w23;", "searchCriteriaInput", "currentPrice", "<anonymous>", "(Lkotlin/Pair;Luz2/d;Ljava/lang/String;Lmd0/w23;Ljava/lang/String;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onUpdateSubscription$2", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {217}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$l */
    public static final class l extends SuspendLambda implements Function6<Pair<? extends Unit, ? extends Unit>, AbstractC76863d<? extends LodgingPriceAlertsState>, String, PropertySearchCriteriaInput, String, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325917d;

        /* renamed from: e */
        public /* synthetic */ Object f325918e;

        /* renamed from: f */
        public /* synthetic */ Object f325919f;

        /* renamed from: g */
        public /* synthetic */ Object f325920g;

        /* renamed from: h */
        public /* synthetic */ Object f325921h;

        /* renamed from: i */
        public /* synthetic */ Object f325922i;

        public l(Continuation<? super l> continuation) {
            super(6, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f325917d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Pair pair = (Pair) this.f325918e;
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f325919f;
                String str = (String) this.f325920g;
                PropertySearchCriteriaInput propertySearchCriteriaInput = (PropertySearchCriteriaInput) this.f325921h;
                String str2 = (String) this.f325922i;
                C79137q c79137q = C79137q.this;
                this.f325918e = null;
                this.f325919f = null;
                this.f325920g = null;
                this.f325921h = null;
                this.f325917d = 1;
                if (c79137q.m249477R3(pair, abstractC76863d, str2, str, propertySearchCriteriaInput, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object mo10115p(Pair<Unit, Unit> pair, AbstractC76863d<LodgingPriceAlertsState> abstractC76863d, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, String str2, Continuation<? super Unit> continuation) {
            l lVar = C79137q.this.new l(continuation);
            lVar.f325918e = pair;
            lVar.f325919f = abstractC76863d;
            lVar.f325920g = str;
            lVar.f325921h = propertySearchCriteriaInput;
            lVar.f325922i = str2;
            return lVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onUpdateSubscription$3", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {222, 223}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325924d;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C79137q.this.new m(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r5.emit(null, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f325924d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L42
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
                wb2.q r5 = wb2.C79137q.this
                aw3.d0 r5 = wb2.C79137q.m249444B3(r5)
                kotlin.Unit r1 = kotlin.Unit.f159932a
                r4.f325924d = r3
                java.lang.Object r5 = r5.emit(r1, r4)
                if (r5 != r0) goto L32
                goto L41
            L32:
                wb2.q r5 = wb2.C79137q.this
                aw3.d0 r5 = wb2.C79137q.m249443A3(r5)
                r4.f325924d = r2
                r1 = 0
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L42
            L41:
                return r0
            L42:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\n"}, m122960d2 = {"<anonymous>", "Lkotlin/Pair;", "", "updateSubscriptionTrigger", "deeplinkTrigger"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$onUpdateSubscription$triggerFlows$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$n */
    public static final class n extends SuspendLambda implements Function3<Unit, Unit, Continuation<? super Pair<? extends Unit, ? extends Unit>>, Object> {

        /* renamed from: d */
        public int f325926d;

        /* renamed from: e */
        public /* synthetic */ Object f325927e;

        /* renamed from: f */
        public /* synthetic */ Object f325928f;

        public n(Continuation<? super n> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f325926d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return new Pair((Unit) this.f325927e, (Unit) this.f325928f);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, Unit unit2, Continuation<? super Pair<Unit, Unit>> continuation) {
            n nVar = new n(continuation);
            nVar.f325927e = unit;
            nVar.f325928f = unit2;
            return nVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {353, 358, 360, 361}, m123677m = "processPriceTrackingCreationResponse")
    /* renamed from: wb2.q$o */
    public static final class o extends ContinuationImpl {

        /* renamed from: d */
        public Object f325929d;

        /* renamed from: e */
        public Object f325930e;

        /* renamed from: f */
        public /* synthetic */ Object f325931f;

        /* renamed from: h */
        public int f325933h;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325931f = obj;
            this.f325933h |= Integer.MIN_VALUE;
            return C79137q.this.m249487f4(null, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {338, 343, 345, 346}, m123677m = "processPriceTrackingDisableResponse")
    /* renamed from: wb2.q$p */
    public static final class p extends ContinuationImpl {

        /* renamed from: d */
        public Object f325934d;

        /* renamed from: e */
        public Object f325935e;

        /* renamed from: f */
        public /* synthetic */ Object f325936f;

        /* renamed from: h */
        public int f325938h;

        public p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325936f = obj;
            this.f325938h |= Integer.MIN_VALUE;
            return C79137q.this.m249488g4(null, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {StatusLine.HTTP_MISDIRECTED_REQUEST, 427, 433, 440}, m123677m = "processTransactionResponse")
    /* renamed from: wb2.q$q */
    public static final class q extends ContinuationImpl {

        /* renamed from: d */
        public Object f325939d;

        /* renamed from: e */
        public Object f325940e;

        /* renamed from: f */
        public Object f325941f;

        /* renamed from: g */
        public Object f325942g;

        /* renamed from: h */
        public /* synthetic */ Object f325943h;

        /* renamed from: j */
        public int f325945j;

        public q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325943h = obj;
            this.f325945j |= Integer.MIN_VALUE;
            return C79137q.this.m249490i4(null, null, null, null, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$updateCurrentPrice$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {502}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$r */
    public static final class r extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325946d;

        /* renamed from: f */
        public final /* synthetic */ String f325948f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f325948f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C79137q.this.new r(this.f325948f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f325946d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C79137q.this._hotelCurrentPrice;
                String str = this.f325948f;
                this.f325946d = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$updatePropertyId$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {115}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$s */
    public static final class s extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325949d;

        /* renamed from: f */
        public final /* synthetic */ String f325951f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, Continuation<? super s> continuation) {
            super(2, continuation);
            this.f325951f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C79137q.this.new s(this.f325951f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f325949d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C79137q.this.propertyId;
                String str = this.f325951f;
                this.f325949d = 1;
                if (interfaceC5595d0.emit(str, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((s) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl$updateSearchCriteriaInput$1", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {121}, m123677m = "invokeSuspend")
    /* renamed from: wb2.q$t */
    public static final class t extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f325952d;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f325954f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(PropertySearchCriteriaInput propertySearchCriteriaInput, Continuation<? super t> continuation) {
            super(2, continuation);
            this.f325954f = propertySearchCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C79137q.this.new t(this.f325954f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f325952d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C79137q.this.searchCriteriaInput;
                PropertySearchCriteriaInput propertySearchCriteriaInput = this.f325954f;
                this.f325952d = 1;
                if (interfaceC5595d0.emit(propertySearchCriteriaInput, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((t) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsViewModelImpl", m123675f = "LodgingPriceAlertsViewModel.kt", m123676l = {247, SuggestionResultType.REGION}, m123677m = "updateSubscription")
    /* renamed from: wb2.q$u */
    public static final class u extends ContinuationImpl {

        /* renamed from: d */
        public Object f325955d;

        /* renamed from: e */
        public /* synthetic */ Object f325956e;

        /* renamed from: g */
        public int f325958g;

        public u(Continuation<? super u> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f325956e = obj;
            this.f325958g |= Integer.MIN_VALUE;
            return C79137q.this.m249493m4(null, null, null, this);
        }
    }

    /* compiled from: LodgingPriceAlertsViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb2.q$v */
    public static final class v<T> implements InterfaceC5606j {
        public v() {
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<UpdateSubscriptionMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objM249489h4 = C79137q.this.m249489h4(abstractC76863d, continuation);
            return objM249489h4 == C23268a.m68194g() ? objM249489h4 : Unit.f159932a;
        }
    }

    public /* synthetic */ C79137q(InterfaceC76873n interfaceC76873n, ContextInput contextInput, InterfaceC77835d interfaceC77835d, AbstractC84087k0 abstractC84087k0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC76873n, contextInput, interfaceC77835d, (i14 & 8) != 0 ? C84060e1.m264495b() : abstractC84087k0);
    }

    /* renamed from: V3 */
    public static final boolean m249457V3(AbstractC76863d old, AbstractC76863d abstractC76863d) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(abstractC76863d, "new");
        return Intrinsics.m123810e(old.getClass(), abstractC76863d.getClass()) && Intrinsics.m123810e(old.mo240752a(), abstractC76863d.mo240752a());
    }

    /* renamed from: Y3 */
    public static /* synthetic */ Object m249458Y3(C79137q c79137q, AbstractC76863d.Error error, LodgingPriceAlertsState lodgingPriceAlertsState, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            lodgingPriceAlertsState = null;
        }
        return c79137q.m249482X3(error, lodgingPriceAlertsState, continuation);
    }

    /* renamed from: b4 */
    public static /* synthetic */ Object m249459b4(C79137q c79137q, LodgingPriceAlertsState lodgingPriceAlertsState, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lodgingPriceAlertsState = null;
        }
        return c79137q.m249484a4(lodgingPriceAlertsState, continuation);
    }

    /* renamed from: d4 */
    public static final boolean m249460d4(AbstractC76863d old, AbstractC76863d abstractC76863d) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(abstractC76863d, "new");
        return Intrinsics.m123810e(old.getClass(), abstractC76863d.getClass()) && Intrinsics.m123810e(old.mo240752a(), abstractC76863d.mo240752a());
    }

    /* renamed from: k4 */
    public static final Unit m249461k4(r22 r22Var, n22 n22Var) {
        Intrinsics.checkNotNullParameter(r22Var, "<unused var>");
        Intrinsics.checkNotNullParameter(n22Var, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: s3 */
    public static final Unit m249466s3(C79137q c79137q, LodgingPriceAlertInfoSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (!StringsKt.m130339n0(signal.getPayload())) {
            c79137q.m249492l4(signal.getPayload());
        }
        return Unit.f159932a;
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: E1 */
    public void mo249433E1(String propertyId) {
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new s(propertyId, null), 2, null);
    }

    @Override // wb2.InterfaceC79132l
    @NotNull
    /* renamed from: M1 */
    public InterfaceC5605i0<String> mo249434M1() {
        return this.hotelCurrentPrice;
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: N0 */
    public void mo249435N0(PropertySearchCriteriaInput searchCriteriaInput) {
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new t(searchCriteriaInput, null), 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r10.collect(r11, r5) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: O3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249474O3(java.lang.String r10, java.lang.String r11, md0.PropertySearchCriteriaInput r12, boolean r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof wb2.C79137q.a
            if (r0 == 0) goto L14
            r0 = r14
            wb2.q$a r0 = (wb2.C79137q.a) r0
            int r1 = r0.f325862h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f325862h = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            wb2.q$a r0 = new wb2.q$a
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r5.f325860f
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.f325862h
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L40
            if (r1 == r2) goto L36
            if (r1 != r8) goto L2e
            kotlin.ResultKt.m122984b(r14)
            goto L7f
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            boolean r13 = r5.f325859e
            java.lang.Object r9 = r5.f325858d
            wb2.q r9 = (wb2.C79137q) r9
            kotlin.ResultKt.m122984b(r14)
            goto L68
        L40:
            kotlin.ResultKt.m122984b(r14)
            uz2.n r1 = r9.sharedUIRepo
            md0.u40 r14 = r9.contextInput
            ma.w0$b r3 = ma.AbstractC46506w0.INSTANCE
            ma.w0$c r11 = r3.m146518b(r11)
            ma.w0$c r12 = r3.m146518b(r12)
            r3 = r2
            jy.a r2 = new jy.a
            r2.<init>(r11, r14, r10, r12)
            r5.f325858d = r9
            r5.f325859e = r13
            r5.f325862h = r3
            r3 = 0
            r4 = 0
            r6 = 2
            r7 = 0
            java.lang.Object r14 = uz2.InterfaceC76873n.a.m240800b(r1, r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L68
            goto L7e
        L68:
            aw3.i r14 = (aw3.InterfaceC5604i) r14
            aw3.i r10 = aw3.C5608k.m25686f(r14)
            wb2.q$b r11 = new wb2.q$b
            r11.<init>(r13, r9)
            r9 = 0
            r5.f325858d = r9
            r5.f325862h = r8
            java.lang.Object r9 = r10.collect(r11, r5)
            if (r9 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249474O3(java.lang.String, java.lang.String, md0.w23, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r12.collect(r1, r5) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: P3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249475P3(boolean r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof wb2.C79137q.c
            if (r0 == 0) goto L14
            r0 = r12
            wb2.q$c r0 = (wb2.C79137q.c) r0
            int r1 = r0.f325874h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f325874h = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            wb2.q$c r0 = new wb2.q$c
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r5.f325872f
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.f325874h
            r8 = 0
            r9 = 2
            r2 = 1
            if (r1 == 0) goto L41
            if (r1 == r2) goto L37
            if (r1 != r9) goto L2f
            kotlin.ResultKt.m122984b(r12)
            goto L93
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            boolean r11 = r5.f325871e
            java.lang.Object r10 = r5.f325870d
            wb2.q r10 = (wb2.C79137q) r10
            kotlin.ResultKt.m122984b(r12)
            goto L7d
        L41:
            kotlin.ResultKt.m122984b(r12)
            aw3.s0 r12 = r10.mo249442v2()
            java.lang.Object r12 = r12.getValue()
            uz2.d r12 = (uz2.AbstractC76863d) r12
            java.lang.Object r12 = r12.mo240752a()
            vb2.k1 r12 = (vb2.LodgingPriceAlertsState) r12
            uz2.n r1 = r10.sharedUIRepo
            r3 = r2
            jy.b r2 = new jy.b
            md0.u40 r4 = r10.contextInput
            ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
            if (r12 == 0) goto L64
            java.lang.String r12 = r12.getSubscriptionId()
            goto L65
        L64:
            r12 = r8
        L65:
            ma.w0$c r12 = r6.m146518b(r12)
            r2.<init>(r4, r12)
            r5.f325870d = r10
            r5.f325871e = r11
            r5.f325874h = r3
            r3 = 0
            r4 = 0
            r6 = 2
            r7 = 0
            java.lang.Object r12 = uz2.InterfaceC76873n.a.m240800b(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L7d
            goto L92
        L7d:
            aw3.i r12 = (aw3.InterfaceC5604i) r12
            aw3.i r12 = aw3.C5608k.m25686f(r12)
            wb2.q$d r1 = new wb2.q$d
            r1.<init>(r11, r10)
            r5.f325870d = r8
            r5.f325874h = r9
            java.lang.Object r10 = r12.collect(r1, r5)
            if (r10 != r0) goto L93
        L92:
            return r0
        L93:
            kotlin.Unit r10 = kotlin.Unit.f159932a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249475P3(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: Q3 */
    public Function2<r22, n22, Unit> m249476Q3() {
        return this.toastAnalyticsCompletion;
    }

    @Override // wb2.InterfaceC79132l
    @NotNull
    /* renamed from: R0 */
    public InterfaceC5625s0<StringResInt> mo249436R0() {
        return this.toastResourceIdState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        if (r5.emit(null, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: R3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249477R3(kotlin.Pair<kotlin.Unit, kotlin.Unit> r6, uz2.AbstractC76863d<vb2.LodgingPriceAlertsState> r7, java.lang.String r8, java.lang.String r9, md0.PropertySearchCriteriaInput r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r5 = this;
            boolean r0 = r11 instanceof wb2.C79137q.e
            if (r0 == 0) goto L13
            r0 = r11
            wb2.q$e r0 = (wb2.C79137q.e) r0
            int r1 = r0.f325885g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f325885g = r1
            goto L18
        L13:
            wb2.q$e r0 = new wb2.q$e
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f325883e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f325885g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r11)
            goto L83
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f325882d
            wb2.q r5 = (wb2.C79137q) r5
            kotlin.ResultKt.m122984b(r11)
            goto L75
        L3c:
            kotlin.ResultKt.m122984b(r11)
            java.lang.Object r11 = r6.m122970e()
            r2 = 0
            if (r11 == 0) goto L4e
            java.lang.Object r6 = r6.m122971f()
            if (r6 != 0) goto L4e
            r6 = r4
            goto L4f
        L4e:
            r6 = r2
        L4f:
            java.lang.Object r7 = r7.mo240752a()
            vb2.k1 r7 = (vb2.LodgingPriceAlertsState) r7
            if (r7 == 0) goto L66
            boolean r7 = r7.m243399j()
            if (r7 != r4) goto L66
            boolean r7 = kotlin.text.StringsKt.m130339n0(r8)
            if (r7 != 0) goto L66
            if (r9 == 0) goto L66
            r2 = r4
        L66:
            if (r6 == 0) goto L86
            if (r2 == 0) goto L86
            r0.f325882d = r5
            r0.f325885g = r4
            java.lang.Object r6 = r5.m249493m4(r8, r9, r10, r0)
            if (r6 != r1) goto L75
            goto L82
        L75:
            aw3.d0<kotlin.Unit> r5 = r5.triggerUpdateSubscription
            r6 = 0
            r0.f325882d = r6
            r0.f325885g = r3
            java.lang.Object r5 = r5.emit(r6, r0)
            if (r5 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L86:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249477R3(kotlin.Pair, uz2.d, java.lang.String, java.lang.String, md0.w23, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: S3 */
    public final boolean m249478S3(r22 mutationType) {
        return mutationType == r22.f198895g;
    }

    /* renamed from: T3 */
    public final void m249479T3(boolean isFromDeeplink) {
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new f(isFromDeeplink, null), 2, null);
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: U2 */
    public void mo249437U2(@NotNull String newPropertyId) {
        InterfaceC84046b2 interfaceC84046b2;
        InterfaceC84046b2 interfaceC84046b22;
        InterfaceC84046b2 interfaceC84046b23;
        Intrinsics.checkNotNullParameter(newPropertyId, "newPropertyId");
        InterfaceC84046b2 interfaceC84046b24 = this.deeplinkNavigationJob;
        if (interfaceC84046b24 != null && interfaceC84046b24.mo264413a() && (interfaceC84046b23 = this.deeplinkNavigationJob) != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b23, null, 1, null);
        }
        this.deeplinkNavigationJob = null;
        InterfaceC84046b2 interfaceC84046b25 = this.fetchingJob;
        if (interfaceC84046b25 != null && interfaceC84046b25.mo264413a() && (interfaceC84046b22 = this.fetchingJob) != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        }
        this.fetchingJob = null;
        InterfaceC84046b2 interfaceC84046b26 = this.updateSubscriptionJob;
        if (interfaceC84046b26 != null && interfaceC84046b26.mo264413a() && (interfaceC84046b2 = this.updateSubscriptionJob) != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.updateSubscriptionJob = null;
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new k(newPropertyId, this, null), 2, null);
    }

    /* renamed from: U3 */
    public final Object m249480U3(AbstractC76863d.Success<CreatePriceTrackingMutation.Data> success, Continuation<? super Unit> continuation) {
        CreatePriceTrackingMutation.CreatePriceTrackingMutation bVarM114948a = success.mo240752a().getCreatePriceTrackingMutation();
        m249478S3(bVarM114948a.getMutationType());
        Object objM249490i4 = m249490i4(bVarM114948a.getSuccessful(), bVarM114948a.getSubscriptionId(), bVarM114948a.getMutationType(), success.mo240753b(), continuation);
        return objM249490i4 == C23268a.m68194g() ? objM249490i4 : Unit.f159932a;
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: V0 */
    public void mo249438V0() {
        InterfaceC84046b2 interfaceC84046b2 = this.updateSubscriptionJob;
        if (interfaceC84046b2 != null) {
            m249491j4(interfaceC84046b2);
        } else {
            this.updateSubscriptionJob = C5608k.m25664O(C5608k.m25698l(C5608k.m25702o(this.triggerUpdateSubscription, this.triggerDeeplinkNavigation, new n(null)), C5608k.m25708u(mo249442v2(), new Function2() { // from class: wb2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(C79137q.m249460d4((AbstractC76863d) obj, (AbstractC76863d) obj2));
                }
            }), this.subscriptionId, this.searchCriteriaInput, C5608k.m25707t(mo249434M1()), new l(null)), C84107p0.m264714a(this.dispatcher));
        }
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new m(null), 2, null);
    }

    /* renamed from: W3 */
    public final Object m249481W3(AbstractC76863d.Success<DisableSubscriptionMutation.Data> success, Continuation<? super Unit> continuation) {
        DisableSubscriptionMutation.DisablePriceTrackingMutation cVarM114952a = success.mo240752a().getDisablePriceTrackingMutation();
        m249478S3(cVarM114952a.getMutationType());
        Object objM249490i4 = m249490i4(cVarM114952a.getSuccessful(), cVarM114952a.getSubscriptionId(), cVarM114952a.getMutationType(), success.mo240753b(), continuation);
        return objM249490i4 == C23268a.m68194g() ? objM249490i4 : Unit.f159932a;
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: X */
    public void mo249439X(boolean freshInstall) {
        InterfaceC84046b2 interfaceC84046b2 = this.fetchingJob;
        if (interfaceC84046b2 != null) {
            m249491j4(interfaceC84046b2);
        } else {
            this.fetchingJob = C5608k.m25664O(C5608k.m25702o(this.propertyId, this.searchCriteriaInput, new j(freshInstall, null)), C84107p0.m264714a(this.dispatcher));
        }
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: X0 */
    public void mo249440X0(@NotNull Function2<? super r22, ? super n22, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.toastAnalyticsCompletion = function2;
    }

    /* renamed from: X3 */
    public final <T> Object m249482X3(AbstractC76863d.Error<? extends T> error, LodgingPriceAlertsState lodgingPriceAlertsState, Continuation<? super Unit> continuation) {
        Object objEmit = this._lodgingPriceAlertsState.emit(new AbstractC76863d.Error(lodgingPriceAlertsState, error.getThrowable(), null, null, error.mo240753b(), 12, null), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r12.emit(r4, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: Z3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249483Z3(uz2.AbstractC76863d.Success<p363jy.PriceTrackingHeaderQuery.Data> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof wb2.C79137q.i
            if (r0 == 0) goto L13
            r0 = r14
            wb2.q$i r0 = (wb2.C79137q.i) r0
            int r1 = r0.f325907i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f325907i = r1
            goto L18
        L13:
            wb2.q$i r0 = new wb2.q$i
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f325905g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f325907i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r14)
            goto L8a
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            java.lang.Object r12 = r0.f325904f
            vb2.k1 r12 = (vb2.LodgingPriceAlertsState) r12
            java.lang.Object r13 = r0.f325903e
            uz2.d$c r13 = (uz2.AbstractC76863d.Success) r13
            java.lang.Object r2 = r0.f325902d
            wb2.q r2 = (wb2.C79137q) r2
            kotlin.ResultKt.m122984b(r14)
            r5 = r12
            r12 = r2
            goto L69
        L46:
            kotlin.ResultKt.m122984b(r14)
            java.lang.Object r14 = r13.mo240752a()
            jy.c$b r14 = (p363jy.PriceTrackingHeaderQuery.Data) r14
            vb2.k1 r14 = vb2.C77539a0.m243285j(r14)
            aw3.d0<java.lang.String> r2 = r12.subscriptionId
            java.lang.String r5 = r14.getSubscriptionId()
            r0.f325902d = r12
            r0.f325903e = r13
            r0.f325904f = r14
            r0.f325907i = r4
            java.lang.Object r2 = r2.emit(r5, r0)
            if (r2 != r1) goto L68
            goto L89
        L68:
            r5 = r14
        L69:
            aw3.e0<uz2.d<vb2.k1>> r12 = r12._lodgingPriceAlertsState
            uz2.d$c r4 = new uz2.d$c
            java.util.Map r9 = r13.mo240753b()
            r10 = 14
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r13 = 0
            r0.f325902d = r13
            r0.f325903e = r13
            r0.f325904f = r13
            r0.f325907i = r3
            java.lang.Object r12 = r12.emit(r4, r0)
            if (r12 != r1) goto L8a
        L89:
            return r1
        L8a:
            kotlin.Unit r12 = kotlin.Unit.f159932a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249483Z3(uz2.d$c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: a4 */
    public final Object m249484a4(LodgingPriceAlertsState lodgingPriceAlertsState, Continuation<? super Unit> continuation) {
        Object objEmit = this._lodgingPriceAlertsState.emit(new AbstractC76863d.Loading(lodgingPriceAlertsState, null, 2, null), continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    /* renamed from: c4 */
    public final Object m249485c4(AbstractC76863d.Success<UpdateSubscriptionMutation.Data> success, Continuation<? super Unit> continuation) {
        UpdateSubscriptionMutation.UpdatePriceTrackingMutation cVarM114969a = success.mo240752a().getUpdatePriceTrackingMutation();
        Object objM249490i4 = m249490i4(cVarM114969a.getSuccessful(), cVarM114969a.getSubscriptionId(), cVarM114969a.getMutationType(), success.mo240753b(), continuation);
        return objM249490i4 == C23268a.m68194g() ? objM249490i4 : Unit.f159932a;
    }

    /* renamed from: e4 */
    public final Object m249486e4(AbstractC76863d<PriceTrackingHeaderQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            Object objM249458Y3 = m249458Y3(this, (AbstractC76863d.Error) abstractC76863d, null, continuation, 2, null);
            return objM249458Y3 == C23268a.m68194g() ? objM249458Y3 : Unit.f159932a;
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            Object objM249459b4 = m249459b4(this, null, continuation, 1, null);
            return objM249459b4 == C23268a.m68194g() ? objM249459b4 : Unit.f159932a;
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objM249483Z3 = m249483Z3((AbstractC76863d.Success) abstractC76863d, continuation);
        return objM249483Z3 == C23268a.m68194g() ? objM249483Z3 : Unit.f159932a;
    }

    @Override // wb2.InterfaceC79132l
    /* renamed from: f */
    public void mo249441f() {
        InterfaceC84046b2 interfaceC84046b2 = this.deeplinkNavigationJob;
        if (interfaceC84046b2 != null) {
            m249491j4(interfaceC84046b2);
        } else {
            this.deeplinkNavigationJob = C5608k.m25664O(C5608k.m25701n(this.triggerDeeplinkNavigation, C5608k.m25708u(mo249442v2(), new Function2() { // from class: wb2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(C79137q.m249457V3((AbstractC76863d) obj, (AbstractC76863d) obj2));
                }
            }), C5608k.m25707t(mo249434M1()), new g(null)), C84107p0.m264714a(this.dispatcher));
        }
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new h(null), 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0096, code lost:
    
        if (r7.m249482X3((uz2.AbstractC76863d.Error) r8, r9, r0) != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b6, code lost:
    
        if (m249484a4(r8, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        if (m249480U3((uz2.AbstractC76863d.Success) r8, r0) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249487f4(uz2.AbstractC76863d<p363jy.CreatePriceTrackingMutation.Data> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof wb2.C79137q.o
            if (r0 == 0) goto L13
            r0 = r9
            wb2.q$o r0 = (wb2.C79137q.o) r0
            int r1 = r0.f325933h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f325933h = r1
            goto L18
        L13:
            wb2.q$o r0 = new wb2.q$o
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f325931f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f325933h
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L51
            if (r2 == r6) goto L44
            if (r2 == r5) goto L40
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            kotlin.ResultKt.m122984b(r9)
            goto Lcb
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            kotlin.ResultKt.m122984b(r9)
            goto Lb9
        L40:
            kotlin.ResultKt.m122984b(r9)
            goto L99
        L44:
            java.lang.Object r7 = r0.f325930e
            r8 = r7
            uz2.d r8 = (uz2.AbstractC76863d) r8
            java.lang.Object r7 = r0.f325929d
            wb2.q r7 = (wb2.C79137q) r7
            kotlin.ResultKt.m122984b(r9)
            goto L6e
        L51:
            kotlin.ResultKt.m122984b(r9)
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Error
            if (r9 == 0) goto L9c
            aw3.e0<xb2.b> r9 = r7._toastResourceIdState
            xb2.b r2 = new xb2.b
            int r3 = com.p063eg.shareduicomponents.lodging.C9324R.string.price_alerts_error_toast_message
            r2.<init>(r3)
            r0.f325929d = r7
            r0.f325930e = r8
            r0.f325933h = r6
            java.lang.Object r9 = r9.emit(r2, r0)
            if (r9 != r1) goto L6e
            goto Lca
        L6e:
            kotlin.jvm.functions.Function2 r9 = r7.m249476Q3()
            md0.r22 r2 = md0.r22.f198895g
            md0.n22 r3 = md0.n22.f196136g
            r9.invoke(r2, r3)
            uz2.d$a r8 = (uz2.AbstractC76863d.Error) r8
            aw3.s0 r9 = r7.mo249442v2()
            java.lang.Object r9 = r9.getValue()
            uz2.d r9 = (uz2.AbstractC76863d) r9
            java.lang.Object r9 = r9.mo240752a()
            vb2.k1 r9 = (vb2.LodgingPriceAlertsState) r9
            r2 = 0
            r0.f325929d = r2
            r0.f325930e = r2
            r0.f325933h = r5
            java.lang.Object r7 = r7.m249482X3(r8, r9, r0)
            if (r7 != r1) goto L99
            goto Lca
        L99:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        L9c:
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Loading
            if (r9 == 0) goto Lbc
            aw3.s0 r8 = r7.mo249442v2()
            java.lang.Object r8 = r8.getValue()
            uz2.d r8 = (uz2.AbstractC76863d) r8
            java.lang.Object r8 = r8.mo240752a()
            vb2.k1 r8 = (vb2.LodgingPriceAlertsState) r8
            r0.f325933h = r4
            java.lang.Object r7 = r7.m249484a4(r8, r0)
            if (r7 != r1) goto Lb9
            goto Lca
        Lb9:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        Lbc:
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Success
            if (r9 == 0) goto Lce
            uz2.d$c r8 = (uz2.AbstractC76863d.Success) r8
            r0.f325933h = r3
            java.lang.Object r7 = r7.m249480U3(r8, r0)
            if (r7 != r1) goto Lcb
        Lca:
            return r1
        Lcb:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        Lce:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249487f4(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0096, code lost:
    
        if (r7.m249482X3((uz2.AbstractC76863d.Error) r8, r9, r0) != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b6, code lost:
    
        if (m249484a4(r8, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        if (m249481W3((uz2.AbstractC76863d.Success) r8, r0) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249488g4(uz2.AbstractC76863d<p363jy.DisableSubscriptionMutation.Data> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof wb2.C79137q.p
            if (r0 == 0) goto L13
            r0 = r9
            wb2.q$p r0 = (wb2.C79137q.p) r0
            int r1 = r0.f325938h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f325938h = r1
            goto L18
        L13:
            wb2.q$p r0 = new wb2.q$p
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f325936f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f325938h
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L51
            if (r2 == r6) goto L44
            if (r2 == r5) goto L40
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            kotlin.ResultKt.m122984b(r9)
            goto Lcb
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            kotlin.ResultKt.m122984b(r9)
            goto Lb9
        L40:
            kotlin.ResultKt.m122984b(r9)
            goto L99
        L44:
            java.lang.Object r7 = r0.f325935e
            r8 = r7
            uz2.d r8 = (uz2.AbstractC76863d) r8
            java.lang.Object r7 = r0.f325934d
            wb2.q r7 = (wb2.C79137q) r7
            kotlin.ResultKt.m122984b(r9)
            goto L6e
        L51:
            kotlin.ResultKt.m122984b(r9)
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Error
            if (r9 == 0) goto L9c
            aw3.e0<xb2.b> r9 = r7._toastResourceIdState
            xb2.b r2 = new xb2.b
            int r3 = com.p063eg.shareduicomponents.lodging.C9324R.string.price_alerts_error_toast_message
            r2.<init>(r3)
            r0.f325934d = r7
            r0.f325935e = r8
            r0.f325938h = r6
            java.lang.Object r9 = r9.emit(r2, r0)
            if (r9 != r1) goto L6e
            goto Lca
        L6e:
            kotlin.jvm.functions.Function2 r9 = r7.m249476Q3()
            md0.r22 r2 = md0.r22.f198896h
            md0.n22 r3 = md0.n22.f196136g
            r9.invoke(r2, r3)
            uz2.d$a r8 = (uz2.AbstractC76863d.Error) r8
            aw3.s0 r9 = r7.mo249442v2()
            java.lang.Object r9 = r9.getValue()
            uz2.d r9 = (uz2.AbstractC76863d) r9
            java.lang.Object r9 = r9.mo240752a()
            vb2.k1 r9 = (vb2.LodgingPriceAlertsState) r9
            r2 = 0
            r0.f325934d = r2
            r0.f325935e = r2
            r0.f325938h = r5
            java.lang.Object r7 = r7.m249482X3(r8, r9, r0)
            if (r7 != r1) goto L99
            goto Lca
        L99:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        L9c:
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Loading
            if (r9 == 0) goto Lbc
            aw3.s0 r8 = r7.mo249442v2()
            java.lang.Object r8 = r8.getValue()
            uz2.d r8 = (uz2.AbstractC76863d) r8
            java.lang.Object r8 = r8.mo240752a()
            vb2.k1 r8 = (vb2.LodgingPriceAlertsState) r8
            r0.f325938h = r4
            java.lang.Object r7 = r7.m249484a4(r8, r0)
            if (r7 != r1) goto Lb9
            goto Lca
        Lb9:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        Lbc:
            boolean r9 = r8 instanceof uz2.AbstractC76863d.Success
            if (r9 == 0) goto Lce
            uz2.d$c r8 = (uz2.AbstractC76863d.Success) r8
            r0.f325938h = r3
            java.lang.Object r7 = r7.m249481W3(r8, r0)
            if (r7 != r1) goto Lcb
        Lca:
            return r1
        Lcb:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        Lce:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249488g4(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h4 */
    public final Object m249489h4(AbstractC76863d<UpdateSubscriptionMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
        if (abstractC76863d instanceof AbstractC76863d.Success) {
            Object objM249485c4 = m249485c4((AbstractC76863d.Success) abstractC76863d, continuation);
            return objM249485c4 == C23268a.m68194g() ? objM249485c4 : Unit.f159932a;
        }
        if (abstractC76863d instanceof AbstractC76863d.Loading) {
            Object objM249484a4 = m249484a4(mo249442v2().getValue().mo240752a(), continuation);
            return objM249484a4 == C23268a.m68194g() ? objM249484a4 : Unit.f159932a;
        }
        if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objM249482X3 = m249482X3((AbstractC76863d.Error) abstractC76863d, mo249442v2().getValue().mo240752a(), continuation);
        return objM249482X3 == C23268a.m68194g() ? objM249482X3 : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x012f, code lost:
    
        if (r0.emit(r13, r8) != r9) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014f, code lost:
    
        if (r11.emit(r0, r8) == r9) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: i4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249490i4(java.lang.Boolean r23, java.lang.String r24, md0.r22 r25, java.util.Map<java.lang.String, ? extends java.lang.Object> r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249490i4(java.lang.Boolean, java.lang.String, md0.r22, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: j4 */
    public final void m249491j4(InterfaceC84046b2 interfaceC84046b2) {
        if (interfaceC84046b2 != null && interfaceC84046b2.mo264413a()) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        if (interfaceC84046b2 != null) {
            interfaceC84046b2.start();
        }
    }

    /* renamed from: l4 */
    public final void m249492l4(String currentPrice) {
        C84086k.m264625d(C4089e1.m18680a(this), this.dispatcher, null, new r(currentPrice, null), 2, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r10.collect(r11, r5) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: m4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m249493m4(java.lang.String r10, java.lang.String r11, md0.PropertySearchCriteriaInput r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof wb2.C79137q.u
            if (r0 == 0) goto L14
            r0 = r13
            wb2.q$u r0 = (wb2.C79137q.u) r0
            int r1 = r0.f325958g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f325958g = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            wb2.q$u r0 = new wb2.q$u
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r5.f325956e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.f325958g
            r8 = 2
            r2 = 1
            if (r1 == 0) goto L3e
            if (r1 == r2) goto L36
            if (r1 != r8) goto L2e
            kotlin.ResultKt.m122984b(r13)
            goto L7f
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r5.f325955d
            wb2.q r9 = (wb2.C79137q) r9
            kotlin.ResultKt.m122984b(r13)
            goto L68
        L3e:
            kotlin.ResultKt.m122984b(r13)
            uz2.n r1 = r9.sharedUIRepo
            md0.u40 r13 = r9.contextInput
            ma.w0$b r3 = ma.AbstractC46506w0.INSTANCE
            ma.w0$c r10 = r3.m146518b(r10)
            ma.w0$c r11 = r3.m146518b(r11)
            ma.w0$c r12 = r3.m146518b(r12)
            r3 = r2
            jy.d r2 = new jy.d
            r2.<init>(r13, r10, r12, r11)
            r5.f325955d = r9
            r5.f325958g = r3
            r3 = 0
            r4 = 0
            r6 = 2
            r7 = 0
            java.lang.Object r13 = uz2.InterfaceC76873n.a.m240800b(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L68
            goto L7e
        L68:
            aw3.i r13 = (aw3.InterfaceC5604i) r13
            aw3.i r10 = aw3.C5608k.m25686f(r13)
            wb2.q$v r11 = new wb2.q$v
            r11.<init>()
            r9 = 0
            r5.f325955d = r9
            r5.f325958g = r8
            java.lang.Object r9 = r10.collect(r11, r5)
            if (r9 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.C79137q.m249493m4(java.lang.String, java.lang.String, md0.w23, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // wb2.InterfaceC79132l
    public void onClick() {
        m249479T3(false);
    }

    @Override // wb2.InterfaceC79132l
    @NotNull
    /* renamed from: v2 */
    public InterfaceC5625s0<AbstractC76863d<LodgingPriceAlertsState>> mo249442v2() {
        return this.lodgingPriceAlertsState;
    }

    public C79137q(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ContextInput contextInput, @NotNull InterfaceC77835d signalProvider, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInput = contextInput;
        this.dispatcher = dispatcher;
        InterfaceC5597e0<AbstractC76863d<LodgingPriceAlertsState>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._lodgingPriceAlertsState = interfaceC5597e0M25784a;
        this.lodgingPriceAlertsState = interfaceC5597e0M25784a;
        InterfaceC5595d0<String> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._hotelCurrentPrice = interfaceC5595d0M25715b;
        this.hotelCurrentPrice = interfaceC5595d0M25715b;
        InterfaceC5597e0<StringResInt> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._toastResourceIdState = interfaceC5597e0M25784a2;
        this.toastResourceIdState = interfaceC5597e0M25784a2;
        this.toastAnalyticsCompletion = new Function2() { // from class: wb2.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C79137q.m249461k4((r22) obj, (n22) obj2);
            }
        };
        this.propertyId = C5609k0.m25715b(1, 0, null, 6, null);
        this.searchCriteriaInput = C5609k0.m25715b(1, 0, null, 6, null);
        this.subscriptionId = C5609k0.m25715b(1, 0, null, 6, null);
        this.triggerDeeplinkNavigation = C5609k0.m25715b(1, 0, null, 6, null);
        this.triggerUpdateSubscription = C5609k0.m25715b(1, 0, null, 6, null);
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        Function1 function1 = new Function1() { // from class: wb2.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C79137q.m249466s3(this.f325839d, (LodgingPriceAlertInfoSignal) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(LodgingPriceAlertInfoSignal.class), interfaceC84103o0M18680a, C84060e1.m264496c(), null, function1);
    }
}
