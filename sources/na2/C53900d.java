package na2;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import ga2.C29207b;
import ga2.PostPurchaseUI;
import gu.InsurtechCompleteBookingMutation;
import hz2.C33416e;
import i92.C33923c;
import i92.C33925e;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma2.C46525j;
import ma2.EnumC46528m;
import md0.ContextInput;
import md0.InsurTechComponentPlacementContextInput;
import md0.InsurTechComponentPlacementInput;
import md0.InsurtechBookingRequestInput;
import md0.InsurtechMetadataInput;
import md0.InsurtechShoppingCriteriaInput;
import md0.InsurtechShoppingIdentifierInput;
import md0.ResidencyDetailsInput;
import md0.ak2;
import md0.jt1;
import md0.kv1;
import md0.vv1;
import md0.xx1;
import md0.yr1;
import md0.zl2;
import na2.C53900d;
import nu.InsurtechBookingResponse;
import nu.InsurtechClickstreamAnalytics;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechCustomError;
import org.jetbrains.annotations.NotNull;
import p283h9.EnumC31553d;
import p390ku.UpfunnelInsurtechSetResidencyAction;
import p653uu.PostPurchaseInsurtechShoppingQuery;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import p716wu.InsurtechShoppingOffersFragment;
import p92.C59779a;
import rz2.C66892f0;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PostPurchaseShoppingViewModel.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 ~2\u00020\u0001:\u0001\u007fB5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0000¢\u0006\u0004\b\"\u0010#JW\u0010.\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010-\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b.\u0010/JX\u00107\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010\u00122\b\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010(\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122!\u00106\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u001402H\u0000¢\u0006\u0004\b7\u00108J\u001f\u0010=\u001a\u00020\u00142\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0000¢\u0006\u0004\b=\u0010>J;\u0010@\u001a\u00020?2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u0003H\u0002¢\u0006\u0004\bC\u0010DJ5\u0010F\u001a\u00020E2\b\u00100\u001a\u0004\u0018\u00010\u00122\b\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010(\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bF\u0010GJ@\u0010K\u001a\u00020\u00142\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H2!\u00106\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u001402H\u0002¢\u0006\u0004\bK\u0010LJ\u001d\u0010N\u001a\u00020\u00142\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0MH\u0002¢\u0006\u0004\bN\u0010OR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR \u0010h\u001a\b\u0012\u0004\u0012\u00020_0c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0016\u0010k\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010aR\u001e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010aR\u0016\u0010r\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0016\u0010v\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010qR\u001e\u0010y\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010gR\u001c\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b|\u0010g¨\u0006\u0080\u0001"}, m122960d2 = {"Lna2/d;", "Landroidx/lifecycle/d1;", "La03/n;", "Luu/b$d;", "sharedUIQueryViewModel", "Lga2/b;", "insurtechCache", "Ltz2/v;", "tracking", "La03/j;", "sharedUIMutationsViewModel", "Lp92/a;", "insurtechQueryDialogViewModel", "<init>", "(La03/n;Lga2/b;Ltz2/v;La03/j;Lp92/a;)V", "Lma2/m;", "B3", "()Lma2/m;", "", "value", "", "O3", "(Ljava/lang/String;)V", "productId", "Q3", "", "S3", "()Z", "L3", "K3", "M3", "()Lp92/a;", "", "Lku/cc$b;", "N3", "()Ljava/util/List;", "actionReason", "tripId", "Lmd0/xx1;", "lob", "source", "Lmd0/l53;", "residencyDetailsInput", "residencyChangeAnalytics", "Lmd0/ak2;", "packageType", "J3", "(Lma2/m;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Lmd0/l53;Ljava/util/List;Lmd0/ak2;)V", "insuranceRecordId", "edgeToken", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bookingTripId", "navigateToConfirmation", "H3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lmd0/u40;", "contextInput", "Ltz2/u;", "telemetryProvider", "G3", "(Lmd0/u40;Ltz2/u;)V", "Luu/b;", "R3", "(Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Lmd0/l53;Lmd0/ak2;)Luu/b;", "data", "P3", "(Luu/b$d;)V", "Lgu/a;", "z3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lgu/a;", "Luz2/d$c;", "Lgu/a$b;", "result", "F3", "(Luz2/d$c;Lkotlin/jvm/functions/Function1;)V", "Luz2/d$a;", "E3", "(Luz2/d$a;)V", "d", "La03/n;", "e", "Lga2/b;", PhoneLaunchActivity.TAG, "Ltz2/v;", "g", "La03/j;", "h", "Lp92/a;", "i", "Ltz2/u;", "j", "Lmd0/u40;", "Law3/e0;", "Lga2/c;", "k", "Law3/e0;", "_insuranceUiState", "Law3/s0;", "l", "Law3/s0;", "C3", "()Law3/s0;", "insuranceUiState", "m", "Lma2/m;", "_insuranceQueryActionReason", "n", "_bannerId", "o", "_selectedProductId", "p", "Z", "_showErrorScreen", "q", "_isSingleProductView", "r", "_isLegacyCheckout", "s", "Ljava/util/List;", "_residencyChangeClickstreamAnalytic", "A3", "bannerId", "D3", "selectedProductId", "t", "b", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: na2.d */
/* loaded from: classes19.dex */
public final class C53900d extends AbstractC4086d1 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: u */
    public static final int f216028u = 8;

    /* renamed from: v */
    @NotNull
    public static final C4095g1.c f216029v;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<PostPurchaseInsurtechShoppingQuery.Data> sharedUIQueryViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C29207b insurtechCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C59779a insurtechQueryDialogViewModel;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC74589u telemetryProvider;

    /* renamed from: j, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<PostPurchaseUI> _insuranceUiState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<PostPurchaseUI> insuranceUiState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public EnumC46528m _insuranceQueryActionReason;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<String> _bannerId;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<String> _selectedProductId;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean _showErrorScreen;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean _isSingleProductView;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean _isLegacyCheckout;

    /* renamed from: s, reason: from kotlin metadata */
    public List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic> _residencyChangeClickstreamAnalytic;

    /* compiled from: PostPurchaseShoppingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.viewmodel.PostPurchaseShoppingViewModel$1", m123675f = "PostPurchaseShoppingViewModel.kt", m123676l = {127}, m123677m = "invokeSuspend")
    /* renamed from: na2.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f216046d;

        /* renamed from: e */
        public /* synthetic */ Object f216047e;

        /* compiled from: PostPurchaseShoppingViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Luu/b$d;", "result", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.viewmodel.PostPurchaseShoppingViewModel$1$1", m123675f = "PostPurchaseShoppingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: na2.d$a$a, reason: collision with other inner class name */
        public static final class C89996a extends SuspendLambda implements Function2<AbstractC76863d<? extends PostPurchaseInsurtechShoppingQuery.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f216049d;

            /* renamed from: e */
            public /* synthetic */ Object f216050e;

            /* renamed from: f */
            public final /* synthetic */ C53900d f216051f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f216052g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89996a(C53900d c53900d, InterfaceC84103o0 interfaceC84103o0, Continuation<? super C89996a> continuation) {
                super(2, continuation);
                this.f216051f = c53900d;
                this.f216052g = interfaceC84103o0;
            }

            /* renamed from: n */
            public static final Unit m168904n(C53900d c53900d, AbstractC76863d abstractC76863d) {
                c53900d._insuranceUiState.setValue(new PostPurchaseUI(abstractC76863d, EnumC31553d.NETWORK));
                return Unit.f159932a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89996a c89996a = new C89996a(this.f216051f, this.f216052g, continuation);
                c89996a.f216050e = obj;
                return c89996a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends PostPurchaseInsurtechShoppingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<PostPurchaseInsurtechShoppingQuery.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String rawValue;
                InsurtechCustomError insurtechCustomError;
                yr1 commonError;
                C23268a.m68194g();
                if (this.f216049d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                final AbstractC76863d abstractC76863d = (AbstractC76863d) this.f216050e;
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    if (this.f216051f._insuranceQueryActionReason == EnumC46528m.f186620d) {
                        PostPurchaseInsurtechShoppingQuery.Data dataM86907b = this.f216051f.insurtechCache.m86907b();
                        if (dataM86907b != null) {
                            this.f216051f._insuranceUiState.setValue(new PostPurchaseUI(new AbstractC76863d.Loading(dataM86907b, null, 2, null), EnumC31553d.MEMORY));
                        } else {
                            final C53900d c53900d = this.f216051f;
                            new Function0() { // from class: na2.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C53900d.a.C89996a.m168904n(c53900d, abstractC76863d);
                                }
                            };
                        }
                    } else {
                        this.f216051f._insuranceUiState.setValue(new PostPurchaseUI(abstractC76863d, EnumC31553d.NETWORK));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    if (this.f216051f._insuranceQueryActionReason == EnumC46528m.f186620d) {
                        this.f216051f.m168897O3(yr1.f206926j.getRawValue());
                        PostPurchaseInsurtechShoppingQuery.Data dataM86907b2 = this.f216051f.insurtechCache.m86907b();
                        if (dataM86907b2 != null) {
                            this.f216051f._insuranceUiState.setValue(new PostPurchaseUI(new AbstractC76863d.Error(dataM86907b2, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, null, 12, null), EnumC31553d.MEMORY));
                        } else {
                            C53900d c53900d2 = this.f216051f;
                            c53900d2._showErrorScreen = true;
                            c53900d2._insuranceUiState.setValue(new PostPurchaseUI(abstractC76863d, EnumC31553d.NETWORK));
                        }
                    } else {
                        this.f216051f._insuranceUiState.setValue(new PostPurchaseUI(abstractC76863d, EnumC31553d.NETWORK));
                    }
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    List<PostPurchaseInsurtechShoppingQuery.Error> listM239538a = ((PostPurchaseInsurtechShoppingQuery.Data) success.mo240752a()).getInsurtechShopping().m239538a();
                    if (listM239538a.isEmpty()) {
                        this.f216051f._insuranceUiState.setValue(new PostPurchaseUI(abstractC76863d, EnumC31553d.NETWORK));
                        this.f216051f.insurtechCache.m86908c((PostPurchaseInsurtechShoppingQuery.Data) success.mo240752a());
                        this.f216051f.m168899Q3(null);
                        this.f216051f.m168898P3((PostPurchaseInsurtechShoppingQuery.Data) success.mo240752a());
                    } else {
                        PostPurchaseInsurtechShoppingQuery.Error error = (PostPurchaseInsurtechShoppingQuery.Error) CollectionsKt.firstOrNull(listM239538a);
                        if (error == null || (insurtechCustomError = error.getInsurtechCustomError()) == null || (commonError = insurtechCustomError.getCommonError()) == null || (rawValue = commonError.getRawValue()) == null) {
                            rawValue = yr1.f206942z.getRawValue();
                        }
                        this.f216051f.m168897O3(rawValue);
                        this.f216051f._isLegacyCheckout = Intrinsics.m123810e(rawValue, yr1.f206917B.getRawValue());
                        if (!Intrinsics.m123810e(rawValue, yr1.f206926j.getRawValue())) {
                            this.f216051f.m168899Q3(null);
                        }
                        PostPurchaseInsurtechShoppingQuery.Data dataM86907b3 = this.f216051f.insurtechCache.m86907b();
                        if (dataM86907b3 != null) {
                            this.f216051f._insuranceUiState.setValue(new PostPurchaseUI(new AbstractC76863d.Success(dataM86907b3, false, null, null, 14, null), EnumC31553d.MEMORY));
                        } else {
                            C53900d c53900d3 = this.f216051f;
                            c53900d3._showErrorScreen = true;
                            c53900d3._insuranceUiState.setValue(new PostPurchaseUI(abstractC76863d, EnumC31553d.NETWORK));
                        }
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<PostPurchaseInsurtechShoppingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((C89996a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C53900d.this.new a(continuation);
            aVar.f216047e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f216046d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f216047e;
                InterfaceC5625s0 state = C53900d.this.sharedUIQueryViewModel.getState();
                C89996a c89996a = new C89996a(C53900d.this, interfaceC84103o0, null);
                this.f216046d = 1;
                if (C5608k.m25696k(state, c89996a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PostPurchaseShoppingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lna2/d$b;", "", "<init>", "()V", "Landroidx/lifecycle/g1$c;", "Factory", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$c;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: na2.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4095g1.c m168905a() {
            return C53900d.f216029v;
        }

        public Companion() {
        }
    }

    static {
        C78837c c78837c = new C78837c();
        c78837c.m247559a(Reflection.m123839c(C53900d.class), new Function1() { // from class: na2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C53900d.m168875q3((AbstractC78835a) obj);
            }
        });
        f216029v = c78837c.m247560b();
    }

    public C53900d(@NotNull InterfaceC0087n<PostPurchaseInsurtechShoppingQuery.Data> sharedUIQueryViewModel, @NotNull C29207b insurtechCache, @NotNull InterfaceC74590v tracking, @NotNull C0083j sharedUIMutationsViewModel, @NotNull C59779a insurtechQueryDialogViewModel) {
        Intrinsics.checkNotNullParameter(sharedUIQueryViewModel, "sharedUIQueryViewModel");
        Intrinsics.checkNotNullParameter(insurtechCache, "insurtechCache");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(insurtechQueryDialogViewModel, "insurtechQueryDialogViewModel");
        this.sharedUIQueryViewModel = sharedUIQueryViewModel;
        this.insurtechCache = insurtechCache;
        this.tracking = tracking;
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.insurtechQueryDialogViewModel = insurtechQueryDialogViewModel;
        InterfaceC5597e0<PostPurchaseUI> interfaceC5597e0M25784a = C5629u0.m25784a(new PostPurchaseUI(new AbstractC76863d.Loading(null, null, 2, null), null, 2, null));
        this._insuranceUiState = interfaceC5597e0M25784a;
        this.insuranceUiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this._insuranceQueryActionReason = EnumC46528m.f186621e;
        this._bannerId = C5629u0.m25784a(null);
        this._selectedProductId = C5629u0.m25784a(null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    /* renamed from: I3 */
    public static final Unit m168872I3(C53900d c53900d, String str, String str2, String str3, String str4, Function1 function1, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            C33925e c33925e = C33925e.f128563a;
            InterfaceC74589u interfaceC74589u = c53900d.telemetryProvider;
            if (interfaceC74589u == null) {
                Intrinsics.m123828w("telemetryProvider");
                interfaceC74589u = null;
            }
            if (str == null) {
                str = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("InsuranceRecordId", str);
            if (str2 == null) {
                str2 = "";
            }
            Pair pairM122991a2 = TuplesKt.m122991a("EdgeToken", str2);
            Pair pairM122991a3 = TuplesKt.m122991a("Source", str3);
            if (str4 == null) {
                str4 = "";
            }
            c33925e.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_book_mutation_initiated", C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("productId", str4))));
        } else if (result instanceof AbstractC76863d.Success) {
            c53900d.m168889F3((AbstractC76863d.Success) result, function1);
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            c53900d.m168888E3((AbstractC76863d.Error) result);
        }
        return Unit.f159932a;
    }

    /* renamed from: q3 */
    public static final C53900d m168875q3(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C53900d(C66892f0.m209688m(null, false, false, 7, null), new C29207b(null, 1, null), C33416e.f126056a.m99027j().getTracking(), C66892f0.m209686k(), new C59779a());
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5625s0<String> m168884A3() {
        return this._bannerId;
    }

    @NotNull
    /* renamed from: B3, reason: from getter */
    public final EnumC46528m get_insuranceQueryActionReason() {
        return this._insuranceQueryActionReason;
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC5625s0<PostPurchaseUI> m168886C3() {
        return this.insuranceUiState;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5625s0<String> m168887D3() {
        return this._selectedProductId;
    }

    /* renamed from: E3 */
    public final void m168888E3(AbstractC76863d.Error<InsurtechCompleteBookingMutation.Data> result) {
        InterfaceC74589u interfaceC74589u;
        String rawValue;
        InsurtechCompleteBookingMutation.InsurtechCompleteBooking insurtechCompleteBooking;
        InsurtechBookingResponse insurtechBookingResponse;
        jt1 status;
        this.insurtechQueryDialogViewModel.m186882o3();
        C33925e c33925e = C33925e.f128563a;
        InterfaceC74589u interfaceC74589u2 = this.telemetryProvider;
        if (interfaceC74589u2 == null) {
            Intrinsics.m123828w("telemetryProvider");
            interfaceC74589u = null;
        } else {
            interfaceC74589u = interfaceC74589u2;
        }
        InsurtechCompleteBookingMutation.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a == null || (insurtechCompleteBooking = dataMo240752a.getInsurtechCompleteBooking()) == null || (insurtechBookingResponse = insurtechCompleteBooking.getInsurtechBookingResponse()) == null || (status = insurtechBookingResponse.getStatus()) == null || (rawValue = status.getRawValue()) == null) {
            rawValue = "";
        }
        C33925e.m100890c(c33925e, interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_book_mutation_failed", C41076s.m123584f(TuplesKt.m122991a("booking_status", rawValue))), result.getThrowable(), result.m240754c(), null, 16, null);
        Event eventM146541a = C46525j.f186611a.m146541a("insurance_booking.failed");
        if (eventM146541a != null) {
            this.tracking.track(eventM146541a, null);
        }
        m168897O3(yr1.f206942z.getRawValue());
    }

    /* renamed from: F3 */
    public final void m168889F3(AbstractC76863d.Success<InsurtechCompleteBookingMutation.Data> result, Function1<? super String, Unit> navigateToConfirmation) {
        String rawValue;
        InsurtechBookingResponse.Error error;
        InsurtechBookingResponse.OnInsurtechBookingError onInsurtechBookingError;
        String tripId;
        InsurtechBookingResponse.Analytics analytics;
        InsurtechBookingResponse.OnInsurtechAnalyticsData onInsurtechAnalyticsData;
        InsurtechClickstreamAnalytics insurtechClickstreamAnalytics;
        List<InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum> listM175139a;
        InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum egClickstreamAnalyticsDatum;
        this.insurtechQueryDialogViewModel.m186882o3();
        InsurtechCompleteBookingMutation.InsurtechCompleteBooking insurtechCompleteBooking = result.mo240752a().getInsurtechCompleteBooking();
        InsurtechBookingResponse insurtechBookingResponse = insurtechCompleteBooking != null ? insurtechCompleteBooking.getInsurtechBookingResponse() : null;
        InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData = (insurtechBookingResponse == null || (analytics = insurtechBookingResponse.getAnalytics()) == null || (onInsurtechAnalyticsData = analytics.getOnInsurtechAnalyticsData()) == null || (insurtechClickstreamAnalytics = onInsurtechAnalyticsData.getInsurtechClickstreamAnalytics()) == null || (listM175139a = insurtechClickstreamAnalytics.m175139a()) == null || (egClickstreamAnalyticsDatum = (InsurtechClickstreamAnalytics.EgClickstreamAnalyticsDatum) CollectionsKt.firstOrNull(listM175139a)) == null) ? null : egClickstreamAnalyticsDatum.getInsurtechClickstreamAnalyticsData();
        if (insurtechBookingResponse != null) {
            C33925e c33925e = C33925e.f128563a;
            InterfaceC74589u interfaceC74589u = this.telemetryProvider;
            if (interfaceC74589u == null) {
                Intrinsics.m123828w("telemetryProvider");
                interfaceC74589u = null;
            }
            jt1 status = insurtechBookingResponse.getStatus();
            if (status == null || (rawValue = status.getRawValue()) == null) {
                rawValue = "";
            }
            c33925e.m100893d(interfaceC74589u, new C33923c("POST_PURCHASE", "post_purchase_checkout", "insurtech_post_purchase_book_mutation_success", C41077t.m123594n(TuplesKt.m122991a("booking_status", rawValue), TuplesKt.m122991a("Payload", String.valueOf(insurtechClickstreamAnalyticsData != null ? insurtechClickstreamAnalyticsData.getPayload() : null)))));
            if (insurtechBookingResponse.getStatus() == jt1.f193914h) {
                Event eventM146541a = C46525j.f186611a.m146541a("booking_confirmation.viewed");
                if (eventM146541a != null) {
                    this.tracking.track(eventM146541a, insurtechClickstreamAnalyticsData != null ? insurtechClickstreamAnalyticsData.getPayload() : null);
                }
                InsurtechBookingResponse.BookingDetails bookingDetails = insurtechBookingResponse.getBookingDetails();
                if (bookingDetails == null || (tripId = bookingDetails.getTripId()) == null) {
                    return;
                }
                navigateToConfirmation.invoke(tripId);
                return;
            }
            if (insurtechBookingResponse.getStatus() != jt1.f193913g) {
                Event eventM146541a2 = C46525j.f186611a.m146541a("insurance_booking.failed");
                if (eventM146541a2 != null) {
                    this.tracking.track(eventM146541a2, insurtechClickstreamAnalyticsData != null ? insurtechClickstreamAnalyticsData.getPayload() : null);
                }
                m168897O3(yr1.f206942z.getRawValue());
                return;
            }
            Event eventM146541a3 = C46525j.f186611a.m146541a("insurance_booking.failed");
            if (eventM146541a3 != null) {
                this.tracking.track(eventM146541a3, insurtechClickstreamAnalyticsData != null ? insurtechClickstreamAnalyticsData.getPayload() : null);
            }
            List<InsurtechBookingResponse.Error> listM175020c = insurtechBookingResponse.m175020c();
            if (listM175020c == null || (error = (InsurtechBookingResponse.Error) CollectionsKt.firstOrNull(listM175020c)) == null || (onInsurtechBookingError = error.getOnInsurtechBookingError()) == null) {
                return;
            }
            yr1 type = onInsurtechBookingError.getType();
            m168897O3(type != null ? type.getRawValue() : null);
        }
    }

    /* renamed from: G3 */
    public final void m168890G3(@NotNull ContextInput contextInput, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.contextInput = contextInput;
        this.telemetryProvider = telemetryProvider;
    }

    /* renamed from: H3 */
    public final void m168891H3(final String insuranceRecordId, final String edgeToken, @NotNull final String source, final String productId, @NotNull final Function1<? super String, Unit> navigateToConfirmation) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(navigateToConfirmation, "navigateToConfirmation");
        C0083j.m233s3(this.sharedUIMutationsViewModel, m168902z3(insuranceRecordId, edgeToken, source, productId), null, new Function1() { // from class: na2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C53900d.m168872I3(this.f216019d, insuranceRecordId, edgeToken, source, productId, navigateToConfirmation, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: J3 */
    public final void m168892J3(@NotNull EnumC46528m actionReason, @NotNull String tripId, @NotNull xx1 lob, @NotNull String source, ResidencyDetailsInput residencyDetailsInput, List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic> residencyChangeAnalytics, ak2 packageType) {
        Intrinsics.checkNotNullParameter(actionReason, "actionReason");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(source, "source");
        this._insuranceQueryActionReason = actionReason;
        this._isLegacyCheckout = false;
        m168897O3(null);
        this._showErrorScreen = false;
        this._residencyChangeClickstreamAnalytic = residencyChangeAnalytics;
        InterfaceC0087n.a.m243a(this.sharedUIQueryViewModel, m168900R3(tripId, lob, source, residencyDetailsInput, packageType), null, null, false, 14, null);
    }

    /* renamed from: K3, reason: from getter */
    public final boolean get_isLegacyCheckout() {
        return this._isLegacyCheckout;
    }

    /* renamed from: L3, reason: from getter */
    public final boolean get_isSingleProductView() {
        return this._isSingleProductView;
    }

    @NotNull
    /* renamed from: M3, reason: from getter */
    public final C59779a getInsurtechQueryDialogViewModel() {
        return this.insurtechQueryDialogViewModel;
    }

    /* renamed from: N3 */
    public final List<UpfunnelInsurtechSetResidencyAction.EgClickStreamAnalytic> m168896N3() {
        return this._residencyChangeClickstreamAnalytic;
    }

    /* renamed from: O3 */
    public final void m168897O3(String value) {
        this._bannerId.setValue(value);
    }

    /* renamed from: P3 */
    public final void m168898P3(PostPurchaseInsurtechShoppingQuery.Data data) {
        PostPurchaseInsurtechShoppingQuery.OnInsurtechShoppingCarouselSection onInsurtechShoppingCarouselSection;
        PostPurchaseInsurtechShoppingQuery.Carousel carousel;
        InsurtechShoppingOffersFragment insurtechShoppingOffersFragment;
        InsurtechShoppingOffersFragment.Item item;
        PostPurchaseInsurtechShoppingQuery.ShoppingCarousel shoppingCarousel = data.getInsurtechShopping().getShoppingCarousel();
        if (shoppingCarousel == null || (onInsurtechShoppingCarouselSection = shoppingCarousel.getOnInsurtechShoppingCarouselSection()) == null || (carousel = onInsurtechShoppingCarouselSection.getCarousel()) == null || (insurtechShoppingOffersFragment = carousel.getInsurtechShoppingOffersFragment()) == null) {
            return;
        }
        List<InsurtechShoppingOffersFragment.Item> listM255899b = insurtechShoppingOffersFragment.m255899b();
        this._isSingleProductView = ((listM255899b == null || (item = (InsurtechShoppingOffersFragment.Item) CollectionsKt.firstOrNull(listM255899b)) == null) ? null : item.getOnInsurtechShoppingStaticCard()) != null;
    }

    /* renamed from: Q3 */
    public final void m168899Q3(String productId) {
        this._selectedProductId.setValue(productId);
    }

    /* renamed from: R3 */
    public final PostPurchaseInsurtechShoppingQuery m168900R3(String tripId, xx1 lob, String source, ResidencyDetailsInput residencyDetailsInput, ak2 packageType) {
        AbstractC46506w0 abstractC46506w0M146517a;
        AbstractC46506w0 abstractC46506w0M146517a2;
        ContextInput contextInput = this.contextInput;
        if (contextInput == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        }
        zl2 zl2Var = zl2.f207721q;
        if (packageType == null || (abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146518b(packageType)) == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        InsurTechComponentPlacementInput insurTechComponentPlacementInput = new InsurTechComponentPlacementInput(new InsurTechComponentPlacementContextInput(lob, abstractC46506w0M146517a, zl2Var, null, 8, null), null, null, 6, null);
        InsurtechShoppingIdentifierInput insurtechShoppingIdentifierInput = new InsurtechShoppingIdentifierInput(kv1.f194633k, tripId);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        if (residencyDetailsInput == null || (abstractC46506w0M146517a2 = companion.m146518b(residencyDetailsInput)) == null) {
            abstractC46506w0M146517a2 = companion.m146517a();
        }
        return new PostPurchaseInsurtechShoppingQuery(contextInput, insurTechComponentPlacementInput, new InsurtechShoppingCriteriaInput(insurtechShoppingIdentifierInput, aVarM146517a, null, abstractC46506w0M146517a2, 4, null), companion.m146518b(vv1.f205073j), companion.m146518b(new InsurtechMetadataInput(null, null, companion.m146518b(source), null, 11, null)));
    }

    /* renamed from: S3, reason: from getter */
    public final boolean get_showErrorScreen() {
        return this._showErrorScreen;
    }

    /* renamed from: z3 */
    public final InsurtechCompleteBookingMutation m168902z3(String insuranceRecordId, String edgeToken, String source, String productId) {
        ContextInput contextInput = this.contextInput;
        if (contextInput == null) {
            Intrinsics.m123828w("contextInput");
            contextInput = null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new InsurtechCompleteBookingMutation(contextInput, new InsurtechBookingRequestInput(companion.m146518b(edgeToken), companion.m146518b(insuranceRecordId), companion.m146518b(productId)), companion.m146518b(new InsurtechMetadataInput(null, null, companion.m146518b(source), null, 11, null)));
    }
}
